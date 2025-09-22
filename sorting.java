import java.util.Arrays;
import java.util.Random;

public class sorting {

    //Bubble Sort (membandingkan dan menukar elemen bersebelahan)
    public static void bubbleSort(int arr[]) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }

    //Selection Sort (mencari elemen terkecil dan menukarnya dengan elemen pertama yang belum terurut)
    public static void selectionSort(int arr[]) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            int min = i;
            for (int j = i + 1; j < n; j++) {
                if (arr[j] < arr[min]) {
                    min = j;
                }
            }
            int temp = arr[min];
            arr[min] = arr[i];
            arr[i] = temp;
        }
    }

    //Insertion Sort (menyisipkan satu elemen)
    public static void insertionSort(int[] arr) {
        int n = arr.length;
        for (int i = 1; i < n; i++) {
            int key = arr[i];
            int j = i - 1;
            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j = j - 1;
            }
            arr[j + 1] = key;
        }
     }

     //Generate random
     public static int[] generateRandom(int size) {
        int[] arr = new int[size];
        Random random = new Random();
        for (int i = 0; i < size; i++) {
            arr[i] = random.nextInt(100);
        }
        return arr;
     }

     //Copy 
     public static int[] copyArray(int arr[]) {
        return Arrays.copyOf(arr, arr.length);
     }

     //Print 
        public static void printArray(int arr[]) {
            int n = arr.length;
            for (int i = 0; i < n; ++i)
                System.out.print(arr[i] + " ");
            System.out.println();
        }

    //Main
    public static void main(String args[]) {
        //Generate 10 random numbers
        System.out.println("=== 10 DERET BILANGAN ACAK ===");
        // int[] random10 = generateRandom(10);
        int[] random10 = {34, 7, 23, 32, 5, 62, 32, 12, 78, 1}; 
        System.out.println("Deret Bilangan Acak:");
        printArray(random10);
        System.out.println();

        //Bubble Sort
        System.out.println("=== BUBBLE SORT ===");
        int[] bubbleSorted = copyArray(random10);
        System.out.println("Sebelum diurutkan:");
        printArray(bubbleSorted);
        bubbleSort(bubbleSorted);
        System.out.println("Setelah diurutkan:");
        printArray(bubbleSorted);
        System.out.println();

        //Selection Sort
        System.out.println("=== SELECTION SORT ===");
        int[] selectionSorted = copyArray(random10);
        System.out.println("Sebelum diurutkan:");
        printArray(selectionSorted);
        selectionSort(selectionSorted);
        System.out.println("Setelah diurutkan:");
        printArray(selectionSorted);
        System.out.println();

        //Insertion Sort
        System.out.println("=== INSERTION SORT ===");
        int[] insertionSorted = copyArray(random10);
        System.out.println("Sebelum diurutkan:");
        printArray(insertionSorted);
        insertionSort(insertionSorted);
        System.out.println("Setelah diurutkan:");
        printArray(insertionSorted);
        System.out.println();

    }

}