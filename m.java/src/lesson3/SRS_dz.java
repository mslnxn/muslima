package lesson3;
public class SRS_dz {
    public static void main(String[] args) {
        int[] arr = {8, -2, -4, 2, 3, 6};
        System.out.println("Исходный массив: ");
        printArray(arr);
        for (int i = 0; i<arr.length-1; i++){
            int minIndex=i;

            for (int j = i+1; j< arr.length; j++) {
                if (arr[j] < arr[minIndex]) {
                    minIndex= j;
                }
            }

            int temp =arr[i];
            arr[i] =arr[minIndex];
            arr[minIndex] =temp;
            System.out.println("итерация " + (i + 1) + ": ");
            printArray(arr);
        }
    }

    private static  void printArray(int[] array) {
        for (int num : array) {
            System.out.print(num + " ");
        }
        System.out.println();
    }
}