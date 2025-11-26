package DemoPackage;

import javax.swing.JPanel;
import java.awt.Graphics;
import java.awt.Color;

class BoardPanel extends JPanel {
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawBoard(g);
    }

    private void drawBoard(Graphics g) {
        // Background
        g.setColor(Color.white);
        g.fillRect(0, 0, 800, 800);

        // Draw the board outline
        g.setColor(Color.black);
        g.drawRect(50, 50, 700, 700);

        // Draw spaces - just a simple example
        for (int i = 0; i < 10; i++) {
            // Bottom row
            g.drawRect(50 + (i * 70), 680, 70, 70);
            // Top row
            g.drawRect(50 + (i * 70), 50, 70, 70);
            // Left column
            g.drawRect(50, 50 + (i * 70), 70, 70);
            // Right column
            g.drawRect(680, 50 + (i * 70), 70, 70);
        }
    }
}