import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Image;

import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;




public class TilePanel extends JPanel{

    public JLabel TilePanelNameLabel; 
    public ImagePanel TilePanelNameImage;
    public ImagePanel player1IconLocation;
    public ImagePanel player2IconLocation;
    public ImagePanel player3IconLocation;
    public ImagePanel player4IconLocation;
    public JPanel panel = new JPanel();


    public void setPiece(int player, Boolean i){

        ImageIcon blankIcon = new ImageIcon("src\img\\blank_Icon_img.");
        ImageIcon player1Icon = new ImageIcon("src\img\\player1_Icon_img.png");
        ImageIcon player2Icon = new ImageIcon("src\img\\player2_Icon_img.png");
        ImageIcon player3Icon = new ImageIcon("src\img\\player3_Icon_img.png");
        ImageIcon player4Icon = new ImageIcon("src\img\\player4_Icon_img.png");
        

       // ImagePanel blankIMGPanel = new ImagePanel(blankIcon.getImage());
       // ImagePanel player1IMGPanel = new ImagePanel(player1Icon.getImage());
     
        switch(player){
            case 1:
            if(i==true){player1IconLocation.setImage(player1Icon.getImage());}
            else{
                player1IconLocation.setImage(blankIcon.getImage());
            }
            break;

            case 2:
            if(i==true){player2IconLocation.setImage(player2Icon.getImage());}
            else{
                player2IconLocation.setImage(blankIcon.getImage());
            }
            break;

            case 3:
            if(i==true){player3IconLocation.setImage(player3Icon.getImage());}
            else{
                player3IconLocation.setImage(blankIcon.getImage());
            }
            break;

            case 4:
            if(i==true){player4IconLocation.setImage(player4Icon.getImage());}
            else{
                player4IconLocation.setImage(blankIcon.getImage());
            }
            break;
         }}

        public TilePanel(int tier)
        {
                // setting up black JPanel
                
                panel.setPreferredSize(new Dimension(140, 140));
                panel.setBackground(new Color(202, 210, 201));

                // creating label and panels on external JPanel
                TilePanelNameLabel = new JLabel();
                
                JPanel TierPanel = new JPanel();

                
             
                System.out.println(tier);
                switch(tier){
                    case 6:
                    ImageIcon ChanceImg = new ImageIcon("src\img\\Dice6.png");
                    TilePanelNameImage = new ImagePanel(ChanceImg.getImage());
                    panel.add(TilePanelNameImage);
                    break;
                    case 7:
                    ImageIcon GoImg = new ImageIcon("src\img\\Dice6.png");
                    TilePanelNameImage = new ImagePanel(GoImg.getImage());
                    panel.add(TilePanelNameImage);
                    break;
                    default:
                    panel.add(TilePanelNameLabel);
                    break;
                }
                ImageIcon blankIcon = new ImageIcon("src\img\\blank_Icon_img.png");
                
              ImageIcon Tier1img = new ImageIcon("src\img\\Tier1_icon.png");
                ImageIcon Tier2img = new ImageIcon("src\img\\Tier2_icon.png");
                ImageIcon Tier3img = new ImageIcon("src\img\\Tier3_icon.png");
                ImageIcon Tier4img = new ImageIcon("src\img\\Tier4_icon.png");
                ImageIcon Tier5img = new ImageIcon("src\img\\Tier5_icon.png");
                switch(tier){
                    case 1:

                    TilePanelNameImage = new ImagePanel(Tier1img.getImage());
                    TilePanelNameImage.setBackground(new Color(202, 210, 201));
                                     ImagePanel tier1img = new ImagePanel(Tier1img.getImage());
                                     TilePanelNameImage.add(tier1img);
                        panel.add(TilePanelNameImage);
break;
 case 2:

                    TilePanelNameImage = new ImagePanel(Tier2img.getImage());
                    TilePanelNameImage.setBackground(new Color(202, 210, 201));
                                     ImagePanel tier2img = new ImagePanel(Tier2img.getImage());
                                     TilePanelNameImage.add(tier2img);
                        panel.add(TilePanelNameImage);
break;
case 3:

TilePanelNameImage = new ImagePanel(Tier3img.getImage());
TilePanelNameImage.setBackground(new Color(202, 210, 201));
                 ImagePanel tier3img = new ImagePanel(Tier3img.getImage());
                 TilePanelNameImage.add(tier3img);
    panel.add(TilePanelNameImage);
break;
 case 4:

TilePanelNameImage = new ImagePanel(Tier4img.getImage());
TilePanelNameImage.setBackground(new Color(202, 210, 201));
                 ImagePanel tier4img = new ImagePanel(Tier4img.getImage());
                 TilePanelNameImage.add(tier4img);
    panel.add(TilePanelNameImage);
break; 
case 5:

TilePanelNameImage = new ImagePanel(Tier5img.getImage());
TilePanelNameImage.setBackground(new Color(202, 210, 201));
                 ImagePanel tier5img = new ImagePanel(Tier5img.getImage());
                 TilePanelNameImage.add(tier5img);
    panel.add(TilePanelNameImage);
break;
                }





                player1IconLocation = new ImagePanel(blankIcon.getImage());
                player1IconLocation.setBackground(new Color(202, 210, 201));
                                 ImagePanel player1IMGPanel = new ImagePanel(blankIcon.getImage());
                                 player1IconLocation.add(player1IMGPanel);
                    panel.add(player1IconLocation);

                    player2IconLocation = new ImagePanel(blankIcon.getImage());
                    player2IconLocation.setBackground(new Color(202, 210, 201));
                                 ImagePanel player2IMGPanel = new ImagePanel(blankIcon.getImage());
                                 player2IconLocation.add(player2IMGPanel);
                    panel.add(player2IconLocation);

                    player3IconLocation = new ImagePanel(blankIcon.getImage());
                player3IconLocation.setBackground(new Color(202, 210, 201));
                                 ImagePanel player3IMGPanel = new ImagePanel(blankIcon.getImage());
                                 player1IconLocation.add(player3IMGPanel);
                    panel.add(player3IconLocation);

                    player4IconLocation = new ImagePanel(blankIcon.getImage());
                player4IconLocation.setBackground(new Color(202, 210, 201));
                                 ImagePanel player4IMGPanel = new ImagePanel(blankIcon.getImage());
                                 player1IconLocation.add(player4IMGPanel);
                    panel.add(player4IconLocation);
              
                
                panel.add(TierPanel);

                panel.setMaximumSize(new java.awt.Dimension(140, 140));
                panel.setMinimumSize(new java.awt.Dimension(140, 140));
                panel.setPreferredSize(new java.awt.Dimension(140, 140));
        
                player4IconLocation.setPreferredSize(new java.awt.Dimension(36, 36));
        
                javax.swing.GroupLayout player4IconLocationLayout = new javax.swing.GroupLayout(player4IconLocation);
                player4IconLocation.setLayout(player4IconLocationLayout);
                player4IconLocationLayout.setHorizontalGroup(
                    player4IconLocationLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGap(0, 36, Short.MAX_VALUE)
                );
                player4IconLocationLayout.setVerticalGroup(
                    player4IconLocationLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGap(0, 36, Short.MAX_VALUE)
                );
        
                player3IconLocation.setPreferredSize(new java.awt.Dimension(36, 36));
        
                javax.swing.GroupLayout player3IconLocationLayout = new javax.swing.GroupLayout(player3IconLocation);
                player3IconLocation.setLayout(player3IconLocationLayout);
                player3IconLocationLayout.setHorizontalGroup(
                    player3IconLocationLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGap(0, 36, Short.MAX_VALUE)
                );
                player3IconLocationLayout.setVerticalGroup(
                    player3IconLocationLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGap(0, 36, Short.MAX_VALUE)
                );
        
                player2IconLocation.setPreferredSize(new java.awt.Dimension(36, 36));
        
                javax.swing.GroupLayout player2IconLocationLayout = new javax.swing.GroupLayout(player2IconLocation);
                player2IconLocation.setLayout(player2IconLocationLayout);
                player2IconLocationLayout.setHorizontalGroup(
                    player2IconLocationLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGap(0, 36, Short.MAX_VALUE)
                );
                player2IconLocationLayout.setVerticalGroup(
                    player2IconLocationLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGap(0, 36, Short.MAX_VALUE)
                );
        
                player1IconLocation.setPreferredSize(new java.awt.Dimension(36, 36));
        
                javax.swing.GroupLayout player1IconLocationLayout = new javax.swing.GroupLayout(player1IconLocation);
                player1IconLocation.setLayout(player1IconLocationLayout);
                player1IconLocationLayout.setHorizontalGroup(
                    player1IconLocationLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGap(0, 36, Short.MAX_VALUE)
                );
                player1IconLocationLayout.setVerticalGroup(
                    player1IconLocationLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGap(0, 36, Short.MAX_VALUE)
                );
        
                javax.swing.GroupLayout TilePanelNameImageLayout = new javax.swing.GroupLayout(TilePanelNameImage);
                TilePanelNameImage.setLayout(TilePanelNameImageLayout);
                TilePanelNameImageLayout.setHorizontalGroup(
                    TilePanelNameImageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGap(0, 70, Short.MAX_VALUE)
                );
                TilePanelNameImageLayout.setVerticalGroup(
                    TilePanelNameImageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGap(0, 18, Short.MAX_VALUE)
                );
        
                TilePanelNameLabel.setText("jLabel1");
        
                javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(panel);
                panel.setLayout(jPanel1Layout);
                jPanel1Layout.setHorizontalGroup(
                    jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel1Layout.createSequentialGroup()
                                .addComponent(player1IconLocation, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(54, 54, 54)
                                .addComponent(player2IconLocation, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(0, 0, Short.MAX_VALUE))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(0, 1, Short.MAX_VALUE)
                                .addComponent(player3IconLocation, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(55, 55, 55)
                                .addComponent(player4IconLocation, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(35, 35, 35)
                        .addComponent(TilePanelNameImage, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(TilePanelNameLabel)
                        .addGap(50, 50, 50))
                );
                jPanel1Layout.setVerticalGroup(
                    jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(player1IconLocation, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(player2IconLocation, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 10, Short.MAX_VALUE)
                        .addComponent(TilePanelNameLabel)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(TilePanelNameImage, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(player4IconLocation, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(player3IconLocation, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addContainerGap())
                );
        
              


        //         player1IconLocation.setMinimumSize(new java.awt.Dimension(36, 36));
        //         player1IconLocation.setPreferredSize(new java.awt.Dimension(36, 36));
        //         player1IconLocation.setMaximumSize(new java.awt.Dimension(36, 36));

        // javax.swing.GroupLayout player1IconLocationLayout = new javax.swing.GroupLayout(player1IconLocation);
        // player1IconLocation.setLayout(player1IconLocationLayout);
        // player1IconLocationLayout.setHorizontalGroup(
        //     player1IconLocationLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        //     .addGap(0, 20, Short.MAX_VALUE)
        // );
        // player1IconLocationLayout.setVerticalGroup(
        //     player1IconLocationLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        //     .addGap(0, 20, Short.MAX_VALUE)
        // );

        // player2IconLocation.setMinimumSize(new java.awt.Dimension(36, 36));
        //         player2IconLocation.setPreferredSize(new java.awt.Dimension(36, 36));
        //         player2IconLocation.setMaximumSize(new java.awt.Dimension(36, 36));

        // javax.swing.GroupLayout player2IconLocationLayout = new javax.swing.GroupLayout(player2IconLocation);
        // player2IconLocation.setLayout(player2IconLocationLayout);
        // player2IconLocationLayout.setHorizontalGroup(
        //     player2IconLocationLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        //     .addGap(0, 20, Short.MAX_VALUE)
        // );
        // player2IconLocationLayout.setVerticalGroup(
        //     player2IconLocationLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        //     .addGap(0, 20, Short.MAX_VALUE)
        // );

        // player4IconLocation.setMinimumSize(new java.awt.Dimension(36, 36));
        //         player4IconLocation.setPreferredSize(new java.awt.Dimension(36, 36));
        //         player4IconLocation.setMaximumSize(new java.awt.Dimension(36, 36));

        // javax.swing.GroupLayout player4IconLocationLayout = new javax.swing.GroupLayout(player4IconLocation);
        // player4IconLocation.setLayout(player4IconLocationLayout);
        // player4IconLocationLayout.setHorizontalGroup(
        //     player4IconLocationLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        //     .addGap(0, 20, Short.MAX_VALUE)
        // );
        // player4IconLocationLayout.setVerticalGroup(
        //     player4IconLocationLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        //     .addGap(0, 20, Short.MAX_VALUE)
        // );

        // player3IconLocation.setMinimumSize(new java.awt.Dimension(36, 36));
        //         player3IconLocation.setPreferredSize(new java.awt.Dimension(36, 36));
        //         player3IconLocation.setMaximumSize(new java.awt.Dimension(36, 36));

        // javax.swing.GroupLayout player3IconLocationLayout = new javax.swing.GroupLayout(player3IconLocation);
        // player3IconLocation.setLayout(player3IconLocationLayout);
        // player3IconLocationLayout.setHorizontalGroup(
        //     player3IconLocationLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        //     .addGap(0, 20, Short.MAX_VALUE)
        // );
        // player3IconLocationLayout.setVerticalGroup(
        //     player3IconLocationLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        //     .addGap(0, 20, Short.MAX_VALUE)
        // );

        //         javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(panel);
        //         panel.setLayout(jPanel1Layout);
        //         jPanel1Layout.setHorizontalGroup(
        //             jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        //             .addGroup(jPanel1Layout.createSequentialGroup()
        //                 .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        //                     .addGroup(jPanel1Layout.createSequentialGroup()
        //                         .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        //                             .addGroup(jPanel1Layout.createSequentialGroup()
        //                                 .addGap(36, 36, 36)
        //                                 .addComponent(TierPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        //                             .addGroup(jPanel1Layout.createSequentialGroup()
        //                                 .addGap(48, 48, 48)
        //                                 .addComponent(TilePanelNameLabel)))
        //                         .addGap(0, 34, Short.MAX_VALUE))
        //                     .addGroup(jPanel1Layout.createSequentialGroup()
        //                         .addContainerGap()
        //                         .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        //                             .addGroup(jPanel1Layout.createSequentialGroup()
        //                                 .addComponent(player1IconLocation, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        //                                 .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        //                                 .addComponent(player2IconLocation, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        //                             .addGroup(jPanel1Layout.createSequentialGroup()
        //                                 .addComponent(player3IconLocation, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        //                                 .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        //                                 .addComponent(player4IconLocation, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))))
        //                 .addContainerGap())
        //         );
        //         jPanel1Layout.setVerticalGroup(
        //             jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        //             .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
        //                 .addContainerGap()
        //                 .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        //                     .addComponent(player1IconLocation, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        //                     .addComponent(player2IconLocation, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        //                 .addGap(44, 44, 44)
        //                 .addComponent(TilePanelNameLabel)
        //                 .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
        //                 .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        //                     .addGroup(jPanel1Layout.createSequentialGroup()
        //                         .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        //                         .addComponent(TierPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        //                         .addGap(2, 2, 2)
        //                         .addComponent(player3IconLocation, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        //                     .addGroup(jPanel1Layout.createSequentialGroup()
        //                         .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        //                         .addComponent(player4IconLocation, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
        //                 .addContainerGap())
        //         );
        
            
                








                // adding blackJPanel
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

 
    

