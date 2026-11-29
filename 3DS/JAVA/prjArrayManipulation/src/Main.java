import java.util.Scanner;

public class Main {
    public static void selectionSort(int[] array) {
        int iMin, tmp, j;

        for (int i = 0; i < array.length - 1; i++) {
            iMin = i;

            for (j = i + 1; j < array.length; j++) {
                if (array[iMin] > array[j]) {
                   iMin = j;
                }
            }
            if(iMin != i) {
                tmp = array[i];
                array[i] = array[iMin];
                array[iMin] = tmp;
            }
        }
    }

    public static void bubbleSort(int[] array) {
        int temp;
       for (int i = 0; i < array.length; i++) {
           for(int j = 0; j < array.length - i - 1; j++) {
               if(array[j] > array[j + 1]) {
                   temp = array[j];
                   array[j] = array[j + 1];
                   array[j +1] = temp;
               }
           }
       }
    }

    public static void insertionSort(int[] array) {
        int temp, j;
        for (int i = 1; i < array.length; i++) {
            j = i;
            while (j > 0 && array[j] < array[j - 1]) {
                temp = array[j];
                array[j] = array[j - 1];
                array[j - 1] = temp;
                j--;
            }
        }
    }

    public static int findOccurence(int[] arr, int num) {
        int occurences = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == num) {
                occurences++;
            }
        }

        return occurences;
    }

    public static String ricercaBinaria(int[] arr, int num) {
        return "";
    }

    public static void rightShift(int[] a) {
        for(int i = a.length - 1; i > 0; i--) {
            a[i] = a[i - 1];
        }
    }

    public static void leftShift(int[] a) {
        for(int i = 0; i < a.length - 1; i++) {
            a[i] = a[i + 1];
        }
    }

    public static void rightRotation(int[] a) {
        int temp = a[a.length - 1];

        for(int i = a.length - 1; i > 0; i--) {
            a[i] = a[i - 1];
        }
        a[0] = temp;
    }

    public static void leftRotation(int[] a) {
        int temp = a[0];

        for(int i = 0; i < a.length - 1; i++) {
            a[i] = a[i + 1];
        }

        a[a.length - 1] = temp;
    }

    public static void main(String[] args) {
        int[] arr =  {5, 4, 2, 5, 3, 8, 4, 7};
        int[] arr1 = {3, 6, 5, 2, 4, 1};
        int[] arr2 = {3, 6, 5, 2, 4, 1, 7};
        int N = 5;

        rightShift(arr);
        rightRotation(arr1);
        leftRotation(arr2);
        leftShift(arr2);
        selectionSort(arr);
        bubbleSort(arr1);
        insertionSort(arr2);

        System.out.println("Il numero " + N + " esce: " + findOccurence(arr, N));

        System.out.println("Selection Sort:");

        for(int i = 0; i < arr.length; i++){
            System.out.print(arr[i] + " ");
        }

        System.out.println();
        System.out.println("Bubble Sort:");

        for(int i = 0; i < arr1.length; i++){
            System.out.print(arr1[i] + " ");
        }

        System.out.println();
        System.out.println("Isertion Sort:");

        for(int i = 0; i < arr2.length; i++){
            System.out.print(arr2[i] + " ");
        }
    }
}