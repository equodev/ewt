package dev.equo.ewt.swingevolve;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.awt.datatransfer.DataFlavor;
import java.awt.datatransfer.StringSelection;
import java.awt.datatransfer.Transferable;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.DefaultListModel;
import javax.swing.DropMode;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.SwingUtilities;
import javax.swing.TransferHandler;

import dev.equo.ewt.*;
import dev.equo.swing.laf.ForeignRegion;

import static dev.equo.ewt.EWT.*;

/**
 * Drag and drop across an EWT region in a Swing-Evolve window, both ways. A {@link ForeignRegion}
 * is a {@link JComponent}, so a {@link TransferHandler} attaches to it like to any Swing component
 * and the transfer data is resolved Java-side.
 *
 * <ul>
 *   <li><b>Swing to EWT</b>: drag a row of the left list onto the EWT region; it shows the text.</li>
 *   <li><b>EWT to Swing</b>: drag from the EWT region onto the right list; the region's text is
 *       appended to it.</li>
 * </ul>
 */
public final class SwingEvolveDndSample {

    private SwingEvolveDndSample() {}

    public static void main(String[] args) {
        SwingUtilities.invokeLater(SwingEvolveDndSample::buildUi);
    }

    private static void buildUi() {
        JFrame frame = new JFrame("EWT x Swing-Evolve - drag and drop");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        DefaultListModel<String> sourceModel = new DefaultListModel<>();
        for (String s : List.of("Alpha", "Bravo", "Charlie", "Delta")) sourceModel.addElement(s);
        JList<String> source = new JList<>(sourceModel);
        source.setName("dndSource");
        source.setDragEnabled(true);

        DefaultListModel<String> targetModel = new DefaultListModel<>();
        JList<String> target = new JList<>(targetModel);
        target.setName("dndTarget");
        target.setDropMode(DropMode.INSERT);
        target.setTransferHandler(new TransferHandler() {
            @Override
            public boolean canImport(TransferSupport support) {
                return support.isDataFlavorSupported(DataFlavor.stringFlavor);
            }

            @Override
            public boolean importData(TransferSupport support) {
                try {
                    String text = (String) support.getTransferable().getTransferData(DataFlavor.stringFlavor);
                    targetModel.addElement(text);
                    System.out.println("[dnd] swing target received: " + text);
                    return true;
                } catch (Exception e) {
                    return false;
                }
            }
        });

        ForeignRegion region = new ForeignRegion();
        region.setName("dndRegion");
        region.setPreferredSize(new Dimension(360, 300));
        DropBox box = new DropBox();
        region.setTransferHandler(new TransferHandler() {
            @Override
            public int getSourceActions(JComponent c) {
                return COPY;
            }

            @Override
            protected Transferable createTransferable(JComponent c) {
                return new StringSelection(box.state == null ? "" : "EWT:" + box.state.text);
            }

            @Override
            public boolean canImport(TransferSupport support) {
                return support.isDataFlavorSupported(DataFlavor.stringFlavor);
            }

            @Override
            public boolean importData(TransferSupport support) {
                try {
                    String text = (String) support.getTransferable().getTransferData(DataFlavor.stringFlavor);
                    System.out.println("[dnd] ewt region received: " + text);
                    if (box.state != null) box.state.dropped(text);
                    return true;
                } catch (Exception e) {
                    return false;
                }
            }
        });
        MouseAdapter dragOut = new MouseAdapter() {
            private MouseEvent press;

            @Override
            public void mousePressed(MouseEvent e) {
                press = e;
            }

            @Override
            public void mouseDragged(MouseEvent e) {
                if (press != null && press.getPoint().distance(e.getPoint()) > 5) {
                    press = null;
                    region.getTransferHandler().exportAsDrag(region, e, TransferHandler.COPY);
                }
            }
        };
        region.addMouseListener(dragOut);
        region.addMouseMotionListener(dragOut);

        JPanel grid = new JPanel(new GridLayout(1, 3, 12, 0));
        grid.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        grid.add(titled(new JScrollPane(source), "Swing source"));
        grid.add(titled(region, "EWT region"));
        grid.add(titled(new JScrollPane(target), "Swing target"));

        frame.setContentPane(grid);
        frame.setSize(1000, 380);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        EwtSwingRegion.attach(region, () -> box);
    }

    private static JPanel titled(JComponent c, String title) {
        JPanel p = new JPanel(new BorderLayout());
        p.setBorder(BorderFactory.createTitledBorder(title));
        p.add(c, BorderLayout.CENTER);
        return p;
    }

    public static final class DropBox extends SubStatefulWidget {
        volatile DropState state;
        @Override protected State<DropBox> createState() { return new DropState(); }
    }

    static final class DropState extends SubAnimatedState<DropBox> {
        String text = "Drop a Swing row here";

        @Override
        public void initState() {
            super.initState();
            widget().state = this;
        }

        void dropped(String value) {
            setState(() -> text = value);
        }

        @Override
        public Widget build(BuildContext ctx) {
            return Container().color(Color_fromRGBO(232, 240, 254, 1.0).build()).child(Center().child(
                Text(text).style(TextStyle().fontSize(20.0).fontWeight(FontWeight.w700()))));
        }
    }
}
