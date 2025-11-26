package DemoPackage;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.SwingUtilities;

public class GameRules extends JFrame {

    public GameRules() {
        super("Game Rules"); // Set the title of the window
        setSize(300, 200); // Set the size of the window
        setLocationRelativeTo(null); // Center the window
        setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE); // Close the window without exiting the application

        // Example content
        add(new JLabel("Game Rules Placeholder"));
    }

    // Optionally, a main method for testing
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            HighScores frame = new HighScores();
            frame.setVisible(true);
        });
    }
}