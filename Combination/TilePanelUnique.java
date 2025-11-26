
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Image;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;




public class TilePanelUnique extends JPanel{

    
    //public ImagePanel TilePanelNameImage;
//public JButton TilePanelNameImage;
    // public JPanel player1IconLocation;
    // public JPanel player2IconLocation ;
    // public JPanel player3IconLocation;
    // public JPanel player4IconLocation ;
    public ImagePanel TilePanelNameImage;

    public ImagePanel player1IconLocation;
    public ImagePanel player2IconLocation;
    public ImagePanel player3IconLocation;
    public ImagePanel player4IconLocation;
    public JPanel panel = new JPanel();

    public void setPiece(int player, Boolean i){

        ImageIcon blankIcon = new ImageIcon("src\img\\blank_Icon_Unique.png");
        ImageIcon player1Icon = new ImageIcon("src\img\\player1_Icon_Unique.png");
        ImageIcon player2Icon = new ImageIcon("src\img\\player2_Icon_Unique.png");
        ImageIcon player3Icon = new ImageIcon("src\img\\player3_Icon_Unique.png");
        ImageIcon player4Icon = new ImageIcon("src\img\\player4_Icon_Unique.png");
        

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

        // player1IconLocation = new ImagePanel(blankIcon.getImage());
        // player1IconLocation.setBackground(Color.red);
                        
        //                  player1IconLocation.add(player1IMGPanel);
        //     panel.add(player1IconLocation);

        //     player2IconLocation = new ImagePanel(blankIcon.getImage());
        //     player2IconLocation.setBackground(Color.red);
        //                  ImagePanel player2IMGPanel = new ImagePanel(blankIcon.getImage());
        //                  player2IconLocation.add(player2IMGPanel);
        //     panel.add(player2IconLocation);

        //     player3IconLocation = new ImagePanel(blankIcon.getImage());
        // player3IconLocation.setBackground(Color.red);
        //                  ImagePanel player3IMGPanel = new ImagePanel(blankIcon.getImage());
        //                  player1IconLocation.add(player3IMGPanel);
        //     panel.add(player3IconLocation);

        //     player4IconLocation = new ImagePanel(blankIcon.getImage());
        // player4IconLocation.setBackground(Color.red);
        //                  ImagePanel player4IMGPanel = new ImagePanel(blankIcon.getImage());
        //                  player1IconLocation.add(player4IMGPanel);
        //     panel.add(player4IconLocation);


    
       

        public TilePanelUnique(int tier)
        {ImageIcon GoImg = new ImageIcon("src\img\\GO_Icon.png");
        ImageIcon ChanceImg = new ImageIcon("src\img\\ChanceIcon.png");

        ImageIcon blankIcon = new ImageIcon("src\img\\blank_Icon_Unique.png");

                // setting up JPanel
                
                panel.setPreferredSize(new Dimension(140, 140));
                

                // creating label and panels on external JPanel
                
                
                //  player1IconLocation = new JPanel(); 
                //  player2IconLocation = new JPanel();
                //  player3IconLocation = new JPanel(); 
                //  player4IconLocation = new JPanel(); 
                

                
                // panel.add(player1IconLocation);
                // panel.add(player2IconLocation);
                // panel.add(player3IconLocation);
                // panel.add(player4IconLocation);
                System.out.println(tier);
                switch(tier){
                    default:
                     TilePanelNameImage = new ImagePanel(ChanceImg.getImage());
                    
                                      ImagePanel InnerPanel = new ImagePanel(ChanceImg.getImage());
                                      TilePanelNameImage.add(InnerPanel);
                        panel.add(TilePanelNameImage);
                    break;
                    case 7:
                     TilePanelNameImage = new ImagePanel(GoImg.getImage());
                    
                                      InnerPanel = new ImagePanel(GoImg.getImage());
                                      TilePanelNameImage.add(InnerPanel);
                        panel.add(TilePanelNameImage);
                    break;
                    
                }

         
                    
                // ImageIcon ChanceImg = new ImageIcon("Combination\\GO_Icon.png");
                // TilePanelNameImage = new JButton(ChanceImg); 
                // panel.add(TilePanelNameImage);

                player1IconLocation = new ImagePanel(blankIcon.getImage());
                
                                 ImagePanel player1IMGPanel = new ImagePanel(blankIcon.getImage());
                                 player1IconLocation.add(player1IMGPanel);
                    panel.add(player1IconLocation);

                    player2IconLocation = new ImagePanel(blankIcon.getImage());
                    
                                 ImagePanel player2IMGPanel = new ImagePanel(blankIcon.getImage());
                                 player2IconLocation.add(player2IMGPanel);
                    panel.add(player2IconLocation);

                    player3IconLocation = new ImagePanel(blankIcon.getImage());
                
                                 ImagePanel player3IMGPanel = new ImagePanel(blankIcon.getImage());
                                 player1IconLocation.add(player3IMGPanel);
                    panel.add(player3IconLocation);

                    player4IconLocation = new ImagePanel(blankIcon.getImage());
                
                                 ImagePanel player4IMGPanel = new ImagePanel(blankIcon.getImage());
                                 player1IconLocation.add(player4IMGPanel);
                    panel.add(player4IconLocation);
                
                
                javax.swing.GroupLayout TilePanelNameImageLayout = new javax.swing.GroupLayout(TilePanelNameImage);
                TilePanelNameImage.setLayout(TilePanelNameImageLayout);
                TilePanelNameImageLayout.setHorizontalGroup(
                    TilePanelNameImageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGap(0, 54, Short.MAX_VALUE)
                );
                TilePanelNameImageLayout.setVerticalGroup(
                    TilePanelNameImageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGap(0, 56, Short.MAX_VALUE)
                );
              
                panel.setBackground(new java.awt.Color(72, 125, 80));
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
        
                TilePanelNameImageLayout = new javax.swing.GroupLayout(TilePanelNameImage);
                TilePanelNameImage.setLayout(TilePanelNameImageLayout);
                TilePanelNameImageLayout.setHorizontalGroup(
                    TilePanelNameImageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGap(0, 54, Short.MAX_VALUE)
                );
                TilePanelNameImageLayout.setVerticalGroup(
                    TilePanelNameImageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGap(0, 56, Short.MAX_VALUE)
                );
        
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
                                .addGap(0, 0, Short.MAX_VALUE)
                                .addComponent(player3IconLocation, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(55, 55, 55)
                                .addComponent(player4IconLocation, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel1Layout.createSequentialGroup()
                            .addGap(0, 0, Short.MAX_VALUE)
                            .addComponent(TilePanelNameImage, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(0, 0, Short.MAX_VALUE)))
                );
                jPanel1Layout.setVerticalGroup(
                    jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(player1IconLocation, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 56, Short.MAX_VALUE)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(player4IconLocation, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(player3IconLocation, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addContainerGap())
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(player2IconLocation, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel1Layout.createSequentialGroup()
                            .addGap(0, 0, Short.MAX_VALUE)
                            .addComponent(TilePanelNameImage, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(0, 0, Short.MAX_VALUE)))
                );
                player1IconLocation.setBackground(new Color(72,125,80));
                player2IconLocation.setBackground(new Color(72,125,80));
                player3IconLocation.setBackground(new Color(72,125,80));
                player4IconLocation.setBackground(new Color(72,125,80));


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
        //                 .addContainerGap()
        //                 .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        //                     .addComponent(player1IconLocation, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        //                     .addComponent(player3IconLocation, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        //                 .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        //                 .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        //                     .addComponent(player2IconLocation, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        //                     .addComponent(player4IconLocation, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        //                 .addContainerGap())
        //             .addGroup(jPanel1Layout.createSequentialGroup()
        //                 .addGap(45, 45, 45)
        //                 .addComponent(TilePanelNameImage, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        //                 .addContainerGap(41, Short.MAX_VALUE))
        //         );
        //         jPanel1Layout.setVerticalGroup(
        //             jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        //             .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
        //                 .addContainerGap()
        //                 .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        //                     .addComponent(player1IconLocation, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        //                     .addComponent(player2IconLocation, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        //                 .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 15, Short.MAX_VALUE)
        //                 .addComponent(TilePanelNameImage, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        //                 .addGap(17, 17, 17)
        //                 .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        //                     .addComponent(player3IconLocation, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        //                     .addComponent(player4IconLocation, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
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


