import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class DrawingApp extends JFrame {
    private DrawingPanel drawingPanel;

    public DrawingApp() {
        setTitle("Drawing Application");
        setSize(800, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        drawingPanel = new DrawingPanel();
        add(drawingPanel, BorderLayout.CENTER);

        // Menu Bar
        JMenuBar menuBar = new JMenuBar();
        JMenu menu = new JMenu("Options");
        JMenuItem clearItem = new JMenuItem("Clear");
        JMenuItem exitItem = new JMenuItem("Exit");

        clearItem.addActionListener(e -> drawingPanel.clear());
        exitItem.addActionListener(e -> System.exit(0));

        menu.add(clearItem);
        menu.add(exitItem);
        menuBar.add(menu);
        setJMenuBar(menuBar);

        setVisible(true);
    }

    // Custom JPanel for Drawing
    class DrawingPanel extends JPanel {
        private ArrayList<Point> points = new ArrayList<>();
        private Color drawColor = Color.BLACK;

        public DrawingPanel() {
            setBackground(Color.WHITE);

            // Mouse Adapter for drawing
            MouseAdapter mouseAdapter = new MouseAdapter() {
                @Override
                public void mousePressed(MouseEvent e) {
                    points.add(e.getPoint());
                    repaint();
                }

                @Override
                public void mouseDragged(MouseEvent e) {
                    points.add(e.getPoint());
                    repaint();
                }
            };

            addMouseListener(mouseAdapter);
            addMouseMotionListener(mouseAdapter);

            // Key Adapter for keyboard input
            addKeyListener(new KeyAdapter() {
                @Override
                public void keyPressed(KeyEvent e) {
                    switch (e.getKeyCode()) {
                        case KeyEvent.VK_C -> clear();
                        case KeyEvent.VK_R -> drawColor = Color.RED;
                        case KeyEvent.VK_G -> drawColor = Color.GREEN;
                        case KeyEvent.VK_B -> drawColor = Color.BLUE;
                    }
                }
            });

            setFocusable(true);
            requestFocusInWindow();
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            g.setColor(drawColor);

            for (int i = 1; i < points.size(); i++) {
                Point p1 = points.get(i - 1);
                Point p2 = points.get(i);
                g.drawLine(p1.x, p1.y, p2.x, p2.y);
            }
        }

        public void clear() {
            points.clear();
            repaint();
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(DrawingApp::new);
    }
}
