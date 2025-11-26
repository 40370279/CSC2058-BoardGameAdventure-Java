import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;


public class TestView extends JPanel{
    private MyListener listener;
    public TilePanelUnique Tile1;
    public TilePanel Tile2;
    public TilePanel Tile3;
    public TilePanel Tile4;
    public TilePanel Tile5;
    public TilePanel Tile6;
    public TilePanel Tile7;
    public TilePanel Tile8;
    public TilePanelUnique Tile9;
    public TilePanel Tile10;
    public TilePanel Tile11;
    public TilePanel Tile12;
    public TilePanel Tile13;
    public TilePanel Tile14;
    public TilePanel Tile15;
    public TilePanel Tile16;
    public TilePanel Tile17;
    public TilePanel Tile18;
    public TilePanelUnique Tile19;
    public TilePanel Tile20;
    public TilePanel Tile21;
    public TilePanel Tile22;
    public TilePanel Tile23;
    public TilePanel Tile24;
    public MainGame MIB;
    public JPanel MiddlePartPanel;
    public playerInformationTile PIT;
    

        public TestView(MainGame MIB, MyListener listener)
        {
            this.MIB = MIB;
            this.listener= listener;
               
                JPanel panel = new JPanel();
                while(MIB.theBoard.getHeadNode().getID()!=0){MIB.theBoard.moveHead();}
                int tier = MIB.theBoard.getHeadNode().getTier();

                
PIT = new playerInformationTile(MIB.player1, MIB.player2, MIB.player3,MIB.player4);
                //creating tile objects for board
            
                Tile1 = new TilePanelUnique(tier); MIB.theBoard.moveHead(); tier = MIB.theBoard.getHeadNode().getTier();
                Tile2 = new TilePanel(tier);  MIB.theBoard.moveHead(); tier = MIB.theBoard.getHeadNode().getTier();
Tile3 = new TilePanel(tier);  MIB.theBoard.moveHead(); tier = MIB.theBoard.getHeadNode().getTier();
Tile4 = new TilePanel(tier);  MIB.theBoard.moveHead(); tier = MIB.theBoard.getHeadNode().getTier();
Tile5 = new TilePanel(tier);  MIB.theBoard.moveHead(); tier = MIB.theBoard.getHeadNode().getTier();
Tile6 = new TilePanel(tier);  MIB.theBoard.moveHead(); tier = MIB.theBoard.getHeadNode().getTier();
Tile7 = new TilePanel(tier);  MIB.theBoard.moveHead(); tier = MIB.theBoard.getHeadNode().getTier();
Tile8 = new TilePanel(tier);  MIB.theBoard.moveHead(); tier = MIB.theBoard.getHeadNode().getTier();
Tile9 = new TilePanelUnique(tier);  MIB.theBoard.moveHead(); tier = MIB.theBoard.getHeadNode().getTier();
Tile10 = new TilePanel(tier);  MIB.theBoard.moveHead(); tier = MIB.theBoard.getHeadNode().getTier();
Tile11 = new TilePanel(tier);  MIB.theBoard.moveHead(); tier = MIB.theBoard.getHeadNode().getTier();
Tile12 = new TilePanel(tier);  MIB.theBoard.moveHead(); tier = MIB.theBoard.getHeadNode().getTier();
Tile13 = new TilePanel(tier);  MIB.theBoard.moveHead(); tier = MIB.theBoard.getHeadNode().getTier();
Tile14 = new TilePanel(tier);  MIB.theBoard.moveHead(); tier = MIB.theBoard.getHeadNode().getTier();
Tile15 = new TilePanel(tier);  MIB.theBoard.moveHead(); tier = MIB.theBoard.getHeadNode().getTier();
Tile16 = new TilePanel(tier);  MIB.theBoard.moveHead(); tier = MIB.theBoard.getHeadNode().getTier();
Tile17 = new TilePanel(tier);  MIB.theBoard.moveHead(); tier = MIB.theBoard.getHeadNode().getTier();
Tile18 = new TilePanel(tier);  MIB.theBoard.moveHead(); tier = MIB.theBoard.getHeadNode().getTier();
Tile19 = new TilePanelUnique(tier);  MIB.theBoard.moveHead(); tier = MIB.theBoard.getHeadNode().getTier();
Tile20 = new TilePanel(tier);  MIB.theBoard.moveHead(); tier = MIB.theBoard.getHeadNode().getTier();
Tile21 = new TilePanel(tier);  MIB.theBoard.moveHead(); tier = MIB.theBoard.getHeadNode().getTier();
Tile22 = new TilePanel(tier);  MIB.theBoard.moveHead(); tier = MIB.theBoard.getHeadNode().getTier();
Tile23 = new TilePanel(tier);  MIB.theBoard.moveHead(); tier = MIB.theBoard.getHeadNode().getTier();
Tile24 = new TilePanel(tier);
MiddlePartPanel = new JPanel();

              
                

                // creating button on external JPanel
                
                JButton RollDiceButton = new JButton("Roll");
                JButton GoBackButton = new JButton("Go Back");
                JTextArea txtarea = new JTextArea();

                // adding button to the black JPanel
                panel.setPreferredSize(new Dimension(1480, 800));
            

                panel.add(Tile1);
panel.add(Tile2);
panel.add(Tile3);
panel.add(Tile4);
panel.add(Tile5);
panel.add(Tile6);
panel.add(Tile7);
panel.add(Tile8);
panel.add(Tile9);
panel.add(Tile10);
panel.add(Tile11);
panel.add(Tile12);
panel.add(Tile13);
panel.add(Tile14);
panel.add(Tile15);
panel.add(Tile16);
panel.add(Tile17);
panel.add(Tile18);
panel.add(Tile19);
panel.add(Tile20);
panel.add(Tile21);
panel.add(Tile22);
panel.add(Tile23);
panel.add(Tile24);
panel.add(MiddlePartPanel);

//panel.add(txtarea);
MiddlePartPanel.add(RollDiceButton);
MiddlePartPanel.add(PIT);
MiddlePartPanel.setBackground(new Color(113, 173, 105));
panel.setBackground(new Color(56, 64, 55));
//panel.add(GoBackButton);

                //naming tiles
                //moves pointer
                while(MIB.theBoard.getHeadNode().getID()!=0){MIB.theBoard.moveHead();}
                MIB.theBoard.moveHead();
                Tile2.TilePanelNameLabel.setText(MIB.theBoard.getHeadNode().getTileName());MIB.theBoard.moveHead();
                Tile3.TilePanelNameLabel.setText(MIB.theBoard.getHeadNode().getTileName());MIB.theBoard.moveHead();
                Tile4.TilePanelNameLabel.setText(MIB.theBoard.getHeadNode().getTileName());MIB.theBoard.moveHead();
                Tile5.TilePanelNameLabel.setText(MIB.theBoard.getHeadNode().getTileName());MIB.theBoard.moveHead();
                Tile6.TilePanelNameLabel.setText(MIB.theBoard.getHeadNode().getTileName());MIB.theBoard.moveHead();
                Tile7.TilePanelNameLabel.setText(MIB.theBoard.getHeadNode().getTileName());MIB.theBoard.moveHead();
                Tile8.TilePanelNameLabel.setText(MIB.theBoard.getHeadNode().getTileName());MIB.theBoard.moveHead();
                MIB.theBoard.moveHead();
                Tile10.TilePanelNameLabel.setText(MIB.theBoard.getHeadNode().getTileName());MIB.theBoard.moveHead();
                Tile11.TilePanelNameLabel.setText(MIB.theBoard.getHeadNode().getTileName());MIB.theBoard.moveHead();
                Tile12.TilePanelNameLabel.setText(MIB.theBoard.getHeadNode().getTileName());MIB.theBoard.moveHead();
                Tile13.TilePanelNameLabel.setText(MIB.theBoard.getHeadNode().getTileName());MIB.theBoard.moveHead();
                Tile14.TilePanelNameLabel.setText(MIB.theBoard.getHeadNode().getTileName());MIB.theBoard.moveHead();
                Tile15.TilePanelNameLabel.setText(MIB.theBoard.getHeadNode().getTileName());MIB.theBoard.moveHead();
                Tile16.TilePanelNameLabel.setText(MIB.theBoard.getHeadNode().getTileName());MIB.theBoard.moveHead();
                Tile17.TilePanelNameLabel.setText(MIB.theBoard.getHeadNode().getTileName());MIB.theBoard.moveHead();
                Tile18.TilePanelNameLabel.setText(MIB.theBoard.getHeadNode().getTileName());MIB.theBoard.moveHead();
                MIB.theBoard.moveHead();
                Tile20.TilePanelNameLabel.setText(MIB.theBoard.getHeadNode().getTileName());MIB.theBoard.moveHead();
                Tile21.TilePanelNameLabel.setText(MIB.theBoard.getHeadNode().getTileName());MIB.theBoard.moveHead();
                Tile22.TilePanelNameLabel.setText(MIB.theBoard.getHeadNode().getTileName());MIB.theBoard.moveHead();
                Tile23.TilePanelNameLabel.setText(MIB.theBoard.getHeadNode().getTileName());MIB.theBoard.moveHead();
                Tile24.TilePanelNameLabel.setText(MIB.theBoard.getHeadNode().getTileName());MIB.theBoard.moveHead();
                

            

                javax.swing.GroupLayout layout = new javax.swing.GroupLayout(panel);
                panel.setLayout(layout);
                
                layout.setHorizontalGroup(
                    layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(19, 19, 19)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(Tile23, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(Tile24, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(Tile1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(Tile2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addComponent(Tile3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addComponent(Tile4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addComponent(Tile5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addComponent(Tile6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addComponent(Tile7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addComponent(Tile8, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addComponent(MiddlePartPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(Tile22, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(320, 320, 320))
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(Tile21, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(Tile20, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addComponent(Tile19, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(Tile18, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(Tile17, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(Tile16, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(Tile15, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(Tile14, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(Tile13, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(Tile12, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(Tile11, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(Tile10, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(Tile9, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                );
                layout.setVerticalGroup(
                    layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(Tile9, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(Tile8, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(Tile7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(Tile6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(Tile5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(Tile4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(Tile3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(Tile2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addGroup(layout.createSequentialGroup()
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(Tile10, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(Tile11, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(Tile12, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(layout.createSequentialGroup()
                                        .addGap(6, 6, 6)
                                        .addComponent(MiddlePartPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(Tile1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(Tile24, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(Tile23, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(Tile22, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(Tile13, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(Tile14, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(Tile15, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(Tile16, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(Tile17, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(Tile18, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(Tile19, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(Tile20, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(Tile21, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addContainerGap(205, Short.MAX_VALUE))
                );
        

                javax.swing.GroupLayout BoardCentreLayout = new javax.swing.GroupLayout(MiddlePartPanel);
        MiddlePartPanel.setLayout(BoardCentreLayout);
        BoardCentreLayout.setHorizontalGroup(
            BoardCentreLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, BoardCentreLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(PIT, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 46, Short.MAX_VALUE)
                .addComponent(RollDiceButton)
                .addGap(253, 253, 253))
        );
        BoardCentreLayout.setVerticalGroup(
            BoardCentreLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(BoardCentreLayout.createSequentialGroup()
                .addGroup(BoardCentreLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(BoardCentreLayout.createSequentialGroup()
                        .addGap(69, 69, 69)
                        .addComponent(RollDiceButton))
                    .addGroup(BoardCentreLayout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(PIT, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(125, Short.MAX_VALUE))
        );
                
                        for(int i=1; i<5; i++){
                            iconUpdatePart1(i);
                            
                            iconUpdatePart2(i);}


                //adding panels
                panel.add(Tile1);
                

      RollDiceButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                            EventQueue.invokeLater(new Runnable() {
                    @Override
                    public void run() {
                        
                        int i = MIB.getTurn();
                            iconUpdatePart1(i);
                            MIB.diceRoll();
                            iconUpdatePart2(i);
                        
                    }
                });
            }
        });

        GoBackButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                            EventQueue.invokeLater(new Runnable() {
                    @Override
                    public void run() {
                        
                        
                        txtarea.selectAll();
                        txtarea.replaceSelection("");
                        txtarea.append(MIB.rollPlayer(-2,MainGame.getTurn()));
                        
                    }
                });
            }
        });

        PIT.setPreferredSize(new java.awt.Dimension(250, 135));
        PIT.setMaximumSize(new java.awt.Dimension(250, 35));
        PIT.setMinimumSize(new java.awt.Dimension(250, 135));


                // adding blackJPanel
                add(panel);
        }


        public Object tileMatchUP(int i){
            TilePanel result = null;
            TilePanelUnique resultU = null;
            //System.out.println("####################### owo >:)"+i);
            switch(i){
                case 0:
                resultU = Tile1;
break;
case 1:
                result = Tile2;
break;
case 2:
                result = Tile3;
break;
case 3:
                result = Tile4;
break;
case 4:
                result = Tile5;
break;
case 5:
                result = Tile6;
break;
case 6:
                result = Tile7;
break;
case 7:
                result = Tile8;
break;
case 8:
                resultU = Tile9;
break;
case 9:
                result = Tile10;
break;
case 10:
                result = Tile11;
break;
case 11:
                result = Tile12;
break;
case 12:
                result = Tile13;
break;
case 13:
                result = Tile14;
break;
case 14:
                result = Tile15;
break;
case 15:
                result = Tile16;
break;
case 16:
                result = Tile17;
break;
case 17:
                result = Tile18;
break;
case 18:
                resultU = Tile19;
break;
case 19:
                result = Tile20;
break;
case 20:
                result = Tile21;
break;
case 21:
                result = Tile22;
break;
case 22:
                result = Tile23;
break;
case 23:
                result = Tile24;
break;

            



            }
            if(result==null){return resultU;}
            else{return result;}
        }





        public void iconUpdatePart1(int i){


            
            System.out.println(i+"Turn check");
            while(MIB.theBoard.getHeadNode().getPlayer(i)==false){MIB.theBoard.moveHead();}
            TilePanel result = null;
            TilePanelUnique resultU = null;

            if(tileMatchUP(MIB.theBoard.getHeadNode().getID()) instanceof TilePanelUnique){
                resultU = (TilePanelUnique) tileMatchUP(MIB.theBoard.getHeadNode().getID());
                resultU.setPiece(i, false); 
            }else{result = (TilePanel) tileMatchUP(MIB.theBoard.getHeadNode().getID()); 
                result.setPiece(i, false); }



            
        }

        public void iconUpdatePart2(int i){

            
            while(MIB.theBoard.getHeadNode().getPlayer(i)==false){MIB.theBoard.moveHead();}
            TilePanel result = null;
            TilePanelUnique resultU = null;

            if(tileMatchUP(MIB.theBoard.getHeadNode().getID()) instanceof TilePanelUnique){
                resultU = (TilePanelUnique) tileMatchUP(MIB.theBoard.getHeadNode().getID());
                resultU.setPiece(i, true); 
            }else{result = (TilePanel) tileMatchUP(MIB.theBoard.getHeadNode().getID()); 
                result.setPiece(i, true); 

            }
        }

        public void updateColor(int id){
            TilePanel pnl = (TilePanel) tileMatchUP(id);
        pnl.setBackground(Color.white);
        }
        
       public void updateColor(int i, int id){
        TilePanel pnl = (TilePanel) tileMatchUP(id);


        switch(i){
            case 1:
                pnl.setBackground(new Color(78,212,106));
            break;

            case 2:
                pnl.setBackground(new Color(78,116,212));
            break;

            case 3:
                pnl.setBackground(new Color(211,150,18));
            break;

            case 4:
                pnl.setBackground(new Color(212 ,78,78));
            break;

        }
       }


}






