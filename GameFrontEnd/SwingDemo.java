package DemoPackage;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class SwingDemo extends JFrame {

    public SwingDemo() {
        // Set the title of the window
        setTitle("Video Game Main Menu");

        // Set the layout of the content pane to BorderLayout
        getContentPane().setLayout(new BorderLayout());
        
        // Create an ImageIcon from the image file
        ImageIcon originalIcon = new ImageIcon("C:\\Users\\shane\\OneDrive\\Pictures\\AgriVantage-logos.jpeg");
     // Resize the image
        Image originalImage = originalIcon.getImage(); // Convert ImageIcon to Image
        Image resizedImage = originalImage.getScaledInstance(720, 245, Image.SCALE_SMOOTH); // Resize the image to 120x120 pixels
        ImageIcon resizedIcon = new ImageIcon(resizedImage); // Convert back to ImageIcon
        // Create a JLabel to display the image
        JLabel imageLabel = new JLabel(resizedIcon);
        // Center the image label
        imageLabel.setHorizontalAlignment(JLabel.CENTER);

        // Create a panel to hold the buttons and use BoxLayout to align them in a single column
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new BoxLayout(buttonPanel, BoxLayout.Y_AXIS));

        // Create buttons
        JButton startGameButton = new JButton("Start New Game!");
        JButton optionsButton = new JButton("Options");
        JButton highScoresButton = new JButton("High Scores");
        JButton GamePremiseButton = new JButton("Game premise & Origin");
        JButton GameRulesExplained = new JButton("Game Rules & Tutorial");
        JButton exitButton = new JButton("Exit");

        // Add action listeners to the buttons
        startGameButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.out.println("Starting game...");
                EventQueue.invokeLater(new Runnable() {
                    @Override
                    public void run() {
                        new MonopolyBoard().setVisible(true);
                    }
                });
            }
        });

        optionsButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.out.println("Opening Options Menu...");
                EventQueue.invokeLater(new Runnable() {
                    @Override
                    public void run() {
                        new OptionsMenu().setVisible(true); // Open the OptionsMenu window
                    }
                });
            }
        });

        highScoresButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.out.println("Opening High Scores...");
                EventQueue.invokeLater(new Runnable() {
                    @Override
                    public void run() {
                        new HighScores().setVisible(true); // Open the HighScores window
                    }
                });
            }
        });
        
        GamePremiseButton.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				System.out.println("Viewing Game Premise...");
				 EventQueue.invokeLater(new Runnable() {
	                    @Override
	                    public void run() {
	                        new GamePremise().setVisible(true); // Open the HighScores window
	                    }
	                });
	            }
        	
        }); 
        
        GameRulesExplained.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				System.out.println("Viewing Game Rules...");
				 EventQueue.invokeLater(new Runnable() {
	                    @Override
	                    public void run() {
	                        new GameRules().setVisible(true); // Open the HighScores window
	                    }
	                });
	            }
        	
        }); 

        exitButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.out.println("Exiting game...");
                System.exit(0); // Exit the application
            }
        });

        // Align the buttons to the center of the panel
        startGameButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        optionsButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        highScoresButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        GamePremiseButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        GameRulesExplained.setAlignmentX(Component.CENTER_ALIGNMENT);
        exitButton.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Add buttons to the panel

        buttonPanel.add(startGameButton);
        buttonPanel.add(optionsButton);
        buttonPanel.add(highScoresButton);
        buttonPanel.add(GamePremiseButton);
        buttonPanel.add(GameRulesExplained);
        buttonPanel.add(exitButton);
        buttonPanel.add(Box.createVerticalGlue()); // Add space at the bottom

        // Add the panel to the center of the content pane
        getContentPane().add(buttonPanel, BorderLayout.CENTER);
        
     // Add the image label to the top (North) of the content pane
        getContentPane().add(imageLabel, BorderLayout.NORTH);

        // Add the panel with buttons to the center of the content pane
        getContentPane().add(buttonPanel, BorderLayout.CENTER);

        // Set default close operation and size
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(300, 440);

        // Center the JFrame on the screen
        setLocationRelativeTo(null);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new SwingDemo().setVisible(true);
            }
        });
    }
}
