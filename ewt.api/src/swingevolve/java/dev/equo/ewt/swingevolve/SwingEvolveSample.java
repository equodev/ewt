package dev.equo.ewt.swingevolve;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

import dev.equo.ewt.*;
import dev.equo.swing.laf.ForeignRegion;

import static dev.equo.ewt.EWT.*;

/**
 * End-to-end demo of EWT (Flutter) inside Swing, over Swing-Evolve's comm. Two {@link ForeignRegion}
 * holes in one plain Swing window, each filled by a different EWT subtree:
 *
 * <ul>
 *   <li><b>Widgets + state</b> — a rich card (Container, BoxDecoration + shadow, Icon, Chip,
 *       buttons, Divider) whose counter is a Java field in a {@link SubAnimatedState}; a pulsing
 *       {@code ScaleTransition} on the counter is driven over the anim channel, and the number ticks
 *       on a repeating controller — so the setState/diff path and the callback buttons are live.</li>
 *   <li><b>Explicit animations</b> — two {@link AnimationController}s ({@code repeat()} over the anim
 *       channel) spinning gears, plus a pulsing badge.</li>
 * </ul>
 *
 * Colours are literal {@code Color_fromRGBO} — MaterialColor {@code .shadeNNN()} does a native
 * read-back unavailable on the comm path (java &lt; 22).
 */
public final class SwingEvolveSample {

    private SwingEvolveSample() {}

    public static void main(String[] args) {
        SwingUtilities.invokeLater(SwingEvolveSample::buildUi);
    }

    private static void buildUi() {
        JFrame frame = new JFrame("EWT x Swing-Evolve - one window, two toolkits (#59)");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel rootPanel = new JPanel(new BorderLayout(0, 12));
        rootPanel.setBackground(new Color(0xEC, 0xEF, 0xF4));
        rootPanel.setBorder(BorderFactory.createEmptyBorder(14, 14, 14, 14));
        rootPanel.add(header(), BorderLayout.NORTH);

        JPanel grid = new JPanel(new GridLayout(1, 2, 12, 0));
        grid.setOpaque(false);
        ForeignRegion cardRegion = regionHost(grid, "EWT widgets + live state (counter animates over the anim channel)");
        ForeignRegion animRegion = regionHost(grid, "EWT explicit animations - AnimationController over the anim channel");
        rootPanel.add(grid, BorderLayout.CENTER);

        frame.setContentPane(rootPanel);
        frame.setSize(1180, 760);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        EwtSwingRegion.attach(cardRegion, CardRoot::new);
        EwtSwingRegion.attach(animRegion, AnimRoot::new);
    }

    private static ForeignRegion regionHost(JPanel parent, String title) {
        ForeignRegion region = new ForeignRegion();
        region.setPreferredSize(new Dimension(560, 640));
        JPanel host = new JPanel(new BorderLayout());
        host.setOpaque(false);
        host.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(0x4F, 0x46, 0xE5), 2), "  " + title + "  "));
        host.add(region, BorderLayout.CENTER);
        parent.add(host);
        return region;
    }

    private static JPanel header() {
        JPanel head = new JPanel();
        head.setLayout(new BoxLayout(head, BoxLayout.Y_AXIS));
        head.setOpaque(false);
        JLabel title = new JLabel("Java Swing, drawn by Flutter - with native EWT/Flutter regions inside");
        title.setFont(title.getFont().deriveFont(Font.BOLD, 15f));
        title.setForeground(new Color(0x11, 0x18, 0x27));
        title.setAlignmentX(JPanel.LEFT_ALIGNMENT);
        JPanel row = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
        row.setOpaque(false);
        row.setAlignmentX(JPanel.LEFT_ALIGNMENT);
        row.add(new JLabel("This bar and the button are plain Swing - the two boxes below are EWT:"));
        JButton swingButton = new JButton("Native Swing button");
        swingButton.addActionListener(e -> JOptionPane.showMessageDialog(swingButton,
                "This dialog is Swing; the boxes below are EWT/Flutter over comm.", "Swing",
                JOptionPane.INFORMATION_MESSAGE));
        row.add(swingButton);
        head.add(title);
        head.add(row);
        return head;
    }

    // ---- literal colour helpers (no MaterialColor read-back on comm) ----
    private static dev.equo.ewt.Color c(int r, int g, int b) { return Color_fromRGBO(r, g, b, 1.0).build(); }
    private static dev.equo.ewt.Color c(int r, int g, int b, double a) { return Color_fromRGBO(r, g, b, a).build(); }
    private static final dev.equo.ewt.Color PURPLE = c(94, 53, 177);
    private static final dev.equo.ewt.Color INK = c(30, 32, 46);
    private static final dev.equo.ewt.Color MUTED = c(110, 116, 132);
    private static final dev.equo.ewt.Color CARD = c(255, 255, 255);

    // ========================================================================================
    // Region 1 - rich card with a live, animated counter (SubAnimatedState - works over comm)
    // ========================================================================================

    public static final class CardRoot extends SubStatefulWidget {
        @Override protected State<CardRoot> createState() { return new CardState(); }
    }

    static final class CardState extends SubAnimatedState<CardRoot> {
        int count = 0;
        private AnimationController pulse;

        @Override
        public void initState() {
            super.initState();
            // A repeating controller drives the pulse scale (ScaleTransition) over the anim channel.
            pulse = animationController(Duration().milliseconds(1100));
            pulse.repeat();
        }

        @Override
        public Widget build(BuildContext ctx) {
            return Container().color(c(243, 240, 250)).child(Center().child(
                Container()
                    .width(400.0)
                    .padding(EdgeInsets_all(26.0))
                    .decoration(BoxDecoration().color(CARD).borderRadius(BorderRadius_circular(22.0))
                        .boxShadow(List.of(BoxShadow().color(c(79, 70, 229, 0.18))
                            .blurRadius(28.0).offset(Offset(0.0, 12.0)))))
                    .child(Column().mainAxisSize(MainAxisSize.min)
                        .crossAxisAlignment(CrossAxisAlignment.center)
                        .children(List.of(
                            Row().mainAxisSize(MainAxisSize.min).children(List.of(
                                Icon(Icons.hub()).color(PURPLE).size(26.0),
                                SizedBox().width(8.0),
                                Text("Live widgets over comm")
                                    .style(TextStyle().fontSize(19.0).fontWeight(FontWeight.w800()).color(INK)))),
                            SizedBox().height(6.0),
                            Text("The counter is a Java field; a repeating AnimationController ticks it and pulses the ring.")
                                .textAlign(TextAlign.center)
                                .style(TextStyle().fontSize(12.5).color(MUTED)),
                            SizedBox().height(22.0),
                            ScaleTransition(pulse).child(
                                Container().width(132.0).height(132.0).alignment(Alignment.center())
                                    .decoration(BoxDecoration().color(c(237, 231, 246)).shape(BoxShape.circle)
                                        .border(Border_all().color(PURPLE).width(4.0)))
                                    .child(Text(String.valueOf(count))
                                        .style(TextStyle().fontSize(52.0).fontWeight(FontWeight.w800()).color(PURPLE)))),
                            SizedBox().height(22.0),
                            Row().mainAxisAlignment(MainAxisAlignment.center).mainAxisSize(MainAxisSize.min)
                                .children(List.of(
                                    IconButton().onPressed(() -> setState(() -> count--))
                                        .icon(Icon(Icons.remove_circle_outline()).size(30.0).color(c(229, 57, 53))),
                                    SizedBox().width(8.0),
                                    FilledButton().onPressed(() -> setState(() -> count++)).child(Text("Increment")),
                                    SizedBox().width(8.0),
                                    IconButton().onPressed(() -> setState(() -> count = 0))
                                        .icon(Icon(Icons.refresh()).size(30.0).color(MUTED)))),
                            SizedBox().height(20.0),
                            Divider(),
                            SizedBox().height(16.0),
                            Wrap().spacing(8.0).runSpacing(8.0).alignment(WrapAlignment.center).children(List.of(
                                chip("Swing"), chip("EWT"), chip("Flutter"), chip("comm"))),
                            SizedBox().height(18.0),
                            Row().mainAxisAlignment(MainAxisAlignment.center).mainAxisSize(MainAxisSize.min)
                                .children(List.of(
                                    Icon(Icons.favorite()).color(c(233, 30, 99)).size(22.0),
                                    SizedBox().width(14.0),
                                    Icon(Icons.bolt()).color(c(255, 160, 0)).size(22.0),
                                    SizedBox().width(14.0),
                                    Icon(Icons.rocket_launch()).color(PURPLE).size(22.0),
                                    SizedBox().width(14.0),
                                    Icon(Icons.verified()).color(c(0, 137, 123)).size(22.0))))))));
        }

        private Widget chip(String text) {
            return Chip()
                .label(Text(text).style(TextStyle().fontSize(12.0).color(c(67, 56, 202))))
                .backgroundColor(c(238, 242, 255));
        }
    }

    // ========================================================================================
    // Region 2 - explicit animations (anim channel)
    // ========================================================================================

    public static final class AnimRoot extends SubStatefulWidget {
        @Override protected State<AnimRoot> createState() { return new AnimState(); }
    }

    static final class AnimState extends SubAnimatedState<AnimRoot> {
        private AnimationController spin;
        private AnimationController orbit;
        private AnimationController pulse;

        @Override
        public void initState() {
            super.initState();
            spin = animationController(Duration().milliseconds(2600));
            spin.repeat();
            orbit = animationController(Duration().milliseconds(5200));
            orbit.repeat();
            pulse = animationController(Duration().milliseconds(1100));
            pulse.repeat();
        }

        @Override
        public Widget build(BuildContext ctx) {
            return Container().color(c(17, 24, 39)).child(Center().child(
                Column().mainAxisAlignment(MainAxisAlignment.center).children(List.of(
                    Text("AnimationController over the anim channel")
                        .style(TextStyle().fontSize(14.0).fontWeight(FontWeight.w700()).color(Colors.white())),
                    SizedBox().height(6.0),
                    Text("repeat() is sent Java to client; the ticker runs client-side")
                        .style(TextStyle().fontSize(12.0).color(c(255, 255, 255, 0.6))),
                    SizedBox().height(34.0),
                    RotationTransition(spin).child(gear(108.0, c(129, 140, 248))),
                    SizedBox().height(30.0),
                    RotationTransition(orbit).child(gear(72.0, c(45, 212, 191))),
                    SizedBox().height(34.0),
                    ScaleTransition(pulse).child(
                        Container().padding(EdgeInsets_symmetric().horizontal(18.0).vertical(9.0))
                            .decoration(BoxDecoration().color(c(129, 140, 248)).borderRadius(BorderRadius_circular(20.0)))
                            .child(Text("LIVE").style(TextStyle().fontSize(14.0)
                                .fontWeight(FontWeight.w800()).color(Colors.white()))))))));
        }

        private Widget gear(double size, dev.equo.ewt.Color col) {
            return Container().width(size).height(size)
                .decoration(BoxDecoration().color(c(255, 255, 255, 0.06)).shape(BoxShape.circle)
                    .border(Border_all().color(col).width(3.0)))
                .child(Center().child(Icon(Icons.settings_rounded()).size(size * 0.55).color(col)));
        }
    }
}
