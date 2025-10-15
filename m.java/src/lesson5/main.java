package lesson5;

public class main{
    public static void main(String[] args) {
        Hero ГЕРОЙ1= new Hero(100,20, "ЛЕД");
        Hero ГЕРОЙ2= new Hero(120,15);

        Boss sss= new Boss();
        sss.setHealth(500);
        sss.setDemage(50);
        sss.setDefenseType("Магическая защита");

        System.out.println("Герои:");
        System.out.println("ГЕРОЙ 1 - Здоровье: " + ГЕРОЙ1.getHealth()+ ", Урон: " + ГЕРОЙ1.getDemage() + ", Суперспособность: " + ГЕРОЙ1.getSuperAbility());
        System.out.println("ГЕРОЙ 2 - Здоровье: " + ГЕРОЙ2.getHealth()+ ", Урон: " + ГЕРОЙ2.getDemage() + ", Суперспособность: " + ГЕРОЙ2.getSuperAbility());

        System.out.println("Босс: Javasqwe");
        System.out.println("Здоровье: " + sss.intgetHealth());
        System.out.println("Урон: " + sss.intgetDemage());
        System.out.println("Типы защиты: "+ sss.getDefenseType());

        Hero[] heroesArray = createHeroes();
        System.out.println("\nИнформация о героях:");
        for (Hero hero: heroesArray) {
            System.out.println("Здоровье: "+ hero.getHealth()+ ", Урон: " + hero.getDemage());
        }
    }

    public static Hero[] createHeroes() {
        Hero ГЕРОЙ1 = new Hero(100, 20, "Лёд");
        Hero ГЕРОЙ2 = new Hero(200,78);
        Hero ГЕРОЙ3 = new Hero(80, 25, "Огонь");

        Hero[] heroesArray = {ГЕРОЙ1, ГЕРОЙ2, ГЕРОЙ3};
        return heroesArray;
    }
}
