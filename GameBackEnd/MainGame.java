import java.util.Random;

public class MainGame {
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

    //private PlayerNameMaker m = new PlayerNameMaker();
    //creates player objects
    Player player1 = new Player("p1");
    Player player2 = new Player("p2");
    Player player3 = new Player("p3");
    Player player4 = new Player("p4");

    
    public MainGame() {
        this.theBoard = new tileList();
        
        /*PlayerNameMaker m = new PlayerNameMaker();
        player1.setName(m.playName1);*/
        /*Scanner p1n = new Scanner(System.in);
        System.out.println("Enter p1 name");
        String p1Name = p1n.nextLine();
        player1.setName(p1Name);
        //p1n.close();

        Scanner p2n = new Scanner(System.in);
        System.out.println("Enter p2 name");
        String p2Name = p2n.nextLine();
        player2.setName(p2Name);
        //p2n.close();

        Scanner p3n = new Scanner(System.in);
        System.out.println("Enter p3 name");
        String p3Name = p3n.nextLine();
        player3.setName(p3Name);
        //p3n.close();

        Scanner p4n = new Scanner(System.in);
        System.out.println("Enter p4 name");
        String p4Name = p4n.nextLine();
        player4.setName(p4Name);
        //p4n.close();*/
        
        
        generateBoard();
        pTurn =1; //sets player 1 to go 1st
        
    }

    public static int getNumberOfTiles() { // number of tiles
        return 24;
    }

    public void nextTurn(){
        if(pTurn==4){pTurn=1;} //loops players turn back to 1 after player 4 has gone
        else{
        pTurn++;} // sets next players turn
    }

    public static int getTurn(){ //getter
        return pTurn;
    }


    private void generateBoard() {
        // creates tile linked list
        int[] tierArray = {7,22,3,2,3,2,4,3,6,3,4,4,5,5,1,4,1,6,1,2,4,3,2,1};
        String[] nameArray = {"GO!", "Sothy's Farm", "BoTree Farm", "Wild Card!","FarmLink","Pailin Farm","Flying Dog Farm","Sihanoukville Cove","Organikh project","SvayChek Farm","Kampot Grove","Pursat Farm","Champei Farm","Kirisu Farm","Mekong Farm","Tonle Farms","Angkor Orchards","Wild Card!","Siem Reap Haven","Highland Farm","Phnom's fields","Banteay Greenery","Kampong fields","Takeo Gardens","Battambang Farm"};
    
        

        for (int id = 0; id < getNumberOfTiles(); id++) { // creates and adds getNumberOfTiles() tiles to list
            
            gameTile tile = new gameTile(id, tierArray[id], nameArray[id]); // creates new tile object with unique ID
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

            if(this.theBoard.getHeadNode().getPlayer(1) ==true){boardText = boardText + "    (" +this.theBoard.getHeadNode().getTileName() + this.player1.getName() + ")" ;}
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
                
            
            tileEventAction(this.theBoard.getHeadNode().getTier(), player); // runs event (purchase/chance card) upon landing on a square
            //System.out.println(player1.getName());
            return displayBoard();// displays text version of board (FOR TESTING)

    }


    public void tileEventAction(int tileTier, int player){
        if(tileTier<6 && this.theBoard.getHeadNode().getOwner()==0){//purchasble tile
                //purchase tile
                //set purchas button to be active

                if(this.theBoard.getHeadNode().getOwner()==0){
                    //make button available
                }
        }


        if(tileTier==6){ //chance card
            System.out.println("Player: "+player +"activated a WILD CARD!");
        }


        
    }


    public String diceRoll(){ //this rolls the dice. returns string for testing
        int roll = random.nextInt(6) + 1;

        String i =rollPlayer(roll, getTurn());

        if(roll==6){ //if a 6 is rolled the player gets to go again
            System.out.println("Player: " + getTurn() + " gets to go again!");
            diceRoll();
        }
        else{nextTurn();}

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

}
