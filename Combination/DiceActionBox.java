import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.net.URL;



public class DiceActionBox extends JDialog {
    public ImageIcon imageIcon = new ImageIcon("src\img\\Dice_3.png");
    public JButton imageButton = new JButton(imageIcon);

    public DiceActionBox(Frame parent, String title, boolean modal, int roll) {
        super(parent, title, modal);
        initComponents(roll);
    }

    private void initComponents(int roll) {
      

        JPanel panel = new JPanel(new GridLayout(0, 1));
        ImageIcon Dice = new ImageIcon("src\img\\Dice.gif"); 
        //ImageIcon initialIcon = createAnimatedIcon("path/to/your/animated.gif", 100, 100);
        ImageIcon DiceRoll1 = new ImageIcon("src\img\\Dice1.png");
        ImageIcon DiceRoll2 = new ImageIcon("src\img\\Dice2.png");
        ImageIcon DiceRoll3 = new ImageIcon("src\img\\Dice3.png");
        ImageIcon DiceRoll4 = new ImageIcon("src\img\\Dice4.png");
        ImageIcon DiceRoll5 = new ImageIcon("src\img\\Dice5.png");
        ImageIcon DiceRoll6 = new ImageIcon("src\img\\Dice6.png");

        imageButton.setIcon((Dice));
        Dimension newDim = new Dimension(200, 200);
        imageButton.setMinimumSize(newDim);
        imageButton.setPreferredSize(newDim);
        imageButton.setMaximumSize(newDim);
        imageButton.setSize(newDim);
        imageButton.revalidate();

        imageButton.setBorderPainted(false);
        imageButton.setFocusPainted(false);
        imageButton.setContentAreaFilled(false);

        imageButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setTitle("You got a " + roll);

                switch (roll) {
                    case 1:
                        updateImage((DiceRoll1));
                        break;
                    case 2:
                        updateImage((DiceRoll2));
                        break;
                    case 3:
                        updateImage((DiceRoll3));
                        break;
                    case 4:
                        updateImage((DiceRoll4));
                        break;
                    case 5:
                        updateImage((DiceRoll5));
                        break;
                    case 6:
                        updateImage((DiceRoll6));
                        break;
                }

                Timer timer = new Timer(1000, new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        dispose();
                        ((Timer) e.getSource()).stop(); // Stop the timer after executing once
                    }
                });
        
                timer.start();
      
        
            }
            
            
        });

        panel.add(imageButton);
        getContentPane().add(panel);

        pack();
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                DiceActionBox dialog = new DiceActionBox(new JFrame(), "Custom Image OptionPane", true, 1);
                dialog.setVisible(true);
            }
        });
    }

    private void updateImage(ImageIcon newImageIcon) {
        if (newImageIcon != null) {
            imageButton.setIcon(newImageIcon);
            imageButton.revalidate();
            imageButton.repaint();
        } else {
            System.err.println("Error loading the new image.");
        }
    }


    

  
}