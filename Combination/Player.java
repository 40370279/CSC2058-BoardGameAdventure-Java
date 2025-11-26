public class Player {

static int id_player =1;
private int ID;
private String name;
private int money;
private int crops;
private int cropMod;
private int discount;



public Player(String name){
this.ID = id_player;
this.name = name;
this.money = 500;
this.crops = 0;
this.discount = 0;

id_player++;

}



//setters
public void setCrops(int crops) {
    this.crops = crops;
}

public void modifyCrops(){ // plus or minus cash mount
    this.crops = this.crops + cropMod;
}

public void setCropMod(int cropMod) {
    this.cropMod = cropMod;
}

public void modifyCropMod(int cropModifier){ // plus or minus cash mount
    this.cropMod = this.cropMod + cropModifier;
}

public void setMoney(int cash){ //for setting money
this.money = cash;
}

public void modifyMoney(int cash){ // plus or minus cash mount
    this.money = this.money + cash;
}

public void setDiscountStatus(int i){
    this.discount = i;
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

public int getCrops(){
    return this.crops;
}

public int getCropMod(){
    return this.cropMod;
}

public int getDiscount(){
    return this.discount;
}

}
