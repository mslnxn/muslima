package lesso2;

import java.util.Random;

public class dz {
    public static String canWalk(int age, int temperature) {
        if (age >= 20 && age <= 45 && temperature >= -20 && temperature <= 30) {
            return "Можно идти гулять";
        } else if (age < 20 && temperature >= 0 && temperature <= 28) {
            return "Можно идти гулять";
        } else if (age > 45 && temperature >= -10 && temperature <= 25) {
            return "Можно идти гулять";
        } else {
            return "Оставайтесь дома";
        }
    }

    public static int generateRandomAge() {
        Random random = new Random();
            return random.nextInt(99) + 18; // от 18 до 99 лет
    }

    public static void main(String[] args) {
        System.out.println("Возраст 20, температура 31" + canWalk(20,31));
        System.out.println("Возраст 15,  температура 29" + canWalk(15,29));
        System.out.println("Возраст 50, температура -5" + canWalk(50,-5));
        System.out.println("Возраст 19, температура -15" +  canWalk(19, -15));
        System.out.println("Возраст 30, температура 35" + canWalk(30, 35));
        System.out.println(canWalk(68,-20));

        int randomAge = generateRandomAge();
        System.out.println("Случайный возраст: "+ randomAge + " ,температура 10 " + canWalk(randomAge, 10));

    }
}
