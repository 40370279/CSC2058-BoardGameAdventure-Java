package DemoPackage;

import java.awt.EventQueue;

import javax.swing.JFrame;

public class MonopolyBoard extends JFrame {
    public MonopolyBoard() {
        super("Monopoly Board"); // Set the title of the window
        setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);
        setSize(800, 800); // Set the size of the window

        BoardPanel board = new BoardPanel();
        add(board);
    }

    // If you have a main method for testing, you can include it here
    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            @Override
            public void run() {
                MonopolyBoard frame = new MonopolyBoard();
                frame.setVisible(true); // Make the frame visible
            }
        });
    }
}
