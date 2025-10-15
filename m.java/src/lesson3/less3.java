package lesson3;

public class less3 {
    public static void main(String[] args) {
        double[] arr= {8.5, 2.3, -4.1, 2.6, 3.5, 6.2, -7.8, 1.1, 4.4, 5.9, -3.3, 7.7, 2.8, -1.5, 9.9 };
        boolean foundNegative = false;
        double sum = 0;
        int count=0;

        for (double num : arr){
            if (foundNegative){
                if (num > 0) {
                    sum+= num;
                    count++;
                }
            }
            if (num< 0 && !foundNegative) {
                foundNegative=true;
            }
        }
        if (count > 0) {
            double average = sum/count;
            System.out.println("Среднее положительных чисел после первого отрицательного = " + average);
        }else {
            System.out.println("Нет положительных чисел после первого отрицательного.");
        }

    }
}