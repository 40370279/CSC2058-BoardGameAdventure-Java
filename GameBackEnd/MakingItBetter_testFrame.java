import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

//has function for fake dice roll
//has function for going back tiles


public class MakingItBetter_testFrame extends JFrame { // this is a JFrame creator used to test the linked list
    private JTextField fileNameTextField; 
    private JTextArea textArea;
    private MainGame MIB;
    private static PlayerNameMaker m = new PlayerNameMaker();
    
    private JButton RollDiceButton, GoBackButton;

    /**
     * default constructor
     */
    public MakingItBetter_testFrame() {
        MIB = new MainGame();
        fileNameTextField = new JTextField();
        textArea = new JTextArea();
        
        //Create a panel for the buttons to reside.
         
        JPanel buttonPanel = new JPanel();

        RollDiceButton = new JButton("Roll");
        GoBackButton = new JButton("Go Back");
        

        // Instantiate an action listener to listen for button click events
        NotepadButtonListener buttonListener = new NotepadButtonListener();

        // attach our action listener to the buttons
        RollDiceButton.addActionListener(buttonListener);
        GoBackButton.addActionListener(buttonListener);

        buttonPanel.add(RollDiceButton);
        buttonPanel.add(GoBackButton);

        // set the layout of the JFrame
        this.setLayout(new BorderLayout());

       
        add(fileNameTextField, BorderLayout.NORTH);
        add(textArea, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);

        // show the frame
        setPreferredSize(new Dimension(400, 300));
        pack();
        setVisible(true);
        
        textArea.append(MIB.displayBoard());
        textArea.setEditable(false);
        
        MIB.player1.setName(m.playName1);
        //m.setVisible(true);
        //setNames();
    }

    public static void nameSetter(){
        m.setVisible(true);
    }

    class NotepadButtonListener implements ActionListener {

        @Override
        public void actionPerformed(ActionEvent e) {
            JButton sourceButton = (JButton) e.getSource();

            if (sourceButton.equals(RollDiceButton)) {             //BUTTON USED FOR ROLLING DICE
                System.out.println("Dice Rolled");

                //clears text then replaces with roll
                textArea.selectAll();
                textArea.replaceSelection("");
                textArea.append(MIB.diceRoll());
            } 
            else if (sourceButton.equals(GoBackButton)) {               //GO BACK FUNCTION
                System.out.println("Dice Rolled");

                //clears text then replaces with roll
                textArea.selectAll();
                textArea.replaceSelection("");
                textArea.append(MIB.rollPlayer(-2,MainGame.getTurn()));
            } 
            
            
            else {
                System.out.println("Unknown button pressed");
            }
        }
    }

    //runs application
    public static void main(String[] args) {
        //makes JFrame
        new MakingItBetter_testFrame();
        nameSetter();
    }
}
