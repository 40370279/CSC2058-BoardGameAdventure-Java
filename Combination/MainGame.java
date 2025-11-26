import java.awt.Image;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Random;
import java.util.Scanner;
import javax.swing.JOptionPane;
public class MainGame {
    private MyListener listener;
    private DiceActionBox diceBox;
    //stores: "the board", "farm Tier Values", "farm names"

    //functions: 
    //-returning number of tiles: getNumberOfTiles() returns int
    //-board generation: generateBoard()
    //-changing player's turn: nextTurn()
    //- display board (test function): displayBoard()
    //-wild card activation and tile purchasing: tileEventAction() **This is not finished**
    //-updating player position on board after dice roll: rollPlayer()
    //-rolls the dice: diceRoll()


    tileList theBoard; //board object
    static int pTurn; //variable to determine which players turn it its (1-4)
    private static Random random = new Random();  //for dice
    private gameTile tile;


    //creates player objects
    public Player player1 = new Player("p1");
    public Player player2 = new Player("p2");
    public Player player3 = new Player("p3");
    public Player player4 = new Player("p4");
    public TestView testPanel;
    int purchaseCount = 0;
    
    public MainGame(TestView testPanel) {
        this.testPanel = testPanel;
     if(testPanel==null){   
        System.out.println("PROBLEM");
    }
        this.theBoard = new tileList();

        generateBoard();
        pTurn =1; //sets player 1 to go 1st
    }

    public static int getNumberOfTiles() { // number of tiles
        return 24;
    }

    public void nextTurn(){
        if (purchaseCount == 21) {
           winGame(); 
        }

        if (player1.getMoney() == 0) {
            loseGame();
        } else if (player2.getMoney() == 0) {
            loseGame();
        } else if (player3.getMoney() == 0) {
            loseGame();
        } else if (player4.getMoney() == 0) {
            loseGame();
        }
        testPanel.PIT.updateMoney();
        if(pTurn==4){pTurn=1;} //loops players turn back to 1 after player 4 has gone
        else{
        pTurn++;} // sets next players turn
    }

    public static int getTurn(){ //getter
        return pTurn;
    }


    private void generateBoard() {
        // creates tile linked list
        int[] tierArray = {7,2,3,2,3,2,4,3,6,3,4,4,5,5,1,4,1,2,6,2,4,3,2,1};
        String[] nameArray = {"GO!", "Farm 1", "Farm 2", "Farm 3","Farm 4","Farm 5","Farm 6","Farm 7","Wild Card!","Farm 8","Farm 9","Farm 10","Farm 11","Farm 12","Farm 13","Farm 14","Farm 15","Farm 16","Wild Card!","Farm 17","Farm 18","Farm 19","Farm 20","Farm 21","Farm 22"};
    
        

        for (int id = 0; id < getNumberOfTiles(); id++) { // creates and adds getNumberOfTiles() tiles to list
            
            tile = new gameTile(id, tierArray[id], nameArray[id]); // creates new tile object with unique ID
            this.theBoard.add(tile); // tile added to linked list

        }
        System.out.println("final:" + this.theBoard.getLength()); // displays length for testing

    }

    public String displayBoard() { //this is for demonstrating the linked list functionality by outputting the board as text.
        String boardText = "";
        while (this.theBoard.getHeadNode().getID() != 0) // moves the head node(pointer) back to the first node
        {
            this.theBoard.moveHead();
        }
        for (int x = 0; x < getNumberOfTiles(); x++) { // displays each node id and if player 1 is in that tile

            if(this.theBoard.getHeadNode().getPlayer(1) ==true){boardText = boardText + "    (" +this.theBoard.getHeadNode().getTileName() + this.player1.getName() + ")";}
            if(this.theBoard.getHeadNode().getPlayer(2) ==true){boardText = boardText + "     (" +this.theBoard.getHeadNode().getTileName() + this.player2.getName() + ")" ;}
            if(this.theBoard.getHeadNode().getPlayer(3) ==true){boardText = boardText + "      (" +this.theBoard.getHeadNode().getTileName() + this.player3.getName() + ")";}
            if(this.theBoard.getHeadNode().getPlayer(4) ==true){boardText = boardText + "      (" +this.theBoard.getHeadNode().getTileName() + this.player4.getName() + ")";}

            // if (this.theBoard.getHeadNode().p1 == false && this.theBoard.getHeadNode().p2 == false && this.theBoard.getHeadNode().p3 == false && this.theBoard.getHeadNode().p4 == false) {
            //     boardText = boardText + "[" + this.theBoard.getHeadNode().tileID + "]";
            // } else {
            //     boardText = boardText + "[" + this.theBoard.getHeadNode().tileID + "," + ":3" + "]";
            // }

            this.theBoard.moveHead();
        }
        return boardText;
    }



    public String rollPlayer(int roll, int player) { // APPLIES OUTCOME OF DICE ROLL (RETURNS STRING FOR TESTING PURPOSES)
        //nextTurn();
        System.out.println(player +"roll: " + roll);


        while (this.theBoard.getHeadNode().getPlayer(player) != true) { //finds player and moves pointer to player's tile
                    this.theBoard.moveHead();
                }
                int previousPosition = this.theBoard.getHeadNode().getID(); //stores position 4 if go is passed
            
                this.theBoard.getHeadNode().updatePlayerTile(player, false);//updates players position
                this.theBoard.moveHead(roll); //dice is rolled and pointer is moved to that tile

                if(previousPosition> this.theBoard.getHeadNode().getID()){ //detects if GO! has been passed
                    System.out.println("GO HAS BEEN PASSED!!!!!");
                    generateMoneyOnPassingGoForAll(player);

                }
                this.theBoard.getHeadNode().updatePlayerTile(player, true); //players position is updated
                
            
            tileEventAction(this.theBoard.getHeadNode().getTier(), player, roll); // runs event (purchase/chance card) upon landing on a square

            return displayBoard();// displays text version of board (FOR TESTING)

    }


    public void tileEventAction(int tileTier, int player, int roll){
        int discount =0;
        
        switch(player){
            case 1:
            discount = player1.getDiscount();
            break;
            case 2:
            discount = player2.getDiscount();
            break;
            case 3:
            discount = player3.getDiscount();
            break;
            case 4:
            discount = player4.getDiscount();
            break;
            
        }

      
        diceBox = new DiceActionBox(null, "Rolling Dice", true, roll);
        diceBox.setVisible(true);


        if(tileTier<6 && this.theBoard.getHeadNode().getOwner()==0){//purchasble tile
                //purchase tile
                //set purchas button to be active
                int choice = JOptionPane.NO_OPTION;
                int cost = 0;

                if (pTurn == 1) {
                    if(tileTier == 1){
                        switch(discount){
                            case -1:
                            cost = -75;
                            break;
                            case 0:
                            cost = -50;
                            break;
                            case 1:
                            cost = -25;
                            break;
                        }
                    
                    

                        if (player1.getMoney() >= Math.abs(cost)) {
                            choice = JOptionPane.showConfirmDialog(null, "You have landed on " + this.theBoard.getHeadNode().getTileName() + " Do you want to purchase it for £"+cost+"?", "Confirmation", JOptionPane.YES_NO_OPTION);
                        } else {
                            JOptionPane.showMessageDialog(null, "You cannot afford this");
                        }


                    } else if (tileTier == 2){
                        switch(discount){
                            case -1:
                            cost = -125;
                            break;
                            case 0:
                            cost = -100;
                            break;
                            case 1:
                            cost = -75;
                            break;
                        }
                        if (player1.getMoney() >= Math.abs(cost)) {
                            choice = JOptionPane.showConfirmDialog(null, "You have landed on " + this.theBoard.getHeadNode().getTileName() + " Do you want to purchase it for £"+cost+"?", "Confirmation", JOptionPane.YES_NO_OPTION);
                        } else {
                            JOptionPane.showMessageDialog(null, "You cannot afford this");
                        }

                    } else if (tileTier == 3){
                        switch(discount){
                            case -1:
                            cost = -175;
                            break;
                            case 0:
                            cost = -150;
                            break;
                            case 1:
                            cost = -125;
                            break;
                        }
                        if (player1.getMoney() >= Math.abs(cost)) {
                            choice = JOptionPane.showConfirmDialog(null, "You have landed on " + this.theBoard.getHeadNode().getTileName() + " Do you want to purchase it for £"+cost+"?", "Confirmation", JOptionPane.YES_NO_OPTION);
                        } else {
                            JOptionPane.showMessageDialog(null, "You cannot afford this");
                        }

                    } else if (tileTier == 4){
                        switch(discount){
                            case -1:
                            cost = -225;
                            break;
                            case 0:
                            cost = -200;
                            break;
                            case 1:
                            cost = -175;
                            break;
                        }
                        if (player1.getMoney() >= Math.abs(cost)) {
                            choice = JOptionPane.showConfirmDialog(null, "You have landed on " + this.theBoard.getHeadNode().getTileName() + " Do you want to purchase it for £"+cost+"?", "Confirmation", JOptionPane.YES_NO_OPTION);
                        } else {
                            JOptionPane.showMessageDialog(null, "You cannot afford this");
                        }
                    
                    } else if (tileTier == 5){
                        switch(discount){
                            case -1:
                            cost = -275;
                            break;
                            case 0:
                            cost = -250;
                            break;
                            case 1:
                            cost = -225;
                            break;
                        }
                        if (player1.getMoney() >= Math.abs(cost)) {
                            choice = JOptionPane.showConfirmDialog(null, "You have landed on " + this.theBoard.getHeadNode().getTileName() + " Do you want to purchase it for £"+cost+"?", "Confirmation", JOptionPane.YES_NO_OPTION);
                        } else {
                            JOptionPane.showMessageDialog(null, "You cannot afford this");
                        }

                    } 
                }

                if (pTurn == 2) {
                    if(tileTier == 1){
                        switch(discount){
                            case -1:
                            cost = -75;
                            break;
                            case 0:
                            cost = -50;
                            break;
                            case 1:
                            cost = -25;
                            break;
                        }
                    
                    

                        if (player2.getMoney() >= Math.abs(cost)) {
                            choice = JOptionPane.showConfirmDialog(null, "You have landed on " + this.theBoard.getHeadNode().getTileName() + " Do you want to purchase it for £"+cost+"?", "Confirmation", JOptionPane.YES_NO_OPTION);
                        } else {
                            JOptionPane.showMessageDialog(null, "You cannot afford this");
                        }


                    } else if (tileTier == 2){
                        switch(discount){
                            case -1:
                            cost = -125;
                            break;
                            case 0:
                            cost = -100;
                            break;
                            case 1:
                            cost = -75;
                            break;
                        }
                        if (player2.getMoney() >= Math.abs(cost)) {
                            choice = JOptionPane.showConfirmDialog(null, "You have landed on " + this.theBoard.getHeadNode().getTileName() + " Do you want to purchase it for £"+cost+"?", "Confirmation", JOptionPane.YES_NO_OPTION);
                        } else {
                            JOptionPane.showMessageDialog(null, "You cannot afford this");
                        }

                    } else if (tileTier == 3){
                        switch(discount){
                            case -1:
                            cost = -175;
                            break;
                            case 0:
                            cost = -150;
                            break;
                            case 1:
                            cost = -125;
                            break;
                        }
                        if (player2.getMoney() >= Math.abs(cost)) {
                            choice = JOptionPane.showConfirmDialog(null, "You have landed on " + this.theBoard.getHeadNode().getTileName() + " Do you want to purchase it for £"+cost+"?", "Confirmation", JOptionPane.YES_NO_OPTION);
                        } else {
                            JOptionPane.showMessageDialog(null, "You cannot afford this");
                        }

                    } else if (tileTier == 4){
                        switch(discount){
                            case -1:
                            cost = -225;
                            break;
                            case 0:
                            cost = -200;
                            break;
                            case 1:
                            cost = -175;
                            break;
                        }
                        if (player2.getMoney() >= Math.abs(cost)) {
                            choice = JOptionPane.showConfirmDialog(null, "You have landed on " + this.theBoard.getHeadNode().getTileName() + " Do you want to purchase it for £"+cost+"?", "Confirmation", JOptionPane.YES_NO_OPTION);
                        } else {
                            JOptionPane.showMessageDialog(null, "You cannot afford this");
                        }
                    
                    } else if (tileTier == 5){
                        switch(discount){
                            case -1:
                            cost = -275;
                            break;
                            case 0:
                            cost = -250;
                            break;
                            case 1:
                            cost = -225;
                            break;
                        }
                        if (player2.getMoney() >= Math.abs(cost)) {
                            choice = JOptionPane.showConfirmDialog(null, "You have landed on " + this.theBoard.getHeadNode().getTileName() + " Do you want to purchase it for £"+cost+"?", "Confirmation", JOptionPane.YES_NO_OPTION);
                        } else {
                            JOptionPane.showMessageDialog(null, "You cannot afford this");
                        }

                    } 
                }

                if (pTurn == 3) {
                    if(tileTier == 1){
                        switch(discount){
                            case -1:
                            cost = -75;
                            break;
                            case 0:
                            cost = -50;
                            break;
                            case 1:
                            cost = -25;
                            break;
                        }
                    
                    

                        if (player3.getMoney() >= Math.abs(cost)) {
                            choice = JOptionPane.showConfirmDialog(null, "You have landed on " + this.theBoard.getHeadNode().getTileName() + " Do you want to purchase it for £"+cost+"?", "Confirmation", JOptionPane.YES_NO_OPTION);
                        } else {
                            JOptionPane.showMessageDialog(null, "You cannot afford this");
                        }


                    } else if (tileTier == 2){
                        switch(discount){
                            case -1:
                            cost = -125;
                            break;
                            case 0:
                            cost = -100;
                            break;
                            case 1:
                            cost = -75;
                            break;
                        }
                        if (player3.getMoney() >= Math.abs(cost)) {
                            choice = JOptionPane.showConfirmDialog(null, "You have landed on " + this.theBoard.getHeadNode().getTileName() + " Do you want to purchase it for £"+cost+"?", "Confirmation", JOptionPane.YES_NO_OPTION);
                        } else {
                            JOptionPane.showMessageDialog(null, "You cannot afford this");
                        }

                    } else if (tileTier == 3){
                        switch(discount){
                            case -1:
                            cost = -175;
                            break;
                            case 0:
                            cost = -150;
                            break;
                            case 1:
                            cost = -125;
                            break;
                        }
                        if (player3.getMoney() >= Math.abs(cost)) {
                            choice = JOptionPane.showConfirmDialog(null, "You have landed on " + this.theBoard.getHeadNode().getTileName() + " Do you want to purchase it for £"+cost+"?", "Confirmation", JOptionPane.YES_NO_OPTION);
                        } else {
                            JOptionPane.showMessageDialog(null, "You cannot afford this");
                        }

                    } else if (tileTier == 4){
                        switch(discount){
                            case -1:
                            cost = -225;
                            break;
                            case 0:
                            cost = -200;
                            break;
                            case 1:
                            cost = -175;
                            break;
                        }
                        if (player3.getMoney() >= Math.abs(cost)) {
                            choice = JOptionPane.showConfirmDialog(null, "You have landed on " + this.theBoard.getHeadNode().getTileName() + " Do you want to purchase it for £"+cost+"?", "Confirmation", JOptionPane.YES_NO_OPTION);
                        } else {
                            JOptionPane.showMessageDialog(null, "You cannot afford this");
                        }
                    
                    } else if (tileTier == 5){
                        switch(discount){
                            case -1:
                            cost = -275;
                            break;
                            case 0:
                            cost = -250;
                            break;
                            case 1:
                            cost = -225;
                            break;
                        }
                        if (player3.getMoney() >= Math.abs(cost)) {
                            choice = JOptionPane.showConfirmDialog(null, "You have landed on " + this.theBoard.getHeadNode().getTileName() + " Do you want to purchase it for £"+cost+"?", "Confirmation", JOptionPane.YES_NO_OPTION);
                        } else {
                            JOptionPane.showMessageDialog(null, "You cannot afford this");
                        }

                    } 
                }

                if (pTurn == 4) {
                    if(tileTier == 1){
                        switch(discount){
                            case -1:
                            cost = -75;
                            break;
                            case 0:
                            cost = -50;
                            break;
                            case 1:
                            cost = -25;
                            break;
                        }
                    
                    

                        if (player4.getMoney() >= Math.abs(cost)) {
                            choice = JOptionPane.showConfirmDialog(null, "You have landed on " + this.theBoard.getHeadNode().getTileName() + " Do you want to purchase it for £"+cost+"?", "Confirmation", JOptionPane.YES_NO_OPTION);
                        } else {
                            JOptionPane.showMessageDialog(null, "You cannot afford this");
                        }


                    } else if (tileTier == 2){
                        switch(discount){
                            case -1:
                            cost = -125;
                            break;
                            case 0:
                            cost = -100;
                            break;
                            case 1:
                            cost = -75;
                            break;
                        }
                        if (player4.getMoney() >= Math.abs(cost)) {
                            choice = JOptionPane.showConfirmDialog(null, "You have landed on " + this.theBoard.getHeadNode().getTileName() + " Do you want to purchase it for £"+cost+"?", "Confirmation", JOptionPane.YES_NO_OPTION);
                        } else {
                            JOptionPane.showMessageDialog(null, "You cannot afford this");
                        }

                    } else if (tileTier == 3){
                        switch(discount){
                            case -1:
                            cost = -175;
                            break;
                            case 0:
                            cost = -150;
                            break;
                            case 1:
                            cost = -125;
                            break;
                        }
                        if (player4.getMoney() >= Math.abs(cost)) {
                            choice = JOptionPane.showConfirmDialog(null, "You have landed on " + this.theBoard.getHeadNode().getTileName() + " Do you want to purchase it for £"+cost+"?", "Confirmation", JOptionPane.YES_NO_OPTION);
                        } else {
                            JOptionPane.showMessageDialog(null, "You cannot afford this");
                        }

                    } else if (tileTier == 4){
                        switch(discount){
                            case -1:
                            cost = -225;
                            break;
                            case 0:
                            cost = -200;
                            break;
                            case 1:
                            cost = -175;
                            break;
                        }
                        if (player4.getMoney() >= Math.abs(cost)) {
                            choice = JOptionPane.showConfirmDialog(null, "You have landed on " + this.theBoard.getHeadNode().getTileName() + " Do you want to purchase it for £"+cost+"?", "Confirmation", JOptionPane.YES_NO_OPTION);
                        } else {
                            JOptionPane.showMessageDialog(null, "You cannot afford this");
                        }
                    
                    } else if (tileTier == 5){
                        switch(discount){
                            case -1:
                            cost = -275;
                            break;
                            case 0:
                            cost = -250;
                            break;
                            case 1:
                            cost = -225;
                            break;
                        }
                        if (player4.getMoney() >= Math.abs(cost)) {
                            choice = JOptionPane.showConfirmDialog(null, "You have landed on " + this.theBoard.getHeadNode().getTileName() + " Do you want to purchase it for £"+cost+"?", "Confirmation", JOptionPane.YES_NO_OPTION);
                        } else {
                            JOptionPane.showMessageDialog(null, "You cannot afford this");
                        }

                    } 
                }

    	        if (choice == JOptionPane.YES_OPTION) {
                    System.out.println("Purchased");
                    purchaseCount++;
                    this.theBoard.getHeadNode().setOwner(player);


                            testPanel.updateColor(player, this.theBoard.getHeadNode().getID());
                      



                    System.out.println(this.theBoard.getHeadNode().getOwner());
                    if (pTurn == 1) {
                        player1.modifyMoney(cost);
                        if(player1.getDiscount()==1||player1.getDiscount()==-1){player1.setDiscountStatus(0);}
                        System.out.println("Player 1 money: " + player1.getMoney());
                    }
                    if (pTurn == 2) {
                        player2.modifyMoney(cost);
                        if(player2.getDiscount()==1||player2.getDiscount()==-1){player2.setDiscountStatus(0);}
                        System.out.println("Player 2 money: " + player2.getMoney());
                    }
                    if (pTurn == 3) {
                        player3.modifyMoney(cost);
                        if(player3.getDiscount()==1||player3.getDiscount()==-1){player3.setDiscountStatus(0);}
                        System.out.println("Player 3 money: " + player3.getMoney());
                    }
                    if (pTurn == 4) {
                        player4.modifyMoney(cost);
                        if(player4.getDiscount()==1||player4.getDiscount()==-1){player4.setDiscountStatus(0);}
                        System.out.println("Player 4 money: " + player4.getMoney());
                    }
                }   else if (choice == JOptionPane.NO_OPTION) {
                    System.out.println("Not Purchased");
                } 

                if(this.theBoard.getHeadNode().getOwner()==0){
                    //make button available
                }
        } else if (tileTier<6 && this.theBoard.getHeadNode().getOwner()!=0){
            int currentTileOwner = this.theBoard.getHeadNode().getOwner();
            if (currentTileOwner == 1) {
                int donateChoice = JOptionPane.showConfirmDialog(null, player1.getName() + " already owns this tile. Do you want to donate £20?", "Confirmation", JOptionPane.YES_NO_OPTION);
                if (donateChoice == JOptionPane.YES_OPTION) {
                    player1.modifyMoney(20);
                    if (pTurn == 2) {
                        player2.modifyMoney(-20);
                    } else if (pTurn == 3) {
                        player3.modifyMoney(-20);
                    } else if (pTurn == 4) {
                        player4.modifyMoney(-20);
                    }
                }
            } else if (currentTileOwner == 2) {
                int donateChoice = JOptionPane.showConfirmDialog(null, player2.getName() + " already owns this tile. Do you want to donate £20?", "Confirmation", JOptionPane.YES_NO_OPTION);
                if (donateChoice == JOptionPane.YES_OPTION) {
                    player2.modifyMoney(20);
                    if (pTurn == 1) {
                        player1.modifyMoney(-20);
                    } else if (pTurn == 3) {
                        player3.modifyMoney(-20);
                    } else if (pTurn == 4) {
                        player4.modifyMoney(-20);
                    }
                }
            } else if (currentTileOwner == 3) {
                int donateChoice = JOptionPane.showConfirmDialog(null, player3.getName() + " already owns this tile. Do you want to donate £20?", "Confirmation", JOptionPane.YES_NO_OPTION);
                if (donateChoice == JOptionPane.YES_OPTION) {
                    player3.modifyMoney(20);
                    if (pTurn == 1) {
                        player1.modifyMoney(-20);
                    } else if (pTurn == 2) {
                        player2.modifyMoney(-20);
                    } else if (pTurn == 4) {
                        player4.modifyMoney(-20);
                    }
                }
            } else if (currentTileOwner == 4) {
                int donateChoice = JOptionPane.showConfirmDialog(null, player4.getName() + " already owns this tile. Do you want to donate £20?", "Confirmation", JOptionPane.YES_NO_OPTION);
                if (donateChoice == JOptionPane.YES_OPTION) {
                    player4.modifyMoney(20);
                    if (pTurn == 1) {
                        player1.modifyMoney(-20);
                    } else if (pTurn == 2) {
                        player2.modifyMoney(-20);
                    } else if (pTurn == 3) {
                        player3.modifyMoney(-20);
                    }
                }
            }

        
        }
    
    int tileChance =  0;
        if (tileTier==6){ //chance card
            System.out.println("Player: "+player +"activated a WILD CARD!");
    
            tileChance = rand();
        if (tileChance == 1){
            System.out.println("You have rolled chance card EVICTION!");
            removePlayerOwnership(player);

            } else if (tileChance == 2){
                System.out.println("You have rolled chance card Splendor Wealth!");
                JOptionPane.showMessageDialog(null, "You have rolled chance card Splendor Wealth! \n You have recieved £100!");
                SplendorWealth(player);
            } else if (tileChance == 3){
                System.out.println("You have rolled chance card Cheap Takings!");
                JOptionPane.showMessageDialog(null, "You have rolled chance card Cheap Takings! \n The next property you buy will be at a discount!");
                applyDiscount(player);
            } else if (tileChance == 4){
                System.out.println("You have rolled chance card Costly Collection!");
                JOptionPane.showMessageDialog(null, "You have rolled chance card Costly Collection! \n The next property you buy will be more expensive!");
                applyTax(player);
            } else if (tileChance == 5){
                System.out.println("You have rolled chance card Sharing the Wealth");
                JOptionPane.showMessageDialog(null, "You have rolled chance card Splendor Wealth! \n Everyone recieved £500!");
                everyoneGetsMoney();
            } else if (tileChance == 6){
                System.out.println("You have rolled chance card Relocation");
                JOptionPane.showMessageDialog(null, "You have rolled chance card Relocation! \n You have been moved forward!");
                ChanceAdvance(player);
            } else if (tileChance == 7){
                System.out.println("You have rolled chance card Backing it up!");
                JOptionPane.showMessageDialog(null, "You have rolled chance card Backing it up! \n You have been moved back!");
                BackingUp(player);
            } else if (tileChance == 8){
                System.out.println("You have rolled chance card Early Harvest");
                JOptionPane.showMessageDialog(null, "You have rolled chance card Early Harvest! \n You have recieved all resources recieved by passing go!");
                generateMoneyOnPassingGoForAll(player);

            }   
        }  
        
        
    }

    private void ChanceAdvance(int player) {
       rollPlayer(7, player);
    }

    private void BackingUp(int player) {
        rollPlayer(-4, player);
     }

    private void everyoneGetsMoney() {
        this.player1.modifyMoney(500);
        this.player2.modifyMoney(500);
        this.player3.modifyMoney(500);
        this.player4.modifyMoney(500);
    }

    private void applyDiscount(int player) {
        switch(player){
            case 1:
                this.player1.setDiscountStatus(1);
            break;
            case 2:
            this.player2.setDiscountStatus(1);
        break;
        case 3:
        this.player3.setDiscountStatus(1);
    break;
    case 4:
    this.player4.setDiscountStatus(1);
break;
        }
    }

    private void applyTax(int player) {
        switch(player){
            case 1:
                this.player1.setDiscountStatus(-1);
            break;
            case 2:
            this.player2.setDiscountStatus(-1);
        break;
        case 3:
        this.player3.setDiscountStatus(-1);
    break;
    case 4:
    this.player4.setDiscountStatus(-1);
break;
        }
    }

    private void removePlayerOwnership(int player) {
        while(this.theBoard.getHeadNode().getID()!=1){this.theBoard.moveHead();}
        while(this.theBoard.getHeadNode().getOwner()==player || this.theBoard.getHeadNode().getID()==0){this.theBoard.moveHead();}
        if(this.theBoard.getHeadNode().getID()!=0){
            this.theBoard.getHeadNode().setOwner(0);
            testPanel.updateColor(this.theBoard.getHeadNode().getID());
        }
    }

    public void SplendorWealth(int player){
        switch(player){
            case 1:
                this.player1.modifyMoney(100);
            break;
            case 2:
            this.player2.modifyMoney(100);
        break;
        case 3:
        this.player3.modifyMoney(100);
    break;
    case 4:
    this.player4.modifyMoney(100);
break;
        }
    }

    public static int rand() {
        Random rand = new Random();
        return rand.nextInt(8) + 1; // Generates a random number between 0 and 8, so we add 1 to get numbers between 1 and 9
        }

public String diceRoll(){ //this rolls the dice. returns string for testing
    int roll = random.nextInt(6) + 1;

String i =rollPlayer(roll, getTurn());


nextTurn();
return i;
}

public void generateMoneyOnPassingGoForAll(int player) {
     int tally=0;
     //move pointer to "Go!" the search through and tally funds for a player

    while(this.theBoard.getHeadNode().getID()!=0){this.theBoard.moveHead();}

    do{
        this.theBoard.moveHead();
        if(this.theBoard.getHeadNode().getOwner()==player){
            tally = tally + this.theBoard.getHeadNode().generateMoneyOnPassingGo();
        }


    }while(this.theBoard.getHeadNode().getID()!=0);

    switch(player){
        case 1: player1.modifyMoney(tally); break;
        case 2: player2.modifyMoney(tally); break;
        case 3: player3.modifyMoney(tally); break;
        case 4: player4.modifyMoney(tally); break;
    }
    

    }

public void setTestPanel(TestView testPanel2) {
   this.testPanel= testPanel2;
}

public void winGame() {
    System.out.println("game won");
    int finalPlayer1Money = player1.getMoney();
    int finalPlayer2Money = player2.getMoney();
    int finalPlayer3Money = player3.getMoney();
    int finalPlayer4Money = player4.getMoney();
  


try {
     
      BufferedWriter writer = new BufferedWriter(new FileWriter("src//scores.txt", true));

            
            writer.newLine();
            writer.write("["+player1.getName()+"]    {"+player1.getMoney()+"}");
            writer.newLine();
            writer.write("["+player2.getName()+"]    {"+player2.getMoney()+"}");
            writer.newLine();
            writer.write("["+player3.getName()+"]    {"+player3.getMoney()+"}");
            writer.newLine();
            writer.write("["+player4.getName()+"]    {"+player4.getMoney()+"}");
            

            writer.close();
    } catch (IOException e) {
      System.out.println("An error occurred");
      e.printStackTrace();
    }
    
    JOptionPane.showMessageDialog(null, "Congratulations, you win! \n" + player1.getName() + ": finished with £" + finalPlayer1Money +  "\n" + player2.getName() + ": finished with £" + finalPlayer2Money + "\n" + player3.getName() + ": finished with £" + finalPlayer3Money + "\n" + player4.getName() + ": finished with £" + finalPlayer4Money);
    System.exit(0);
}

public void loseGame() {
    JOptionPane.showMessageDialog(null, "You lost. One of the players money dropped to 0");
    System.exit(0);
}


}
