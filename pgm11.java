import java.util.*;

public class SubsetSum {

    static int[] set;
    static ArrayList<Integer> subset = new ArrayList<>();

    static boolean subsetSum(int n, int sum) {

        if (sum == 0) {
            System.out.println("Subset: " + subset);
            return true;
        }

        if (n == 0)
            return false;

        if (set[n - 1] > sum)
            return subsetSum(n - 1, sum);

        subset.add(set[n - 1]);

        if (subsetSum(n - 1, sum - set[n - 1]))
            return true;

        subset.remove(subset.size() - 1);

        return subsetSum(n - 1, sum);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        set = new int[n];

        System.out.println("Enter elements:");
        for (int i = 0; i < n; i++) {
            set[i] = sc.nextInt();
        }

        System.out.print("Enter target sum: ");
        int target = sc.nextInt();

        if (subsetSum(n, target))
            System.out.println("Subset with given sum exists");
        else
            System.out.println("Subset with given sum does not exist");

        System.out.println("\nTime Complexity: O(2^n)");
        System.out.println("Space Complexity: O(n)");

        sc.close();
    }
}
