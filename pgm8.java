import java.util.Arrays;
import java.util.Scanner;

public class Knapsa {

    static int[] weight;
    static int[] value;
    static int[][] memo;

    static int knapsack(int i, int w) {

        if (i == 0 || w == 0)
            return 0;

        if (memo[i][w] != -1)
            return memo[i][w];

        if (weight[i - 1] > w)
            memo[i][w] = knapsack(i - 1, w);
        else
            memo[i][w] = Math.max(
                    knapsack(i - 1, w),
                    value[i - 1] + knapsack(i - 1, w - weight[i - 1]));

        return memo[i][w];
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of items: ");
        int n = sc.nextInt();

        weight = new int[n];
        value = new int[n];

        System.out.println("Enter weights:");

        for (int i = 0; i < n; i++) {
            weight[i] = sc.nextInt();
        }

        System.out.println("Enter values:");

        for (int i = 0; i < n; i++) {
            value[i] = sc.nextInt();
        }

        System.out.print("Enter knapsack capacity: ");
        int W = sc.nextInt();

        memo = new int[n + 1][W + 1];

        for (int[] row : memo)
            Arrays.fill(row, -1);

        int maxValue = knapsack(n, W);

        System.out.println("Maximum value = " + maxValue);

        System.out.println("Selected items:");

        int w = W;

        for (int i = n; i > 0; i--) {

            if (knapsack(i, w) != knapsack(i - 1, w)) {

                System.out.println("Item " + i + " Weight: " + weight[i - 1] + " Value: " + value[i - 1]);
                w -= weight[i - 1];
            }
        }

        System.out.println("\nTime Complexity: O(n*W)");
        System.out.println("Space Complexity: O(n*W)");

        sc.close();
    }
}
