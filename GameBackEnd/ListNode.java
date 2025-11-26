//This section is finished and is responsible for creating a linked list. This stores the tile objects as well as the next and previous tile 
public class ListNode{
    private ListNode next;
      private ListNode prev;
    private gameTile data;

    public ListNode( gameTile data, ListNode prev){
        this.data = data;
         this.prev = prev;

    }    
    
      
    //setters
    public void setNextNode(ListNode nextNode){
       this.next = nextNode;
    }
    public void setPrevNode(ListNode prevNode){
      this.prev = prevNode;
   }

    public void setNodeData(gameTile nodeData){
       this.data = nodeData;
    }
  

    //getters
    public ListNode getNextNode(){
       return this.next;
    }
    public gameTile getNodeData(){
      return this.data;
    }

    public ListNode getPrevNode(){
      return this.prev;
    }
 


   }

