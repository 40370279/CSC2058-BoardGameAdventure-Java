
import java.awt.Color;
import java.awt.Dimension;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;




public class rulesView extends JPanel{
    private MyListener listener;
        public rulesView(MyListener listener)
        {
            this.listener = listener;
                // setting up black JPanel
                JPanel panel = new JPanel();
                panel.setPreferredSize(new Dimension(220, 40));
                panel.setBackground(Color.YELLOW);


                panel.add(new JLabel("Game Rules Placeholder"));
                

              
                JButton exitButton = new JButton("Exit");
                add(exitButton);
        
        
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


                // adding blackJPanel
                add(panel);
        }
}
