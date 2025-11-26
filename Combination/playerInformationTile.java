
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Image;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;




public class playerInformationTile extends JPanel{
    public JLabel  p4Money;
    public JLabel  p3Money;
    public JLabel  p2Money;
    public JLabel  p1Money;

    public Player p1PIT;
    public Player p2PIT;
    public Player p3PIT;
    public Player p4PIT;

    JLabel player1_label;
    JLabel player2_label;
    JLabel player3_label;
    JLabel player4_label;



        public playerInformationTile(Player name1, Player name2, Player name3, Player name4)
        {
            p1PIT = name1;
            p2PIT = name2;
            p3PIT = name3;
            p4PIT = name4;


                // setting up black JPanel
                JPanel panel = new JPanel();
                panel.setPreferredSize(new Dimension(220, 40));
                panel.setBackground(new Color(202, 210, 201));

                  
                ImageIcon player1Icon = new ImageIcon("src\img\\player1_Icon_img.png");
                ImageIcon player2Icon = new ImageIcon("src\img\\player2_Icon_img.png");
                ImageIcon player3Icon = new ImageIcon("src\img\\player3_Icon_img.png");
                ImageIcon player4Icon = new ImageIcon("src\img\\player4_Icon_img.png");
                        


                // creating button on external JPanel
                ImagePanel player1_icon_panel = new ImagePanel(player1Icon.getImage());
                ImagePanel player2_icon_panel = new ImagePanel(player2Icon.getImage());
                ImagePanel player3_icon_panel = new ImagePanel(player3Icon.getImage());
                ImagePanel player4_icon_panel = new ImagePanel(player4Icon.getImage());
                 player1_label = new JLabel();
                 player2_label = new JLabel();
                 player3_label = new JLabel();
                 player4_label = new JLabel();

                 p1Money = new JLabel("£"+String.valueOf(name1.getMoney()));
                 p2Money = new JLabel("£"+String.valueOf(name2.getMoney()));
                  p3Money= new JLabel("£"+String.valueOf(name3.getMoney()));
                  p4Money= new JLabel("£"+String.valueOf(name4.getMoney()));

          
                panel.add(player1_icon_panel);
                panel.add(player2_icon_panel);
                panel.add(player3_icon_panel);
                panel.add(player4_icon_panel);
                panel.add(player1_label);
                panel.add(player2_label);
                panel.add(player3_label);
                panel.add(player4_label);

                player1_label.setText(name1.getName());
                player1_icon_panel.setBackground(new java.awt.Color(255, 153, 153));
                player1_icon_panel.setMaximumSize(new java.awt.Dimension(34, 34));
                player1_icon_panel.setMinimumSize(new java.awt.Dimension(34, 34));
                player1_icon_panel.setPreferredSize(new java.awt.Dimension(34, 34));
        
                javax.swing.GroupLayout player1_icon_panelLayout = new javax.swing.GroupLayout(player1_icon_panel);
                player1_icon_panel.setLayout(player1_icon_panelLayout);
                player1_icon_panelLayout.setHorizontalGroup(
                    player1_icon_panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGap(0, 37, Short.MAX_VALUE)
                );
                player1_icon_panelLayout.setVerticalGroup(
                    player1_icon_panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGap(0, 34, Short.MAX_VALUE)
                );
        
                player3_icon_panel.setBackground(new java.awt.Color(255, 153, 153));
                player3_icon_panel.setMaximumSize(new java.awt.Dimension(34, 34));
                player3_icon_panel.setMinimumSize(new java.awt.Dimension(34, 34));
        
                javax.swing.GroupLayout player3_icon_panelLayout = new javax.swing.GroupLayout(player3_icon_panel);
                player3_icon_panel.setLayout(player3_icon_panelLayout);
                player3_icon_panelLayout.setHorizontalGroup(
                    player3_icon_panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGap(0, 37, Short.MAX_VALUE)
                );
                player3_icon_panelLayout.setVerticalGroup(
                    player3_icon_panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGap(0, 34, Short.MAX_VALUE)
                );
        
                player2_icon_panel.setBackground(new java.awt.Color(255, 153, 153));
                player2_icon_panel.setPreferredSize(new java.awt.Dimension(34, 34));
        
                javax.swing.GroupLayout player2_icon_panelLayout = new javax.swing.GroupLayout(player2_icon_panel);
                player2_icon_panel.setLayout(player2_icon_panelLayout);
                player2_icon_panelLayout.setHorizontalGroup(
                    player2_icon_panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGap(0, 34, Short.MAX_VALUE)
                );
                player2_icon_panelLayout.setVerticalGroup(
                    player2_icon_panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGap(0, 34, Short.MAX_VALUE)
                );
        
                player3_label.setText(name3.getName());
                
        
                player2_label.setText(name2.getName());
        
                player4_icon_panel.setBackground(new java.awt.Color(255, 153, 153));
                player4_icon_panel.setPreferredSize(new java.awt.Dimension(34, 34));
        
                javax.swing.GroupLayout player4_icon_panelLayout = new javax.swing.GroupLayout(player4_icon_panel);
                player4_icon_panel.setLayout(player4_icon_panelLayout);
                player4_icon_panelLayout.setHorizontalGroup(
                    player4_icon_panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGap(0, 34, Short.MAX_VALUE)
                );
                player4_icon_panelLayout.setVerticalGroup(
                    player4_icon_panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGap(0, 34, Short.MAX_VALUE)
                );
        
                player4_label.setText(name4.getName());

                 javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(panel);
        panel.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(player1_icon_panel, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(player1_label)
                            .addComponent(p1Money)))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(player3_icon_panel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(player3_label)
                            .addComponent(p3Money))))
                .addGap(28, 28, 28)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(player2_icon_panel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(player2_label)
                            .addComponent(p2Money)))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(player4_icon_panel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(player4_label)
                            .addComponent(p4Money))))
                .addContainerGap(18, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(player1_icon_panel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(player2_icon_panel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(player1_label)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(p1Money))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(player2_label)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(p2Money)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 43, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(player3_label)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(p3Money))
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                        .addComponent(player4_icon_panel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(player3_icon_panel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGroup(jPanel1Layout.createSequentialGroup()
                            .addComponent(player4_label)
                            .addGap(2, 2, 2)
                            .addComponent(p4Money))))
                .addGap(10, 10, 10))
        );

        panel.setPreferredSize(new java.awt.Dimension(250, 135));
        panel.setMaximumSize(new java.awt.Dimension(250, 135));
        panel.setMinimumSize(new java.awt.Dimension(250, 135));


                // adding blackJPanel
                add(panel);
        }

public void updateMoney(){
p1Money.setText("£"+String.valueOf(p1PIT.getMoney()));
p2Money.setText("£"+String.valueOf(p2PIT.getMoney()));
p3Money.setText("£"+String.valueOf(p3PIT.getMoney()));
p4Money.setText("£"+String.valueOf(p4PIT.getMoney()));



}



public static void main(String[] args){

// JFrame i = new JFrame();
// //playerInformationTile q = new playerInformationTile("a", "b", "c", "d");
// i.add(q);
// i.setVisible(true);

}

public void nameReload(){
    System.out.println("reloadin names");
    player1_label.setText(p1PIT.getName());
    player4_label.setText(p4PIT.getName());
 player3_label.setText(p3PIT.getName());
 player2_label.setText(p2PIT.getName());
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
