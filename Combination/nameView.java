
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPopupMenu;
import javax.swing.JTextField;

import java.awt.*;
import java.awt.event.ActionEvent;





public class nameView extends JPanel{
    String playName1;
    String playName2;
    String playName3;
    String playName4;
    private MyListener listener;
        public nameView(MyListener listener)
        {
            this.listener= listener;
                // setting up black JPanel
                JPanel panel = new JPanel();
             

                // creating button on external JPanel
               
                           JLabel lblPlayer1 = new javax.swing.JLabel();
                JLabel lblPlayer2 = new javax.swing.JLabel();
           JLabel lblPlayer3 = new javax.swing.JLabel();
           JLabel lblPlayer4 = new javax.swing.JLabel();
           JTextField player1TextField = new javax.swing.JTextField();
           JTextField player2TextField = new javax.swing.JTextField();
           JTextField player3TextField = new javax.swing.JTextField();
           JTextField player4TextField = new javax.swing.JTextField();
           JButton enterButton = new javax.swing.JButton("Enter");

                // adding button to the black JPanel
                
                panel.add(lblPlayer1);
                panel.add(lblPlayer2);
                panel.add(lblPlayer3);
                panel.add(lblPlayer4);
                panel.add(player1TextField);
                panel.add(player2TextField);
                panel.add(player3TextField);
                panel.add(player4TextField);
                panel.add(enterButton);

                          //sets label text
          lblPlayer1.setText("Player1 Name");
    
          lblPlayer2.setText("Player 2 Name");
  
          lblPlayer3.setText("Player 3 Name");
  
          lblPlayer4.setText("Player 4 Name");

          enterButton.setSize(15, 10);

          /////////////////////////////////////////////////////////////////////////////////////////////////////
            javax.swing.GroupLayout layout = new javax.swing.GroupLayout(panel);
            panel.setLayout(layout);
            layout.setHorizontalGroup(
                layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(layout.createSequentialGroup()
                            .addGap(47, 47, 47)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addGroup(layout.createSequentialGroup()
                                    .addComponent(lblPlayer4)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(player4TextField, javax.swing.GroupLayout.PREFERRED_SIZE, 161, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGroup(layout.createSequentialGroup()
                                    .addComponent(lblPlayer3)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(player3TextField, javax.swing.GroupLayout.PREFERRED_SIZE, 161, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                    .addComponent(lblPlayer2)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(player2TextField, javax.swing.GroupLayout.PREFERRED_SIZE, 161, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                    .addComponent(lblPlayer1)
                                    .addGap(58, 58, 58)
                                    .addComponent(player1TextField, javax.swing.GroupLayout.PREFERRED_SIZE, 161, javax.swing.GroupLayout.PREFERRED_SIZE))))
                        .addGroup(layout.createSequentialGroup()
                            .addGap(150, 150, 150)
                            .addComponent(enterButton)))
                    .addContainerGap(68, Short.MAX_VALUE))
            );
            layout.setVerticalGroup(
                layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addGap(53, 53, 53)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(lblPlayer1)
                        .addComponent(player1TextField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(33, 33, 33)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(lblPlayer2)
                        .addComponent(player2TextField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(29, 29, 29)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(lblPlayer3)
                        .addComponent(player3TextField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(30, 30, 30)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(lblPlayer4)
                        .addComponent(player4TextField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(18, 18, 18)
                    .addComponent(enterButton)
                    .addContainerGap(34, Short.MAX_VALUE))
            );
    
          ///////////////////////////////////////////////////////////////////////////////////////////////////////

          enterButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                            EventQueue.invokeLater(new Runnable() {
                    @Override
                    public void run() {
                        

                        if (player1TextField.getText().isEmpty()  || player2TextField.getText().isEmpty() || player3TextField.getText().isEmpty()  || player4TextField.getText().isEmpty()   || player1TextField.getText().contains("[") || player1TextField.getText().contains("]") || player2TextField.getText().contains("[") || player2TextField.getText().contains("]") || player3TextField.getText().contains("[") || player3TextField.getText().contains("]") || player4TextField.getText().contains("[") || player4TextField.getText().contains("]") ) {
                           
                            JOptionPane.showMessageDialog(null, "A player's name is blank or may contain '[' or ']', this is an invalid name character!");

                        } else {
                            String[] i = {player1TextField.getText(), player2TextField.getText(), player3TextField.getText(), player4TextField.getText()};

                        listener.updateInformation("Menu", i);
                        }


                        
                        
                    }
                });
            }
        });


                // adding blackJPanel
                add(panel);
        }
}



