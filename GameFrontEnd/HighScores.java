package com.mycompany.highscoresproject;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.PriorityQueue;



class HighScore //one singular players high score
{
    String username; //initialising username string
    int score; //initialising score integer
 
    
    public HighScore(String username, int score) 
    {
        this.username = username; //referencing parameter username to string variable username
        this.score = score; //referencing parameter score to int variable score
    }
}




public class HighScores extends JFrame //multiple high scores
{


    PriorityQueue<HighScore> scores; //initialising scores priority queue 
    int maxSize; //initialising variable to store the max number of high scores
    
    public HighScores(int maxSize) 
    {
        this.scores = new PriorityQueue<>((a, b) -> b.score - a.score); //new instance of scores (priority queue) - to be sorted in descending order
        this.maxSize = maxSize; //new instance of max size
    }
    



    public void addScore(String username, int score) 
    {
        HighScore newScore = new HighScore(username, score); //creates a new high score object with parameters username and score
        scores.offer(newScore); // inserts the high score object created in to the scores queue
        
        if (scores.size() > maxSize) // checks if the scores queue is bigger than the max scores allowed
        {
            scores.poll(); // removes the lowest score
        }
    }
    



    public void printTopScores() 
    {
        // Create a JFrame to hold the table
        JFrame frame = new JFrame("High Scores");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(800, 800);
    
        // Create a table model
        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("Username");
        model.addColumn("Score");
    
        // Fill the table model with top scores
        PriorityQueue<HighScore> sortedScores = new PriorityQueue<>(scores);
        while (!sortedScores.isEmpty()) {
            HighScore score = sortedScores.poll();
            model.addRow(new Object[]{score.username, score.score});
        }
    
        // Create and configure the JTable
        JTable table = new JTable(model);
        table.setPreferredScrollableViewportSize(new Dimension(300, 200));
        table.setFillsViewportHeight(true);
    
        // Set font
        Font headerFont = new Font("SansSerif", Font.BOLD, 18); // Specify your desired font, style, and size here
        table.getTableHeader().setFont(headerFont);

        // Add the table to a scroll pane
        JScrollPane scrollPane = new JScrollPane(table);
    
        // Create a JPanel and add the JScrollPane to it
        JPanel panel = new JPanel(new BorderLayout());
        panel.add(scrollPane, BorderLayout.CENTER);
        panel.setBackground(new Color(194, 200, 128));
    
        // Add a border to the panel
        panel.setBorder(BorderFactory.createEmptyBorder(50, 100, 100, 100)); // Create an empty border with 10px padding on each side

        // Create a JLabel for the title "High Scores"
        JLabel titleLabel = new JLabel("High Scores", SwingConstants.CENTER); // Create the label with text centered
        titleLabel.setFont(new Font("Serif", Font.BOLD, 50)); // Optional: set the font of the title
        titleLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 70, 0)); // 20px padding at the top and bottom

        // Add the title label to the top of the panel
        panel.add(titleLabel, BorderLayout.NORTH);

       JButton demoButton = new JButton("MENU ");
        demoButton.setPreferredSize(new Dimension(125, 40)); // Set the preferred size (width, height)
        demoButton.setFont(new Font("Serif", Font.BOLD, 20));
       
        demoButton.addActionListener(e -> 
        {
        JFrame currentFrame = (JFrame) SwingUtilities.getWindowAncestor(demoButton);
            if (currentFrame != null) 
        {
             currentFrame.dispose();
        }

             SwingDemo swingDemo = new SwingDemo(); // Assuming SwingDemo extends JFrame
             swingDemo.setVisible(true);
        });

       
       JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.add(demoButton, BorderLayout.WEST);
        bottomPanel.setOpaque(false); // Make the bottom panel transparent

        bottomPanel.setBorder(BorderFactory.createEmptyBorder(100, 0, 0, 100)); // Top, Left, Bottom, Right padding

        //Add the bottom panel to the main panel at the SOUTH location
        panel.add(bottomPanel, BorderLayout.SOUTH);


        
        
        // Add the panel to the frame instead of directly adding the scrollPane
        frame.getContentPane().add(panel, BorderLayout.CENTER);
    
        // Display the frame
        frame.setVisible(true);
    }
    



    public static void main(String[] args) 
    {
        HighScores highScores = new HighScores(10); // new high scores table
        
        highScores.addScore("lewismcgrogan1", 100); 
        highScores.addScore("ethancampbell2",  150);
        highScores.addScore("caomiheduffy3",  120);
        highScores.addScore("shanemcalinden4",  130);
        highScores.addScore("conorbrown5",  150);
        highScores.addScore("michaeldonaghy6",  170);
        highScores.addScore("bartsimpson7",  190);
        highScores.addScore("billphill8",  100);
        highScores.addScore("darwinnunez9",  130);
        highScores.addScore("misterman10", 150);
        highScores.addScore("missuswoman11", 190); // adding players 
        
        highScores.printTopScores(); //display table
    }
}




/*   29/02:  I'd imagine how this portion of the game will work is that the class will call 
             usernames and highscores that we're storing in that file and then list them.
             So it'll look like this in steps 

             1) Game is finished, usernames and scores are stored into file
             2) File is then sorted based on score 
             3) When the user selects the "Highscores" button, the program calls to a class to list the top 10 scores with their usernames beside them 
*/

/*     1/03: Completed: 
        Initialising relavant variables.
        The creation of the high scores queue. 
        Adding a new high score and the removal of the lowest high score.
        A testing method.

        Just need to add method of displaying the high scores, neatly, as 
        well as finishing touches.
*/

/*   4/03:  Finished:
        Any errors fixed.
        Testing works perfectly.
        Found a way to present my high scores table.
 */
 
