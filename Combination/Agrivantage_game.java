
import java.awt.Color;

import javax.swing.*;



import java.awt.*;


public class Agrivantage_game extends JFrame implements MyListener, TileBackground {
   
    
    private  rulesView rulesPanel;

    private Highscores scorePanel;
    
    private mainMenuView mainMenuPanel;
    private PremiseView premisePanel;
    private nameView namePanel;
    private CustomTabbedPane tabbedPane;
    private MainGame MIB;
    private MainGame MIB_display;
    private TestView testPanel;

    public Agrivantage_game() {
    
        
        MIB =new MainGame(testPanel);
        
        // Set JFram properties
        setTitle("Video Game Main Menu");
        setSize(750, 750);

           
           tabbedPane = new CustomTabbedPane();
          
        
          
            //create panels
            scorePanel = new Highscores(10, this);
            mainMenuPanel = new mainMenuView(this);
            rulesPanel = new rulesView(this);
            premisePanel = new PremiseView(this);
            namePanel = new nameView(this);
            testPanel = new TestView(MIB, this);
       
            MIB.setTestPanel(testPanel);
            
           mainMenuPanel.setBackground(new Color(147, 177, 151)); tabbedPane.addTab("1", mainMenuPanel);    //mainMenuPanel.setVisible(true);
           scorePanel.setBackground(new Color(147, 177, 151));  tabbedPane.addTab("2",scorePanel); //scorePanel.setVisible(false);
           rulesPanel.setBackground(new Color(147, 177, 151));  tabbedPane.addTab("3",rulesPanel);
           premisePanel.setBackground(new Color(147, 177, 151));  tabbedPane.addTab("4",premisePanel);
           namePanel.setBackground(new Color(147, 177, 151));  tabbedPane.addTab("5",namePanel);
           testPanel.setBackground(new Color(147, 177, 151));  tabbedPane.addTab("6",testPanel);
 
        
       //tabbed pane formatting and setting menu to be viewable upon start
        tabbedPane.setSelectedIndex(0);
        tabbedPane.setTabPlacement(JTabbedPane.TOP);
           
        getContentPane().add(tabbedPane, BorderLayout.CENTER);
            System.out.println("run success");



       
    }



    // Implement the method from MyListener interface to update information
    @Override
    public void updateInformation(String information) {
        switch(information){
            case "scoreBoard":
        setTitle("Video Game HighScores");
        tabbedPane.setSelectedIndex(1);       
        System.out.println("highscore success");
        break;

        case "Menu":
        setTitle("Video Game Main Menu");
        tabbedPane.setSelectedIndex(0);       
        System.out.println("Menu success");
        break;

        case "Rules":
        setTitle("Video Game Rules");
        tabbedPane.setSelectedIndex(2);       
        System.out.println("Rules success");
        break;

        case "Premise":
        setTitle("Video Game Premise");
        tabbedPane.setSelectedIndex(3);       
        System.out.println("Premise success");
        break;

        case "Exit":
        //close game
        dispose();
        break;


        case "nameMaker":
        setTitle("Video Game Name Selection");
        tabbedPane.setSelectedIndex(4);       
        System.out.println("NAme success");
        break;


        default:
        setTitle("Video Game Main Menu");
        tabbedPane.setSelectedIndex(0);       
        System.out.println("ERROR OCCURRED!");
        break;
    }
    }

    @Override
    public void updateInformation(String information, String[] name) {

        for(int j=0; j<4;j++){
            System.out.println(name[j]);
        }
        System.out.println("test");
        MIB.player1.setName(information);
        MIB.player1.setName(name[0]);
        MIB.player2.setName(name[1]);
        MIB.player3.setName(name[2]);
        MIB.player4.setName(name[3]);
        //MIB = new MainGame(i);
       
        setTitle("AgriVantage");
        tabbedPane.setSelectedIndex(5);       
        System.out.println("Board success");
        testPanel.PIT.nameReload();
        


    }

  




    public static void main(String[] args) {
        
        Agrivantage_game projectWindowJFrame = new Agrivantage_game();
        projectWindowJFrame.setVisible(true);
    
    
    }
    public void updateColor(int i, int id){
        System.out.println("wrong thing");
    }




}
class CustomTabbedPane extends JTabbedPane {
    @Override
    protected void paintComponent(Graphics g) {
        // Do not paint the tab bar
    }
}
