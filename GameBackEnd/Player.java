public class Player {

static int id_player =1;
private int ID;
private String name;
private int money;




public Player(String name){
this.ID = id_player;
this.name = name;
this.money = 100;

id_player++;

}



//setters
public void setMoney(int cash){ //for setting money
this.money = cash;
}

public void modifyMoney(int cash){ // plus or minus cash mount
    this.money = this.money + cash;
}

public void setName(String name) {
    this.name = name;
}

//getters
public String getName(){
    return this.name;
}


public int getID(){
    return this.ID;
}

public int getMoney(){
    return this.money;
}




}
