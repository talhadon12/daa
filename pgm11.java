import java.util.*;

public class SubsetSum {

    // Function to check subset sum
    static boolean subsetSum(int[] set, int n, int sum) {

        if (sum == 0)
            return true;

        if (n == 0)
            return false;

        if (set[n - 1] > sum)
            return subsetSum(set, n - 1, sum);

        return subsetSum(set, n - 1, sum) ||
               subsetSum(set, n - 1, sum - set[n - 1]);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        int[] set = new int[n];

        System.out.println("Enter elements:");

        for (int i = 0; i < n; i++) {
            set[i] = sc.nextInt();
        }

        System.out.print("Enter target sum: ");
        int target = sc.nextInt();

        if (subsetSum(set, n, target))
            System.out.println("Subset with given sum exists");
        else
            System.out.println("Subset with given sum does not exist");

        System.out.println("\nTime Complexity: O(2^n)");
        System.out.println("Space Complexity: O(n)");

        sc.close();
    }
}