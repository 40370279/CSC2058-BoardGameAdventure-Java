import javax.swing.*;

import javax.swing.table.DefaultTableModel;
import java.io.File;  // Import the File class
import java.io.FileNotFoundException;  // Import this class to handle errors
import java.util.Scanner; // Import the Scanner class to read text files


//import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.PriorityQueue;


import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;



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




public class Highscores extends JPanel //multiple high scores
{

    private MyListener listener;
    private DefaultTableModel model;
    PriorityQueue<HighScore> scores; //initialising scores priority queue 
    int maxSize; //initialising variable to store the max number of high scores

    
    
    public Highscores(int maxSize, MyListener listener){
        this.listener = listener;
        this.scores = new PriorityQueue<>((a, b) -> a.score - b.score); //new instance of scores (priority queue) - to be sorted in descending order
        this.maxSize = maxSize; //new instance of max size


        simulateScore();
        printHighScores();

    
    }

    public void printHighScores()
    {
        // Create a table model
        model = new DefaultTableModel();
        model.addColumn("Username");
        model.addColumn("Score");
    
        // Fill the table model with top scores
        PriorityQueue<HighScore> sortedScores = new PriorityQueue<>(scores);
        HighScore[] tempray = new HighScore[maxSize];
        int i=0;
        while (!sortedScores.isEmpty() && i!=(maxSize-1)) {

            tempray[i]= sortedScores.poll();
            System.out.println(i);
            // HighScore score = sortedScores.poll();
            i++;
           
        }
        for( i=i-1;i>0;i--){
            System.out.print(i);
        model.addRow(new Object[]{tempray[i].username, tempray[i].score});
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
        panel.setBackground(Color.BLUE);
    
        // Add a border to the panel
        panel.setBorder(BorderFactory.createEmptyBorder(50, 0, 100, 100)); // Create an empty border with 10px padding on each side

        // Create a JLabel for the title "High Scores"
        JLabel titleLabel = new JLabel("High Scores", SwingConstants.CENTER); // Create the label with text centered
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setFont(new Font("Serif", Font.BOLD, 50)); // Optional: set the font of the title
        titleLabel.setBorder(BorderFactory.createEmptyBorder(0, 50, 70, 0)); // 20px padding at the top and bottom

        // Add the title label to the top of the panel
        panel.add(titleLabel, BorderLayout.NORTH);
        
        JButton exitButton = new JButton("Menu");
        exitButton.setPreferredSize(new Dimension(125, 40)); // Set the preferred size (width, height)
        exitButton.setFont(new Font("Serif", Font.BOLD, 20));
        panel.add(exitButton);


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


        panel.setPreferredSize(new java.awt.Dimension(400, 600));

        table.setPreferredSize(new java.awt.Dimension(300, 200));

        javax.swing.GroupLayout tableLayout = new javax.swing.GroupLayout(table);
        table.setLayout(tableLayout);
        tableLayout.setHorizontalGroup(
            tableLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 30, Short.MAX_VALUE)
        );
        tableLayout.setVerticalGroup(
            tableLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 200, Short.MAX_VALUE)
        );

       

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(panel);
        panel.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(exitButton)
                .addGap(13, 13, 13))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(24, 24, 24)
                        .addComponent(table, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(35, 35, 35)
                        .addComponent(titleLabel)))
                .addContainerGap(26, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(titleLabel)
                .addGap(44, 44, 44)
                .addComponent(table, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(44, 44, 44)
                .addComponent(exitButton)
                .addContainerGap(67, Short.MAX_VALUE))
        );

        
        panel.setBackground(new Color(72, 125, 80));

     add(panel);
        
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

    

    



    public void simulateScore() {
    
        //Highscores highScores = new Highscores(10); // new high scores table
        System.out.println("grabbing scores");
        
        
            try {
              File myObj = new File("src//scores.txt");
              Scanner myReader = new Scanner(myObj);
              while (myReader.hasNextLine()) {
                String fileScore = myReader.nextLine();

                int startIndex = fileScore.indexOf('[');
                int endIndex = fileScore.indexOf(']');


                int startScore = fileScore.indexOf('{');
                int endScore = fileScore.indexOf('}');

                String name = fileScore.substring(startIndex + 1, endIndex);
                int score = Integer.parseInt( fileScore.substring(startScore + 1, endScore));



        addScore(name, score); 

              }
              myReader.close();
            } catch (FileNotFoundException e) {
              System.out.println("An error occurred.");
              e.printStackTrace();
            }
          
        // addScore("lewismcgrogan2", 102); 
        // addScore("ethancampbell2",  150);
        // addScore("caomiheduffy3",  120);
        // addScore("shanemcalinden4",  130);
        // addScore("conorbrown5",  150);
        // addScore("michaeldonaghy6",  170);
        // addScore("bartsimpson7",  190);
        // addScore("billphill8",  100);
        // addScore("darwinnunez9",  130);
        // addScore("misterman10", 150);
        // addScore("missuswoman11", 190); // adding players 

        // addScore("darwinnunez9",  130);
        // addScore("darwinnunez9",  130);
        // addScore("darwinnunez9",  130);
        // addScore("darwinnunez9",  130);
        // addScore("darwinnunez9",  130);
        // addScore("89darwinnunez9",  190);
        // addScore("darwinnunez9",  130);
        // addScore("darwinnunez9",  130);
        // addScore("9darwinnunez9",  190);
        // addScore("darwinnunez9",  130);
        // addScore("darwinnunez9",  130);
        System.out.println("grabbed scores");
        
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
