package dev.equo.ewt;

import static dev.equo.ewt.EWT.*;
import static org.junit.jupiter.api.Assertions.*;

import dev.equo.ewt.web.EwtNode;
import dev.equo.ewt.web.EwtPatchJson;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.CyclicBarrier;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.function.Function;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

/** Captures on different threads, as the sessions of several users in one JVM run them. */
@Timeout(30)
class ConcurrentCaptureTest {

  private final ExecutorService threads = Executors.newCachedThreadPool();

  @AfterEach
  void stopThreads() {
    threads.shutdownNow();
  }

  /** A page with a nested stateful widget, whose serializer id every capture hands out alike. */
  static class Page extends SubStatefulWidget {
    final String owner;
    final Runnable whileBuilding;
    Page(String owner, Runnable whileBuilding) { this.owner = owner; this.whileBuilding = whileBuilding; }
    @Override protected State<Page> createState() { return new PageState(owner, whileBuilding); }
  }

  static class PageState extends SubState<Page> {
    final String owner;
    final Runnable whileBuilding;
    PageState(String owner, Runnable whileBuilding) { this.owner = owner; this.whileBuilding = whileBuilding; }
    @Override public Widget build(BuildContext context) {
      Widget nested = new Nested(owner);
      whileBuilding.run();
      return Column().children(List.of(Text("page of " + owner), nested)).build();
    }
  }

  static class Nested extends SubStatefulWidget {
    final String owner;
    Nested(String owner) { this.owner = owner; }
    @Override protected State<Nested> createState() { return new NestedState(owner); }
  }

  static class NestedState extends SubState<Nested> {
    final String owner;
    NestedState(String owner) { this.owner = owner; }
    @Override public Widget build(BuildContext context) { return Text("nested of " + owner).build(); }
  }

  @Test
  void aBuildThatWaitsDoesNotHoldAnotherThreadsBuild() throws Exception {
    CountDownLatch building = new CountDownLatch(1);
    CountDownLatch release = new CountDownLatch(1);
    Future<EwtCapture> slow = threads.submit(() -> EwtWebCapture.captureSubtree(() -> new Page("ana", () -> {
      building.countDown();
      await(release);
    })));
    building.await();

    EwtCapture quick = threads.submit(() -> EwtWebCapture.captureSubtree(() -> new Page("bob", () -> {})))
        .get(10, TimeUnit.SECONDS);
    assertFalse(slow.isDone());
    release.countDown();

    assertOwnedBy("bob", "ana", quick);
    assertOwnedBy("ana", "bob", slow.get(10, TimeUnit.SECONDS));
  }

  @Test
  void aDurationReadWhileAnotherThreadBuildsStaysOutOfItsTree() throws Exception {
    CountDownLatch building = new CountDownLatch(1);
    CountDownLatch release = new CountDownLatch(1);
    Future<EwtCapture> slow = threads.submit(() -> EwtWebCapture.captureSubtree(() -> new Page("ana", () -> {
      building.countDown();
      await(release);
    })));
    building.await();
    assertEquals(2_000L, EwtWebCapture.buildDurationMillis(Duration().seconds(2)));
    release.countDown();
    assertOwnedBy("ana", "bob", slow.get(10, TimeUnit.SECONDS));
  }

  @Test
  void capturesAndRebuildsAtOnceGiveWhatTheyGiveAlone() throws Exception {
    int users = 8;
    CyclicBarrier together = new CyclicBarrier(users);
    List<Future<?>> all = new ArrayList<>();
    for (int u = 0; u < users; u++) {
      String owner = "user" + u;
      all.add(threads.submit(() -> {
        String alone = json(EwtWebCapture.captureSubtree(() -> new Page(owner, () -> {})));
        together.await();
        for (int i = 0; i < 300; i++) {
          EwtCapture capture = EwtWebCapture.captureSubtree(() -> new Page(owner, Thread::yield));
          assertEquals(alone, json(capture));
          assertTrue(json(EwtWebCapture.rebuild((SubState<?>) capture.state)).contains("nested of " + owner));
        }
        return null;
      }));
    }
    for (Future<?> one : all) one.get(25, TimeUnit.SECONDS);
  }

  /** What a class's static constant is: minted by the capture that first needed it, read by all. */
  @Test
  void anObjectMintedByACaptureStillBuildingIsReadByOthers() throws Exception {
    CountDownLatch minted = new CountDownLatch(1);
    Color[] shared = new Color[1];
    Future<?> minting = threads.submit(() -> EwtWebCapture.captureSubtree(() -> {
      shared[0] = Color_fromRGBO(11, 22, 33, 1.0).build();
      minted.countDown();
      List<WidgetI> many = new ArrayList<>();
      for (int i = 0; i < 20_000; i++) many.add(Text("n" + i).build());
      return Column().children(many).build();
    }));
    minted.await();
    do {
      EwtCapture reader = EwtWebCapture.captureSubtree(() -> Container().color(shared[0]).build());
      EwtNode color = (EwtNode) reader.root.params().get("color");
      assertEquals("colorFromRGBO", color.type());
      assertEquals(22, color.params().get("g"));
    } while (!minting.isDone());
    minting.get();
  }

  static class AnimatedPage extends SubStatefulWidget {
    final Runnable beforeForward;
    AnimatedPage(Runnable beforeForward) { this.beforeForward = beforeForward; }
    @Override protected State<AnimatedPage> createState() { return new AnimatedPageState(beforeForward); }
  }

  static class AnimatedPageState extends SubAnimatedState<AnimatedPage> {
    final Runnable beforeForward;
    AnimationController controller;
    AnimatedPageState(Runnable beforeForward) { this.beforeForward = beforeForward; }
    @Override protected void initState() {
      controller = animationController(Duration().milliseconds(100));
      beforeForward.run();
      controller.forward();
    }
    @Override protected Widget build(BuildContext context) { return Text("animated").build(); }
  }

  /** Controller ids repeat between captures, as every serializer numbers from 1. */
  @Test
  void anAnimationCommandGoesToItsOwnPage() throws Exception {
    String transport = System.getProperty("dev.equo.ewt.transport");
    System.setProperty("dev.equo.ewt.transport", "comm");
    try {
      List<String> toAna = Collections.synchronizedList(new ArrayList<>());
      List<String> toBob = Collections.synchronizedList(new ArrayList<>());
      CountDownLatch created = new CountDownLatch(1);
      CountDownLatch release = new CountDownLatch(1);
      Future<EwtCapture> ana = threads.submit(() -> EwtWebCapture.captureSubtree(() -> new AnimatedPage(() -> {
        created.countDown();
        await(release);
      }), toAna::add));
      created.await();
      EwtCapture bob = EwtWebCapture.captureSubtree(() -> new AnimatedPage(() -> {}), toBob::add);
      release.countDown();
      AnimatedPageState anasPage = (AnimatedPageState) ana.get(10, TimeUnit.SECONDS).state;
      assertEquals(anasPage.controller.getId(), ((AnimatedPageState) bob.state).controller.getId());
      assertEquals(1, toAna.size(), "forward() in initState; ana got " + toAna + ", bob got " + toBob);
      assertEquals(1, toBob.size(), "forward() in initState; ana got " + toAna + ", bob got " + toBob);

      anasPage.controller.reverse();
      assertEquals(2, toAna.size(), "reverse() in a handler; ana got " + toAna + ", bob got " + toBob);
      assertEquals(1, toBob.size(), "reverse() in a handler; ana got " + toAna + ", bob got " + toBob);
    } finally {
      if (transport == null) System.clearProperty("dev.equo.ewt.transport");
      else System.setProperty("dev.equo.ewt.transport", transport);
    }
  }

  static class Header extends SubStatelessWidget {
    @Override protected Widget build(BuildContext context) { return Text("header").build(); }
  }

  static class Counter extends SubStatefulWidget {
    @Override protected State<Counter> createState() { return new CounterState(); }
  }

  static class CounterState extends SubState<Counter> {
    @Override public Widget build(BuildContext context) {
      return TextButton().onPressed(() -> {}).child(Text("counter")).build();
    }
  }

  /** The tree another capture makes of {@code minted}'s widget, while the capture that minted it still builds. */
  private String readWhileMinting(Callable<Widget> minted, Function<Widget, Widget> reader) throws Exception {
    CountDownLatch ready = new CountDownLatch(1);
    CountDownLatch release = new CountDownLatch(1);
    Widget[] shared = new Widget[1];
    Future<EwtCapture> minting = threads.submit(() -> EwtWebCapture.captureSubtree(() -> {
      shared[0] = minted.call();
      ready.countDown();
      await(release);
      return Center().child(shared[0]).build();
    }));
    ready.await();
    String read = json(EwtWebCapture.captureSubtree(() -> reader.apply(shared[0])));
    release.countDown();
    assertEquals(json(EwtWebCapture.captureSubtree(() -> Center().child(minted.call()).build())).replaceAll("\\d+", ""),
        json(minting.get(10, TimeUnit.SECONDS)).replaceAll("\\d+", ""), "the minting capture is left as it was");
    return read;
  }

  @Test
  void anApplicationWidgetMintedByACaptureStillBuildingIsBuiltByItsReader() throws Exception {
    assertShows("header", readWhileMinting(Header::new, header -> Center().child(header).build()));
  }

  @Test
  void anApplicationWidgetInsideASharedObjectIsBuiltByItsReader() throws Exception {
    assertShows("header", readWhileMinting(
        () -> Column().children(List.of(Text("logo"), Center().child(new Header()))).build(),
        banner -> Center().child(banner).build()));
  }

  static class UserBadge extends SubStatelessWidget {
    static final ThreadLocal<String> USER = new ThreadLocal<>();
    @Override protected Widget build(BuildContext context) { return Text("user " + USER.get()).build(); }
  }

  /** A widget that shows another one, so what it builds is a placeholder too. */
  static class Wrapper extends SubStatelessWidget {
    @Override protected Widget build(BuildContext context) { return new UserBadge(); }
  }

  @Test
  void anApplicationWidgetInsideASharedObjectIsBuiltByEachReaderOnceItsMinterIsDone() throws Exception {
    Widget[] banner = new Widget[1];
    String ana = asUser("ana", () -> banner[0] =
        Column().children(List.of(Center().child(new UserBadge()), Center().child(new Wrapper()))).build());
    String bob = asUser("bob", () -> Center().child(banner[0]).build());
    String anaAgain = asUser("ana", () -> Center().child(banner[0]).build());

    assertEquals(2, ana.split("user ana", -1).length - 1, ana);
    assertEquals(2, bob.split("user bob", -1).length - 1, bob);
    assertFalse(bob.contains("user ana"), bob);
    assertEquals(2, anaAgain.split("user ana", -1).length - 1, anaAgain);
  }

  private String asUser(String user, Callable<Widget> page) throws Exception {
    return threads.submit(() -> {
      UserBadge.USER.set(user);
      try {
        return json(EwtWebCapture.captureSubtree(page));
      } finally {
        UserBadge.USER.remove();
      }
    }).get(10, TimeUnit.SECONDS);
  }

  @Test
  void aSharedApplicationWidgetCanBeAllAPageShows() throws Exception {
    assertShows("header", readWhileMinting(Header::new, header -> new SubStatelessWidget() {
      @Override protected Widget build(BuildContext context) { return header; }
    }));
  }

  @Test
  void eachReaderOfASharedStatefulWidgetHasAStateAndCallbacksOfItsOwn() throws Exception {
    Widget[] shared = new Widget[1];
    EwtCapture first = EwtWebCapture.captureSubtree(() -> Center().child(shared[0] = new Counter()).build());
    EwtCapture second = EwtWebCapture.captureSubtree(() -> Center().child(shared[0]).build());

    assertShows("counter", json(second));
    assertEquals(1, second.nestedStates.size());
    assertNotSame(first.nestedStates.get(0), second.nestedStates.get(0));
    EwtNode button = (EwtNode) second.root.params().get("child");
    assertInstanceOf(Runnable.class, second.callbacks.get(button.params().get("onPressed")));
  }

  /** Every capture numbers from 1, so a shared object's id may be that of one of the reader's widgets. */
  @Test
  void aSharedObjectIsNotTakenForAWidgetWithItsId() throws Exception {
    Color[] shared = new Color[1];
    EwtWebCapture.captureSubtree(() -> Container().color(shared[0] = Color_fromRGBO(11, 22, 33, 1.0).build()).build());
    EwtCapture reader = EwtWebCapture.captureSubtree(() -> {
      Widget header = new Header();
      assertEquals(shared[0].getId(), header.getId());
      return Container().color(shared[0]).child(header).build();
    });
    assertEquals("colorFromRGBO", ((EwtNode) reader.root.params().get("color")).type());
    assertShows("header", json(reader));
  }

  private static void assertShows(String text, String json) {
    assertTrue(json.contains("\"" + text + "\""), json);
    assertFalse(json.contains("subStateless") || json.contains("subStateful") || json.contains("__cycle__"), json);
  }

  private static void assertOwnedBy(String owner, String other, EwtCapture capture) {
    String json = json(capture);
    assertTrue(json.contains("page of " + owner), json);
    assertTrue(json.contains("nested of " + owner), json);
    assertFalse(json.contains("of " + other), json);
  }

  private static String json(EwtCapture capture) {
    return EwtPatchJson.encodeFull(capture.root);
  }

  private static void await(CountDownLatch latch) {
    try {
      latch.await();
    } catch (InterruptedException e) {
      throw new IllegalStateException(e);
    }
  }
}
