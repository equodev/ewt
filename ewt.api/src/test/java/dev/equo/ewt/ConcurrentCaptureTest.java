package dev.equo.ewt;

import static dev.equo.ewt.EWT.*;
import static org.junit.jupiter.api.Assertions.*;

import dev.equo.ewt.web.EwtPatchJson;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.CyclicBarrier;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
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
      dev.equo.ewt.web.EwtNode color = (dev.equo.ewt.web.EwtNode) reader.root.params().get("color");
      assertEquals("colorFromRGBO", color.type());
      assertEquals(22, color.params().get("g"));
    } while (!minting.isDone());
    minting.get();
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
