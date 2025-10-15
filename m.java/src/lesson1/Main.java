package lesson1;

import java.util.Scanner;
public class Main {
    public static void main(String[] args){
        String myLab_11;
        //String my_Lab_11;
        final int NUM= 6;
        String word= "ROSE";
        myLab_11 = NUM+ word;
        System.out.println(myLab_11+NUM+word);
        if (NUM<0) {
            System.out.println("Вы сохранили отрицательное число");
        } else if (NUM>0) {
            System.out.println("Вы сохранили попложительное число");
        } else {
            System.out.println( "Вы сохранили ноль");
        }
        Scanner mmm= new Scanner(System.in);
        System.out.println("Введите ваше имя:");
        System.out.println("Привет" + mmm.nextLine( )+"!"+"Мне 18 лет"+".");

    }
}
