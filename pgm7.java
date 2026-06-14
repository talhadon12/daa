import java.util.Scanner;

public class FloydWarshall {
    

   static void floyd(int arr[][], int n) {

        for (int k = 0; k < n; k++) {

            for (int i = 0; i < n; i++) {

                for (int j = 0; j < n; j++) {

                    if (arr[i][j] > arr[i][k] + arr[k][j] ) {

                        arr[i][j] = arr[i][k] + arr[k][j];
                    }
                }
            }
        }

        System.out.println("\nShortest Distance Matrix:");

        for (int i = 0; i < n; i++) {

            for (int j = 0; j < n; j++) {

                System.out.print(arr[i][j] + " ");
            }

            System.out.println();
        }
    }

    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of servers: ");

        int n = sc.nextInt();

        int arr[][] = new int[n][n];

        System.out.println("Enter adjacency matrix:");

        for (int i = 0; i < n; i++) {

            for (int j = 0; j < n; j++) {

                arr[i][j] = sc.nextInt();
            }
        }


        long start = System.nanoTime();

        floyd(arr, n);

        long end = System.nanoTime();

        System.out.println("\nExecution Time: " + (end - start) + " ns");

        System.out.println("\nTime Complexity: O(n^3)");

        System.out.println("Space Complexity: O(n^2)");
    }
}