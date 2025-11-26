import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.Box;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.*;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;





public class mainMenuView extends JPanel  {
    private MyListener listener;
    

    public mainMenuView(MyListener listener)
    {
        this.listener = listener;
       
            // setting up black JPanel
            JPanel panel = new JPanel();
            //panel.setPreferredSize(new Dimension(220, 40));
            panel.setBackground(Color.BLACK);

            // creating button on external JPanel
           
                    // Create buttons
        JButton startGameButton = new JButton("Start New Game!");
        JButton optionsButton = new JButton("Options");
        JButton highScoresButton = new JButton("High Scores");
        JButton GamePremiseButton = new JButton("Game premise & Origin");
        JButton GameRulesExplained = new JButton("Game Rules & Tutorial");
        JButton exitButton = new JButton("Exit");

    
        
            // adding button to the black JPanel
           
            panel.add(startGameButton);
            panel.add(optionsButton);
            panel.add(highScoresButton);
            panel.add(GamePremiseButton);
            panel.add(GameRulesExplained);
            panel.add(exitButton);

            startGameButton.setAlignmentX(Component.CENTER_ALIGNMENT);
            optionsButton.setAlignmentX(Component.CENTER_ALIGNMENT);
            highScoresButton.setAlignmentX(Component.CENTER_ALIGNMENT);
            GamePremiseButton.setAlignmentX(Component.CENTER_ALIGNMENT);
            GameRulesExplained.setAlignmentX(Component.CENTER_ALIGNMENT);
            exitButton.setAlignmentX(Component.CENTER_ALIGNMENT);
            
            highScoresButton.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    System.out.println("Opening High Scores...");
                    EventQueue.invokeLater(new Runnable() {
                        @Override
                        public void run() {
                            
                            
                            listener.updateInformation("scoreBoard");
                            
                        }
                    });
                }
            });

            GameRulesExplained.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    System.out.println("Opening High Scores...");
                    EventQueue.invokeLater(new Runnable() {
                        @Override
                        public void run() {
                            
                            
                            listener.updateInformation("Rules");
                            
                        }
                    });
                }
            });


            GamePremiseButton.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    System.out.println("Opening High Scores...");
                    EventQueue.invokeLater(new Runnable() {
                        @Override
                        public void run() {
                            
                            
                            listener.updateInformation("Premise");
                            
                        }
                    });
                }
            });


            exitButton.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    System.out.println("closing game...");
                    EventQueue.invokeLater(new Runnable() {
                        @Override
                        public void run() {
                            
                            
                            listener.updateInformation("Exit");
                            
                        }
                    });
                }
            });


            startGameButton.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    System.out.println("Starting game...");
                    EventQueue.invokeLater(new Runnable() {
                        @Override
                        public void run() {
                            
                            
                            listener.updateInformation("nameMaker");
                            
                        }
                    });
                }
            });


            panel.setBackground(new Color(72, 125, 80));
            panel.setPreferredSize(new java.awt.Dimension(300, 400));

         
    
            javax.swing.GroupLayout panelLayout = new javax.swing.GroupLayout(panel);
            panel.setLayout(panelLayout);
            panelLayout.setHorizontalGroup(
                panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(panelLayout.createSequentialGroup()
                    .addGap(60, 60, 60)
                    .addGroup(panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(exitButton)
                        .addComponent(GameRulesExplained)
                        .addComponent(GamePremiseButton)
                        .addComponent(highScoresButton)
                        .addComponent(optionsButton)
                        .addComponent(startGameButton))
                    .addContainerGap(65, Short.MAX_VALUE))
            );
            panelLayout.setVerticalGroup(
                panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(panelLayout.createSequentialGroup()
                    .addGap(61, 61, 61)
                    .addComponent(startGameButton)
                    .addGap(28, 28, 28)
                    .addComponent(optionsButton)
                    .addGap(28, 28, 28)
                    .addComponent(highScoresButton)
                    .addGap(28, 28, 28)
                    .addComponent(GamePremiseButton)
                    .addGap(28, 28, 28)
                    .addComponent(GameRulesExplained)
                    .addGap(28, 28, 28)
                    .addComponent(exitButton)
                    .addContainerGap(61, Short.MAX_VALUE))
            );
    



            // adding blackJPanel
            add(panel);
    }
}

