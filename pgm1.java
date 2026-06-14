import java.util.Arrays;
import java.util.Scanner;

public class QuickSortHoare {

    static int hoarePartition(int arr[], int low, int high) {
        int pivot = arr[low];
        int i = low - 1;
        int j = high + 1;

        while (true) {
            do {
                i++;
            } while (arr[i] < pivot);

            do {
                j--;
            } while (arr[j] > pivot);

            if (i >= j)
                return j;

            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
        }
    }

    static void quickSort(int arr[], int low, int high) {
        if (low < high) {
            int p = hoarePartition(arr, low, high);

            quickSort(arr, low, p);
            quickSort(arr, p + 1, high);
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter " + n + " elements:");

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println("Original Array:");
        System.out.println(Arrays.toString(arr));

        long startTime = System.nanoTime();

        quickSort(arr, 0, arr.length - 1);

        long endTime = System.nanoTime();

        System.out.println("Sorted Array:");
        System.out.println(Arrays.toString(arr));

        System.out.println("Execution Time: " +
                (endTime - startTime) + " ns");

        System.out.println("\nTime Complexity: O(n^2)");
        System.out.println("Space Complexity: O(n)");

        sc.close();
    }
}