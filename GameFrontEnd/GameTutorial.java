package DemoPackage;

import javax.swing.*;
import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

public class GameTutorial extends JFrame {

    private BufferedImage image;
    private String imagePath; // Path to the image to be loaded

    public GameTutorial(String imagePath) {
        super("Game Tutorial"); // Set the title of the window
        this.imagePath = imagePath; // Initialize imagePath with the provided path
        
        setSize(1000, 500); // Set the size of the window
        setLocationRelativeTo(null); // Center the window
        setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE); // Close the window without exiting the application

        // Load the image
        try {
            image = ImageIO.read(new File(imagePath));
        } catch (IOException e) {
            e.printStackTrace();
            // Handle the error appropriately
        }

        // Custom JPanel to display the image
        JPanel panel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                if (image != null) {
                    g.drawImage(image, 0, 0, getWidth(), getHeight(), this);
                }
            }
        };
        
        // "Next" button to go to the next tutorial
        JButton nextButton = new JButton("Next");
        nextButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                // Open the next tutorial window
                new GameTutorial("C:\\Users\\shane\\Downloads\\Tutorial2.png").setVisible(true);
                // Optionally close the current window
                // GameTutorial.this.dispose();
            }
        });

        // Adding the button to the bottom of the frame
        JPanel bottomPanel = new JPanel(); // Using a panel to hold the button
        bottomPanel.add(nextButton);
        
        // Layout setup for adding the image panel and button panel
        setLayout(new BorderLayout());
        add(panel, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);

        // Make the JFrame visible
        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new GameTutorial("C:\\Users\\shane\\Downloads\\Tutorial1.png"); // Pass the image path as an argument
            }
        });
    }
}
