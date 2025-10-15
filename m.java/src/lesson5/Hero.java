package lesson5;

public class Hero {
    private int health;
    private int demage;
    private String superAbility;

    public Hero(int health,int demage, String superAbilitys) {
        this.health= health;
        this.demage= demage;
        this.superAbility= superAbilitys;
    }
    public Hero(int health, int demage) {
        this.health=health;
        this.demage=demage;
        this.superAbility="Нет";
    }

    public int getHealth() {
        return health;
    }
    public int getDemage(){
        return demage;
    }
    public String getSuperAbility() {
        return superAbility;
    }
}

