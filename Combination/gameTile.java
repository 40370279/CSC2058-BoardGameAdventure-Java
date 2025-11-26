import java.util.Random;

public class gameTile{ //holds all the data related to a tile

//starting tile stats
private int tileID;
private int fertility;
private String plantType;
private boolean usable;
private int tier;
private String tileName;
private int owner; //int 1-4 depending on who owns it
//players (TEMP update at some point)
private boolean p1;
private boolean p2;
private boolean p3;
private boolean p4;


//need 24 tiles
public gameTile( int ID, int tier, String name){

this.tileID = ID;
this.fertility = 10;
this.plantType = "Empty";
this.usable = true;
this.tier = tier; 
this.tileName = name;
if(tier>5){this.owner=-1;}else{this.owner=0;} // so GO! and wildcard tiles cannot be bought



//setPlayers();






}

//setters
public void setFertility(int modifier){
this.fertility =+ modifier;
} 

public void setPlantType(String plant){
this.plantType = plant;
}

public void setUsability(boolean still_usable){
this.usable = still_usable;
}

public void setTier(int tier){
    this.tier = tier;
}

public void setOwner(int owner) {
    this.owner = owner;
}


public void updatePlayerTile(int player, boolean status){ //used to update players position ('true' if a player is on this tile otherwise 'false')
    switch(player){
        case 1: this.p1 = status; break;
        case 2: this.p2 = status; break;
        case 3: this.p3 = status; break;
        case 4: this.p4 = status; break;
    }
}

//getters
public int getFertility(){
    return this.fertility;
}

public String getTileName(){
    return this.tileName;
}

public String getPlantType(){
    return this.plantType;
}
public boolean getUsable(){
    return this.usable;
}
public int getID(){
    return this.tileID;
}
public int getTier(){
    return this.tier;
}
public int getOwner(){
    return this.owner;
}

public boolean getPlayer(int i){ //used for locating player
    switch(i){
        case 1: return this.p1;
         case 2: return this.p2;
          case 3: return this.p3;
           case 4: return this.p4;

    }
    return false;
}

public int generateMoneyOnPassingGo() {
     Random rand = new Random();
        // Adjust the range according to the tier
        int minMoney = tier * 100; // Example: Tier 1 -> 10, Tier 2 -> 20, and so on
        int maxMoney = minMoney + 50; // Example: Tier 1 -> 20, Tier 2 -> 30, and so on
        return rand.nextInt(maxMoney - minMoney + 1) + minMoney;
    }



//WHEN GAME IS INITIALISED, SET EACH TILE TO CORRESPOND TO TIER AS SHOWN ON PP
//GameTile tile1 = new GameTile(1, 1); // Tier 1 tile
//GameTile tile2 = new GameTile(2, 2); // Tier 2 tile
// And so on...



}
