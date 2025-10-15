package lesson6;

import javax.lang.model.element.Name;

public class GameEntity {
    private int health;
    private int demage;
    private  String name;

    public int getHealth() {
       return health;
    }

    public void setHealth(int health) {
        this.health = health;
    }

    public int getDemage() {
       return demage;
    }

    public void setDemage(int demage){
        this.demage=demage;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name= name;
    }
}
