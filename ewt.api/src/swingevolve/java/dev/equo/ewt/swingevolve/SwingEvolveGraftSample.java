package dev.equo.ewt.swingevolve;

import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.Frame;
import java.util.ArrayList;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSlider;
import javax.swing.JTable;
import javax.swing.JViewport;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.Timer;
import javax.swing.table.DefaultTableModel;

import dev.equo.ewt.*;
import dev.equo.swing.laf.ForeignRegion;

import static dev.equo.ewt.EWT.*;

/**
 * EWT grafted into an <b>existing, unmodified</b> Swing application: launches another app's
 * {@code main} (by default swing-evolve's {@code GallerySnippet}, its broadest sample), waits for its
 * frame, keeps its content in the centre and adds an EWT region as a column on the right.
 * Nothing in the host app knows EWT exists — the way a customer would add EWT to a Swing app they
 * already ship.
 *
 * <p>The region is an inspector wired both ways to the app's own components, found by walking its
 * tree: the first horizontal {@link JSlider}, the first {@link JCheckBox}, the status {@link JLabel}
 * and the scrolling {@link JTable}. Swing → EWT: their listeners call {@code setState} on the EWT
 * state. EWT → Swing: the EWT callbacks run on the EDT and set the Swing components directly, which
 * fires the same listeners, so both sides always show one value.
 *
 * <p>Run through swing-evolve's launcher with the host app's classes on the classpath:
 * {@code SwingMain dev.equo.ewt.swingevolve.SwingEvolveGraftSample [host.MainClass]}.
 */
public final class SwingEvolveGraftSample {

    private static final String DEFAULT_HOST = "dev.equo.swing.examples.GallerySnippet";

    private SwingEvolveGraftSample() {}

    public static void main(String[] args) throws Exception {
        String host = args.length > 0 ? args[0] : DEFAULT_HOST;
        List<Frame> before = List.of(Frame.getFrames());
        Class.forName(host).getMethod("main", String[].class).invoke(null, (Object) new String[0]);
        // The host builds its frame on the EDT whenever it likes: wait for a new one to show.
        Timer poll = new Timer(100, null);
        poll.addActionListener(e -> {
            for (Frame f : Frame.getFrames()) {
                if (!before.contains(f) && f instanceof JFrame jf && jf.isShowing()) {
                    poll.stop();
                    graft(jf);
                    return;
                }
            }
        });
        poll.start();
    }

    /** The host app's components the inspector is wired to; any of them may be absent. */
    static final class Host {
        JSlider slider;
        JCheckBox check;
        JLabel status;
        JTable table;
        DefaultTableModel model;
        /** The EWT state, set once it initialises; Swing listeners push into it. */
        InspectorState state;
    }

    private static void graft(JFrame frame) {
        Host host = new Host();
        find(frame.getContentPane(), host);

        Container original = frame.getContentPane();
        ForeignRegion region = new ForeignRegion();
        region.setPreferredSize(new Dimension(460, 700));
        JPanel regionHost = new JPanel(new BorderLayout());
        regionHost.setBorder(BorderFactory.createTitledBorder(
                "EWT (Flutter) region — grafted into an unmodified Swing app"));
        regionHost.add(region, BorderLayout.CENTER);

        // The app keeps the centre and gives up a fixed column on the right: a split pane would hand
        // the app's preferred width to the left and leave the region a zero-width strip.
        JPanel root = new JPanel(new BorderLayout());
        root.add(original, BorderLayout.CENTER);
        root.add(regionHost, BorderLayout.EAST);
        frame.setContentPane(root);
        frame.setTitle(frame.getTitle() + " + EWT");
        frame.setSize(1420, 800);
        frame.setLocationRelativeTo(null);
        frame.revalidate();

        // Swing → EWT: every change on the Swing side becomes a setState on the EWT side.
        if (host.slider != null) host.slider.addChangeListener(e -> push(host));
        if (host.check != null) host.check.addItemListener(e -> push(host));
        if (host.status != null) host.status.addPropertyChangeListener("text", e -> push(host));
        if (host.model != null) host.model.addTableModelListener(e -> push(host));

        SwingUtilities.invokeLater(() -> EwtSwingRegion.attach(region, () -> new InspectorRoot(host)));
        System.out.println("[GraftSample] EWT region grafted into '" + frame.getTitle() + "': slider="
                + (host.slider != null) + " checkbox=" + (host.check != null) + " status="
                + (host.status != null) + " table=" + (host.model != null));
    }

    private static void push(Host host) {
        InspectorState s = host.state;
        if (s != null) s.refresh();
    }

    private static void find(Component c, Host host) {
        if (c instanceof JSlider s && s.getOrientation() == SwingConstants.HORIZONTAL && host.slider == null) {
            host.slider = s;
        } else if (c instanceof JCheckBox b && host.check == null) {
            host.check = b;
        } else if (c instanceof JLabel l && l.getText() != null && l.getText().startsWith("Status")
                && host.status == null) {
            host.status = l;
        } else if (c instanceof JTable t && t.getParent() instanceof JViewport
                && t.getModel() instanceof DefaultTableModel m && host.model == null) {
            host.table = t;
            host.model = m;
        }
        if (c instanceof Container k) {
            for (Component child : k.getComponents()) find(child, host);
        }
    }

    // ---------------------------------------------------------------------------------------------

    public static final class InspectorRoot extends SubStatefulWidget {
        final Host host;
        InspectorRoot(Host host) { this.host = host; }
        @Override protected State<InspectorRoot> createState() { return new InspectorState(); }
    }

    static final class InspectorState extends SubAnimatedState<InspectorRoot> {
        int slider;
        boolean checked;
        String status = "";
        List<String> rows = List.of();
        int rowCount;
        int edits;

        @Override
        public void initState() {
            super.initState();
            widget().host.state = this;
            readSwing();
        }

        /** A Swing listener saw a change: re-read the host app and rebuild. */
        void refresh() {
            setState(this::readSwing);
        }

        /** Copies the host app's current values in; runs on the EDT (listeners, initState). */
        void readSwing() {
            Host h = widget().host;
            if (h.slider != null) slider = h.slider.getValue();
            if (h.check != null) checked = h.check.isSelected();
            if (h.status != null) status = h.status.getText();
            if (h.model != null) {
                rowCount = h.model.getRowCount();
                List<String> last = new ArrayList<>();
                for (int r = Math.max(0, rowCount - 4); r < rowCount; r++) {
                    last.add(h.model.getValueAt(r, 0) + " · " + h.model.getValueAt(r, 2)
                            + " · count " + h.model.getValueAt(r, 1));
                }
                rows = last;
            }
        }

        @Override
        public Widget build(BuildContext ctx) {
            Host h = widget().host;
            // Scrolls: the region is as tall as the host gives it, and the host's window may be short.
            return SingleChildScrollView().padding(EdgeInsets_all(14.0)).child(Column()
                .crossAxisAlignment(CrossAxisAlignment.stretch)
                .children(List.of(
                    Text("Inside the Swing app, not beside it")
                        .style(TextStyle().fontSize(18.0).fontWeight(FontWeight.w700())),
                    SizedBox().height(4.0),
                    Text("Every control below is wired to a component of the host app. Change either side.")
                        .style(TextStyle().fontSize(12.0)),
                    SizedBox().height(12.0),
                    section("Swing JSlider <-> EWT Slider", sliderBody(h)),
                    section("Swing JCheckBox <-> EWT Checkbox", checkBody(h)),
                    section("Swing status JLabel", statusBody(h)),
                    section("Swing JTable model (" + rowCount + " rows)", tableBody(h)))));
        }

        private Widget section(String title, Widget body) {
            return Card().margin(EdgeInsets_only().bottom(10.0)).child(
                Container().padding(EdgeInsets_all(12.0)).child(Column()
                    .crossAxisAlignment(CrossAxisAlignment.start)
                    .children(List.of(
                        Text(title).style(TextStyle().fontSize(13.0).fontWeight(FontWeight.w600())),
                        SizedBox().height(8.0),
                        body))));
        }

        private Widget sliderBody(Host h) {
            if (h.slider == null) return Text("(no JSlider in the host app)");
            double v = slider;
            Color bar = (v < 40 ? Color_fromRGBO(46, 160, 67, 1.0)
                    : v < 75 ? Color_fromRGBO(230, 150, 20, 1.0) : Color_fromRGBO(220, 50, 47, 1.0)).build();
            return Column().crossAxisAlignment(CrossAxisAlignment.start).children(List.of(
                Row().children(List.of(
                    Text(String.valueOf(slider)).style(TextStyle().fontSize(30.0).fontWeight(FontWeight.w800())),
                    SizedBox().width(12.0),
                    // Animates between values on the client: the width is the only thing Java sends.
                    AnimatedContainer().duration(Duration().milliseconds(250))
                        .width(3.0 * v + 4.0).height(14.0)
                        .decoration(BoxDecoration().color(bar).borderRadius(BorderRadius_circular(7.0))))),
                Slider(v).min(0.0).max(100.0)
                    .onChanged(x -> h.slider.setValue((int) Math.round(x)))));
        }

        private Widget checkBody(Host h) {
            if (h.check == null) return Text("(no JCheckBox in the host app)");
            return Row().children(List.of(
                Checkbox().value(checked).onChanged(b -> h.check.setSelected(Boolean.TRUE.equals(b))),
                Text("\"" + h.check.getText() + "\" is " + (checked ? "checked" : "unchecked") + " in Swing")));
        }

        private Widget statusBody(Host h) {
            if (h.status == null) return Text("(no status label in the host app)");
            return Column().crossAxisAlignment(CrossAxisAlignment.start).children(List.of(
                Text(status).style(TextStyle().fontSize(13.0).fontStyle(FontStyle.italic)),
                SizedBox().height(6.0),
                Text("Try the host's File/Edit menus or their accelerators (Ctrl+N, Ctrl+S).")
                    .style(TextStyle().fontSize(11.0)),
                SizedBox().height(6.0),
                FilledButton().onPressed(() -> h.status.setText("Status: written by EWT, edit #" + (++edits)))
                    .child(Text("Write the Swing status label"))));
        }

        private Widget tableBody(Host h) {
            if (h.model == null) return Text("(no scrolling JTable in the host app)");
            List<WidgetI> children = new ArrayList<>();
            for (String r : rows) {
                children.add(Padding(EdgeInsets_symmetric().vertical(2.0))
                    .child(Text(r).style(TextStyle().fontSize(12.0))));
            }
            children.add(SizedBox().height(8.0));
            children.add(Row().children(List.of(
                FilledButton().onPressed(() -> {
                    int n = h.model.getRowCount() + 1;
                    h.model.addRow(new Object[] {"EWT row " + n, String.valueOf(n * 3), "From EWT", "added from Flutter"});
                    h.table.scrollRectToVisible(h.table.getCellRect(n - 1, 0, true));
                }).child(Text("Add a row")),
                SizedBox().width(8.0),
                OutlinedButton().onPressed(() -> {
                    if (h.model.getRowCount() > 0) h.model.removeRow(h.model.getRowCount() - 1);
                }).child(Text("Remove last")))));
            return Column().crossAxisAlignment(CrossAxisAlignment.start).children(children);
        }
    }
}
