package dev.equo.ewt.swingevolve;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Consumer;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.swing.SwingUtilities;

import dev.equo.ewt.EwtCapture;
import dev.equo.ewt.EwtWebCapture;
import dev.equo.ewt.EwtWebState;
import dev.equo.ewt.SubAnimatedState;
import dev.equo.ewt.SubState;
import dev.equo.ewt.Widget;
import dev.equo.ewt.web.EwtDiff;
import dev.equo.ewt.web.EwtNode;
import dev.equo.ewt.web.EwtPatchJson;
import dev.equo.ewt.web.Patch;
import dev.equo.ewt.web.WebAsyncCallbackBroker;
import dev.equo.swing.engine.Engine;
import dev.equo.swing.laf.ForeignRegion;

/**
 * Drives an EWT (Flutter) subtree into a Swing-Evolve {@link ForeignRegion}, over comm.
 *
 * The Swing-Evolve mirror image of the Evolve side's {@code EwtWidget} web path, and kept in step
 * with it: it builds the subtree eagerly, serializes it as an {@link EwtNode} tree, and publishes it
 * on the region's own channel keyed by {@link Engine#compIdOf(java.awt.Component)} — the same id the
 * client mount ships under, so both ends line up (swing-evolve ADR-040). Rebuilds (from
 * {@code setState} on a captured state) are coalesced onto the next turn of the Swing EDT and
 * publish a diff; the client resends on request; callbacks arrive on the callback channel and run on
 * the EDT. Nothing here is FFM: Swing-Evolve is always out-of-process.
 *
 * <p>Usage (a host, on the EDT after {@code Engine.start()}):
 * <pre>{@code
 *   ForeignRegion region = new ForeignRegion();
 *   parent.add(region);
 *   EwtSwingRegion.attach(region, () -> EWT.Text("hello").build());
 * }</pre>
 */
public final class EwtSwingRegion {

    private final Callable<Widget> builder;
    private final String subtreeChannel;
    private final String requestChannel;
    private final String callbackChannel;
    private final String animChannel;

    private volatile EwtNode lastTree;
    private volatile Map<Integer, Object> callbacks;
    /** Either a SubState<?> or a SubAnimatedState<?>, or null for stateless roots. */
    private volatile Object state;
    private volatile List<Object> nestedStates = List.of();
    private volatile boolean detached;
    private boolean handlersRegistered;

    /** Set while a rebuild is queued on the EDT and not yet run. */
    private final AtomicBoolean rebuildQueued = new AtomicBoolean();
    /** Anim commands issued while a rebuild is queued; sent once the tree they may refer to is. */
    private final List<String> animsHeldForRebuild = new ArrayList<>();
    /**
     * The commands that make up each controller's current state, by {@link #animSlot}, in the order
     * last sent. Swing-Evolve's comm drops a frame whose bytes handler is not registered yet, and the
     * region subscribes only once the mirror mounts it — after {@code initState}'s {@code repeat()}
     * went out. So a client (re)subscribing gets these replayed after its full snapshot.
     */
    private final LinkedHashMap<String, String> animState = new LinkedHashMap<>();
    /** {@code -Ddev.equo.ewt.swingevolve.trace=true} logs each subtree request from the client. */
    static final String TRACE_PROPERTY = "dev.equo.ewt.swingevolve.trace";
    private static final Pattern ANIM_HEAD =
        Pattern.compile("^\\{\"ctrlId\":(-?\\d+),\"action\":\"([^\"]*)\"");

    private EwtSwingRegion(int id, Callable<Widget> builder) {
        this.builder = builder;
        this.subtreeChannel = channel(id, "subtree");
        this.requestChannel = subtreeChannel + "/request";
        this.callbackChannel = channel(id, "callback");
        this.animChannel = channel(id, "anim");
    }

    /** The comm channel {@code name} of region {@code id}: {@code ForeignRegion/<id>/<name>}. */
    static String channel(int id, String name) {
        return "ForeignRegion/" + id + "/" + name;
    }

    /**
     * Attaches {@code builder} to {@code region} and publishes its subtree. The region's id is
     * {@link Engine#compIdOf(java.awt.Component)}, allocated here if the region has not been emitted
     * yet and reused by the emission — so the client mount and this driver name the same channel.
     * Call on the EDT.
     */
    public static EwtSwingRegion attach(ForeignRegion region, Callable<Widget> builder) {
        EwtSwingRegion driver = new EwtSwingRegion(Engine.compIdOf(region), builder);
        driver.publishSubtree();
        return driver;
    }

    /** Build the subtree eagerly, serialize it, publish it, and wire the client→Java handlers. */
    private void publishSubtree() {
        // Whatever rebuild was queued is for the state this replaces.
        rebuildQueued.set(false);
        try {
            // Buffer initial anim commands (e.g. ctrl.forward() in initState) so they replay AFTER
            // the subtree is published — the client must decode the tree and create controllers
            // before receiving forward/reverse/etc.
            List<String> bufferedAnims = new ArrayList<>();
            EwtCapture capture = EwtWebCapture.captureSubtree(builder, bufferedAnims::add);
            // A fresh state: the controllers it replays are the ones this capture creates.
            synchronized (animState) {
                animState.clear();
            }
            callbacks = capture.callbacks;
            clearState();
            state = capture.state;
            nestedStates = capture.nestedStates;
            registerState(capture.state);
            for (Object ns : capture.nestedStates) registerState(ns);
            if (!handlersRegistered) {
                SwingEvolveComm.onEvent(requestChannel, this::sendFull);
                SwingEvolveComm.onPayload(callbackChannel, this::fireCallback);
                handlersRegistered = true;
            }
            EwtNode prev = lastTree;
            lastTree = capture.root;
            String json = encodeUpdate(prev, capture.root);
            if (json != null) publish(json);
            for (String cmd : bufferedAnims) sendAnimCommand(cmd);
            replayAnimsHeldForRebuild();
        } catch (Exception e) {
            System.err.println("EWT swing-evolve subtree publish failed: " + e);
            e.printStackTrace();
            // Reset so the next rebuild captures fresh rather than diffing a partial baseline.
            lastTree = null;
            callbacks = null;
        }
    }

    /**
     * Registers a captured state for rebuilds and points every animated one — root or nested — at
     * the real anim sink, replacing the buffering sink the capture used. Without it a nested
     * controller's commands issued after the first publish never reach the client.
     */
    private void registerState(Object s) {
        if (s instanceof SubState<?> ss) {
            EwtWebState.register(ss, this::rebuild);
        } else if (s instanceof SubAnimatedState<?> as) {
            EwtWebState.register(as, this::rebuild);
            as.attachToWebRegion(this, this::sendAnimCommand);
        }
    }

    private static void unregisterState(Object s) {
        if (s instanceof SubState<?> ss) {
            EwtWebState.unregister(ss);
        } else if (s instanceof SubAnimatedState<?> as) {
            EwtWebState.unregister(as);
            as.setWebAnimCommandSink(null);
            as.clearWebStatusListeners();
        }
    }

    private void clearState() {
        unregisterState(state);
        state = null;
        for (Object ns : nestedStates) unregisterState(ns);
        nestedStates = List.of();
        EwtWebState.cancelAsyncCallbacks(this);
    }

    /**
     * Rebuild hook, run by {@code setState}. The capture is deferred to the next turn of the EDT and
     * every {@code setState} until then folds into it, so a handler that touches several states — or
     * one state several times — re-flattens and publishes once.
     */
    private void rebuild() {
        if (state == null || detached) return;
        if (!rebuildQueued.compareAndSet(false, true)) return;
        SwingUtilities.invokeLater(() -> {
            // A fresh publish in between cleared the flag: nothing left to do.
            if (!rebuildQueued.getAndSet(false) || detached) return;
            rebuildNow();
            replayAnimsHeldForRebuild();
        });
    }

    private void replayAnimsHeldForRebuild() {
        List<String> held;
        synchronized (animsHeldForRebuild) {
            if (animsHeldForRebuild.isEmpty()) return;
            held = new ArrayList<>(animsHeldForRebuild);
            animsHeldForRebuild.clear();
        }
        for (String cmd : held) sendAnimCommand(cmd);
    }

    /** Re-flatten the retained state, refresh callbacks, publish a diff (or a full on structural change). */
    private void rebuildNow() {
        Object s = state;
        if (s == null) return;
        try {
            EwtCapture capture;
            if (s instanceof SubState<?> ss) {
                capture = EwtWebCapture.rebuild(ss);
            } else if (s instanceof SubAnimatedState<?> as) {
                capture = EwtWebCapture.rebuildAnimated(as);
            } else {
                return;
            }
            callbacks = capture.callbacks;
            for (Object ns : nestedStates) {
                if (ns instanceof SubState<?> nss) EwtWebState.unregister(nss);
                else if (ns instanceof SubAnimatedState<?> nas) EwtWebState.unregister(nas);
            }
            List<Object> replaced = nestedStates;
            nestedStates = capture.nestedStates;
            for (Object ns : nestedStates) EwtWebState.register(ns, this::rebuild);
            EwtNode prev = lastTree;
            lastTree = capture.root;
            String json = encodeUpdate(prev, capture.root);
            if (json != null) publish(json);
            // After the tree: this sends what a nested state's initState commanded, and the client
            // drops a command for a controller it has not created yet.
            for (Object ns : nestedStates) {
                if (ns instanceof SubAnimatedState<?> as) as.attachToWebRegion(this, this::sendAnimCommand, replaced);
            }
        } catch (Exception e) {
            System.err.println("EWT swing-evolve rebuild failed: " + e);
            e.printStackTrace();
            lastTree = null;
            callbacks = null;
        }
    }

    /** Full on first frame / structural change, a patch for a value-only change, null for no change. */
    static String encodeUpdate(EwtNode prev, EwtNode next) {
        if (prev == null) return EwtPatchJson.encodeFull(next);
        Patch patch = EwtDiff.diff(prev, next);
        if (patch.structural()) return EwtPatchJson.encodeFull(next);
        // isEmpty, not ops().isEmpty(): a patch may carry only replaces or splices.
        if (patch.isEmpty()) return null;
        return EwtPatchJson.encodePatch(patch);
    }

    /** The client (re)subscribed: resend a full snapshot of current state, then its animations. */
    private void sendFull() {
        if (detached) return;
        EwtNode tree = lastTree;
        if (tree == null) return;
        // Only the combined client's mount asks (the stock swing-evolve client has no EWT builder), so
        // this line says the right client started, connected and mounted the region: CI's smoke
        // (ewt_swing_evolve_smoke) waits for it.
        if (Boolean.getBoolean(TRACE_PROPERTY))
            System.out.println("EWT swing-evolve region " + subtreeChannel + ": client requested the subtree");
        publish(EwtPatchJson.encodeFull(tree));
        List<String> replay;
        synchronized (animState) {
            replay = new ArrayList<>(animState.values());
        }
        for (String cmd : replay) SwingEvolveComm.send(animChannel, cmd.getBytes(StandardCharsets.UTF_8));
    }

    /**
     * The slot a command occupies in a controller's state, or null if it is not replayable: each
     * setter ({@code setDuration:}, {@code setValue:}…) and each status listener holds its own slot;
     * every motion ({@code forward}, {@code repeat}, {@code stop}…) shares one, the latest winning.
     */
    static String animSlot(String json) {
        Matcher m = ANIM_HEAD.matcher(json);
        if (!m.find()) return null;
        String ctrl = m.group(1);
        String action = m.group(2);
        if (action.startsWith("addStatusListener:")) return ctrl + "/" + action;
        int colon = action.indexOf(':');
        if (colon > 0 && action.startsWith("set")) return ctrl + "/" + action.substring(0, colon);
        return ctrl + "/motion";
    }

    private void recordAnimState(String json) {
        String slot = animSlot(json);
        if (slot == null) return;
        synchronized (animState) {
            animState.remove(slot); // re-insert at the end: replay keeps the order things happened in
            animState.put(slot, json);
        }
    }

    private void publish(String json) {
        SwingEvolveComm.send(subtreeChannel, json.getBytes(StandardCharsets.UTF_8));
    }

    /**
     * Forwards an animation command to the client on the anim channel. While a rebuild is queued it
     * is held instead: the controller it names may only exist in the tree that rebuild publishes,
     * and a command reaching the client first is dropped there.
     */
    private void sendAnimCommand(String json) {
        if (detached) return;
        recordAnimState(json);
        if (rebuildQueued.get()) {
            synchronized (animsHeldForRebuild) {
                if (rebuildQueued.get()) {
                    animsHeldForRebuild.add(json);
                    return;
                }
            }
        }
        SwingEvolveComm.send(animChannel, json.getBytes(StandardCharsets.UTF_8));
    }

    /** Resolve a callback payload (a List {@code [id]} or {@code [id, arg]}) to the work to run. */
    @SuppressWarnings("unchecked")
    static Runnable resolveCallback(Map<Integer, Object> cbs, Object payload) {
        if (cbs == null || !(payload instanceof List<?> list)) return null;
        if (list.isEmpty() || !(list.get(0) instanceof Number n)) return null;
        Object cb = cbs.get(n.intValue());
        if (list.size() == 1) {
            return cb instanceof Runnable r ? r : null;
        }
        if (cb instanceof Consumer) {
            Object arg = list.get(1);
            return () -> ((Consumer<Object>) cb).accept(arg);
        }
        return null;
    }

    /**
     * Resolve a status-listener payload ({@code [negative id, statusOrdinal]}) to the work that fires
     * the registered AnimationStatus sink, or null if it is not a status event. Status ids are
     * negative, so they cannot mask a UI or async callback id.
     */
    static Runnable resolveStatusListener(Object payload) {
        if (!(payload instanceof List<?> list)) return null;
        if (list.size() < 2 || !(list.get(0) instanceof Number id) || !(list.get(1) instanceof Number ordinal)) {
            return null;
        }
        if (!EwtWebState.isStatusListenerId(id.intValue())) return null;
        return () -> EwtWebState.fireStatusListener(id.intValue(), ordinal.intValue());
    }

    private void fireCallback(Object payload) {
        if (detached) return;
        Runnable r = resolveCallback(callbacks, payload);
        if (r == null) r = resolveStatusListener(payload);
        if (r != null) {
            SwingUtilities.invokeLater(r);
            return;
        }
        // Fall through to the async-callback broker: completions of Future-returning methods
        // (AnimationController.forward() etc.), from a disjoint id range. Completed on the transport
        // thread; any UI work in a continuation re-posts itself.
        tryCompleteAsyncCallback(payload);
    }

    private void tryCompleteAsyncCallback(Object payload) {
        if (!(payload instanceof List<?> list) || list.isEmpty()) return;
        if (!(list.get(0) instanceof Number n)) return;
        int cbId = n.intValue();
        if (cbId < WebAsyncCallbackBroker.ASYNC_CALLBACK_ID_BASE) return;
        EwtWebState.completeAsyncCallback(this, cbId, list.size() > 1 ? list.get(1) : null);
    }

    /** Detach: unregister the client→Java handlers and this region's captured state. */
    public void detach() {
        detached = true;
        rebuildQueued.set(false);
        clearState();
        SwingEvolveComm.remove(requestChannel);
        SwingEvolveComm.remove(callbackChannel);
        handlersRegistered = false;
    }
}
