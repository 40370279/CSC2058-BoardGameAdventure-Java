import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextPane;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;




public class PremiseView extends JPanel{
    private MyListener listener;

    public ImagePanel TutorialPanel;

        public PremiseView(MyListener listener)
        {
            this.listener = listener;
                // setting up black JPanel
                JPanel panel = new JPanel();
                panel.setPreferredSize(new Dimension(700, 450));
                panel.setBackground(new Color(113, 173, 105));
                JLabel titleLabel1 = new JLabel("Game Premise");

               JTextPane tutorial1 = new JTextPane();
               tutorial1.setText("Agriivantage is a grid style game that showcases the trials and\r\n" + //
                                      "tribulations of what it's like to be a farmer in Pu Ngoal.\r\n" + //
                                      "It demonstrates the financial and economic burden the\r\n" + //
                                      "farmers have to face day by day. \r\n Each player has a number 1 to 4 and the game begins with player \r\n" + //
                                                                                    "starting." + //
                                                                                    "They will roll the dice, and the player will move\r\n" + //
                                                                                    "forward the number that it rolls.\r\n" + //
                                                                                    "They are then given the option of buying the property on that\r\n" + //
                                                                                    "tile based on the information given about the land, for example\r\n" + //
                                                                                    "it's location and prosperity of the land (which is depicted with more crop icons)." );
               JLabel tutorial2 = new JLabel();
                
                tutorial1.setEditable(false);
              
                JButton exitButton = new JButton("Exit");
                
                panel.add(tutorial1);
        
                ImageIcon Tut1 = new ImageIcon("src\img\\tutorial.png");
                

                TutorialPanel = new ImagePanel(Tut1.getImage());
                TutorialPanel.setPreferredSize(new Dimension(600, 400));
                TutorialPanel.setBackground(new Color(202, 210, 201));
                                     ImagePanel tut1 = new ImagePanel(Tut1.getImage());
                                     TutorialPanel.add(tut1);
                        panel.add(TutorialPanel);



        
                exitButton.addActionListener(new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        System.out.println("Returning to menu...");
                        EventQueue.invokeLater(new Runnable() {
                            @Override
                            public void run() {
                                
                                
                                listener.updateInformation("Menu");
                                
                            }
                        });
                    }
                });


                panel.setPreferredSize(new java.awt.Dimension(350, 400));

                TutorialPanel.setPreferredSize(new java.awt.Dimension(300, 200));
        
                javax.swing.GroupLayout TutorialPanelLayout = new javax.swing.GroupLayout(TutorialPanel);
                TutorialPanel.setLayout(TutorialPanelLayout);
                TutorialPanelLayout.setHorizontalGroup(
                    TutorialPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGap(0, 300, Short.MAX_VALUE)
                );
                TutorialPanelLayout.setVerticalGroup(
                    TutorialPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGap(0, 200, Short.MAX_VALUE)
                );
        
               
        
                javax.swing.GroupLayout tutorial1Layout = new javax.swing.GroupLayout(tutorial1);
                tutorial1.setLayout(tutorial1Layout);
                tutorial1Layout.setHorizontalGroup(
                    tutorial1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGap(0, 0, Short.MAX_VALUE)
                );
                tutorial1Layout.setVerticalGroup(
                    tutorial1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGap(0, 100, Short.MAX_VALUE)
                );
        
                javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(panel);
                panel.setLayout(jPanel2Layout);
                jPanel2Layout.setHorizontalGroup(
                    jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGap(134, 134, 134)
                                .addComponent(titleLabel1))
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGap(137, 137, 137)
                                .addComponent(exitButton))
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGap(24, 24, 24)
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(TutorialPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(tutorial1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                        .addContainerGap(26, Short.MAX_VALUE))
                );
                jPanel2Layout.setVerticalGroup(
                    jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(titleLabel1)
                        .addGap(44, 44, 44)
                        .addComponent(TutorialPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 44, Short.MAX_VALUE)
                        .addComponent(tutorial1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(3, 3, 3)
                        .addComponent(exitButton)
                        .addGap(19, 19, 19))
                );

                TutorialPanel.setPreferredSize(new Dimension(600, 400));
                panel.setPreferredSize(new Dimension(700, 700));
                add(panel);
        }
}

class ImagePanel extends JPanel {
    private Image image;

    public ImagePanel(Image image) {
        this.image = image;
    }

    public void setImage(Image image) {
        this.image = image;
        repaint(); // Repaint the panel to reflect the new image
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (image != null) {
            g.drawImage(image, 0, 0, this);
        }
    }}
