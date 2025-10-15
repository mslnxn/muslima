package lesson6;

public class Boss extends  GameEntity{
    private Weapon weapon;

    public Weapon getWeapon() {
        return weapon;
    }

    public void setWeapon(Weapon weapon) {
        this.weapon=weapon;
    }

    public String printInfo(){
        return  "Босс: " +getName()+ " | Здоровье: " +getHealth()+ " | Урон: " +getDemage()+ " | Оружие: "+weapon.getWeaponName()+" (" +weapon.getWeaponType()+")";
    }
}
