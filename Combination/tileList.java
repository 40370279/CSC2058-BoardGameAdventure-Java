//this is a linked list of tile objects(gameTile.java) composed of nodes(ListNode)

public class tileList{

   private ListNode currentGameTile;
   //private ListNode nextTile;
   private ListNode headNode;
   private ListNode firstListNode;
   private int length;
    
  
    public tileList(){
       //ListNode node = new ListNode();
       this.length=0;       
    } 

    //getters
    public int getLength(){
       return this.length;
    }
    public gameTile getNodeData(){
      return this.currentGameTile.getNodeData();
    }
    public gameTile getHeadNode(){ //head node acts like a pointer and is used to get data from the linked list
      return this.headNode.getNodeData();
    }

    public ListNode useHeadNode(){
      return this.headNode;
    }



    // public ListNode getPrevNode(){
    //   return this.currentGameTile.getPrevNode();
    // }
    public ListNode getNextNode(){
      return this.currentGameTile.getNextNode();
    }

    //modify node
    public void modifyNode(){
      //this.currentGameTile.
      this.currentGameTile.getNodeData().setFertility(length);
    }

    //add node to linked list
   
    public void add(gameTile data){
        if(this.headNode==null){ //creates first node/tile

        ListNode node = new ListNode(data, null);
        this.headNode=node;
        this.firstListNode=node;
        this.firstListNode.getNodeData().updatePlayerTile(1, true); //sets first tile to have players on it *Will need to be updated at player objects are changed
        this.firstListNode.getNodeData().updatePlayerTile(2, true);
        this.firstListNode.getNodeData().updatePlayerTile(3, true);
        this.firstListNode.getNodeData().updatePlayerTile(4, true);
        }
        else{
          
          ListNode node = new ListNode(data, this.headNode); //creates nodes (except first node)

          this.headNode.setNextNode(node); 
          node.setPrevNode(this.headNode);
          this.headNode=node;
        }
        this.length++; //increments length
        if(this.length==MainGame.getNumberOfTiles()){ //checks if length = the set number of tiles and then creates loop for nodes
          this.headNode.setNextNode(this.firstListNode);
          this.firstListNode.setPrevNode(this.headNode);
        }

    }



    //setter
    public void next(ListNode next){
     this.currentGameTile.setNextNode(next);
    }
    

    //move pointer
    public void moveHead(){
      this.headNode= this.headNode.getNextNode();
    }

    public void moveHead(int i){
      if(i>0){
      for(int x=0; x<i;x++){
      this.headNode= this.headNode.getNextNode();
    }}
    else{
      
      i=((i*-1));
      
      for(int x=0; x<i;x++){
        this.headNode= this.headNode.getPrevNode();
    }

    }

   
    
    
    }
  
  }
