

import java.awt.BorderLayout;
import java.awt.Graphics;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;
import javax.swing.*;

public class GameTutorial extends JFrame {
    
    private BufferedImage image;
    private String imagePath; // Path to the image to be loaded
    
     public GameTutorial(String imagePath) {
        super("Game Tutorial"); // Set the title of the window
        this.imagePath = imagePath; // Initialize imagePath with the provided path
        
        setSize(1200, 500); // Set the size of the window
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
        
         JButton page2Button = new JButton("Page 2");
         JButton page1Button = new JButton("Page 1");
        
        
        page2Button.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                // Open the next page of the tutorial window
                new GameTutorial("/Users/caoimheduffy/Downloads/tutorialp2.png").setVisible(true); // images pathway for tutorial2
                // Optionally close the current window
                
                 GameTutorial.this.dispose();
            }
        });
        
        page1Button.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                // Open the previous tutorial window
                new GameTutorial("/Users/caoimheduffy/Downloads/tutorialp1.png").setVisible(true); // images pathway for tutorial1
                // Optionally close the current window
                 GameTutorial.this.dispose();
            }
        });

        // Adding the buttons to the bottom of the frame
        JPanel bottomPanel = new JPanel(); // Using a panel to hold the button
        
        bottomPanel.add(page1Button);
        bottomPanel.add(page2Button);
        
        
        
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
                new GameTutorial("/Users/caoimheduffy/Downloads/tutorialp1.png"); // images pathway for tutorial1
            }
        });
    }
}

    

