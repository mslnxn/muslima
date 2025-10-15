package lesson6;
 public class Main {
     public static void main(String[] args) {
         Weapon bossWeapon= new Weapon();
         bossWeapon.setWeaponType(WeaponType.SWORD);
         bossWeapon.setWeaponName("Огненный меч");

         Boss boss=new Boss();
         boss.setName("Лулу");
         boss.setHealth(998);
         boss.setDemage(1200);
         boss.setWeapon(bossWeapon);
         System.out.println(boss.printInfo());

         Skeleton blur=new Skeleton();
                 blur.setName("Стража");
                 blur.setHealth(550);
                 blur.setDemage(60);
                 blur.setNumberOfArrows(35);
                 Weapon luk=new Weapon();
                 luk.setWeaponType(WeaponType.BOW);
                 luk.setWeaponName("Темный лук");
                 blur.setWeapon(luk);

                 Skeleton blur1=new Skeleton();
                 blur1.setName("Охотник");
                 blur1.setHealth(600);
                 blur1.setDemage(65);
                 blur1.setNumberOfArrows(48);
                 Weapon star = new Weapon();
                 star.setWeaponType(WeaponType.MAGIC);
                 star.setWeaponName("Тень звезды");
                 blur1.setWeapon(star);
         System.out.println(blur.printInfo());
         System.out.println(blur1.printInfo());
     }
}