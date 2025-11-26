
public class runGame{ //runs game

public static void main(String[] args){

MainGame MIB = new MainGame(); //creates game object. This generates the board and sets players to first tile

MIB.displayBoard();

//MIB.rollPlayer(6);


}}

    
// tileList theBoard = generateBoard();
//  System.out.println(theBoard.getLength());

// System.out.println("test1: "+theBoard.getHeadNode().getID());



// System.out.println("test2: "+theBoard.useHeadNode().getNextNode().getNodeData().tileID);

// System.out.println("test3: "+theBoard.getHeadNode().getID());
// theBoard.moveHead(6);
// System.out.println("test4: " + theBoard.getHeadNode().getID());

// theBoard=displayBoard(theBoard); //start position
// System.out.println("");
// theBoard=rollPlayer(theBoard, 6);
// System.out.println("");
// theBoard=rollPlayer(theBoard, 3);
// System.out.println("");
// theBoard=rollPlayer(theBoard, 1);

//}


// public static tileList generateBoard(){
//     //creates tile linked list
//     tileList theBoard= new tileList(); //create list object
   

//     for(int id=0;id<numberOfTiles ;id++){ //creates and adds numberOfTiles tiles to list

//         gameTile tile = new gameTile(id); //creates new tile object with unique ID
//         theBoard.add(tile); //tile added to linked list
      
//     }
//     System.out.println("final:"+theBoard.getLength()); //displays length for testing
//     return theBoard; //returns board to main for further testing
// }



// public static tileList displayBoard(tileList board){
//     while(board.getHeadNode().getID()!=0) // moves the head node(pointer) back to the first node
//     {
//         board.moveHead();
//     }
//     for(int x=0; x<numberOfTiles;x++){ //displays each node id and if player 1 is in that tile
//         if(board.getHeadNode().p1==false){System.out.print("["+board.getHeadNode().tileID+"]");}
//         else{
//         System.out.print("["+board.getHeadNode().tileID+","+"Player 1"+"]");
//         }
//         board.moveHead();
//     }
//     return board;
// }

// public static tileList rollPlayer(tileList board, int roll){

// System.out.println("roll: "+roll);

// //find player 1
// while(board.getHeadNode().p1!=true)
//     {
//         board.moveHead();
//     }
// board.getHeadNode().p1 = false;

// board.moveHead(roll);
// board.getHeadNode().p1=true;


// board=displayBoard(board);

//     return board;
// }



//}

