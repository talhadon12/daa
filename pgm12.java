import java.util.*;

public class TSP {

    static int n;
    static int[][] graph;
    static boolean[] visited;

    static int minCost = Integer.MAX_VALUE;

    static int[] path;
    static int[] bestPath;

    static int bound(int cost) {

        int lowerBound = cost;

        for (int i = 0; i < n; i++) {

            if (!visited[i]) {

                int min = Integer.MAX_VALUE;

                for (int j = 0; j < n; j++) {

                    if (graph[i][j] > 0 && (!visited[j] || j == 0)) {
                        min = Math.min(min, graph[i][j]);
                    }
                }

                if (min != Integer.MAX_VALUE)
                    lowerBound += min;
            }
        }

        return lowerBound;
    }

    static void tsp(int currPos, int count, int cost) {

        if (count == n && graph[currPos][0] > 0) {

            int totalCost = cost + graph[currPos][0];

            if (totalCost < minCost) {

                minCost = totalCost;

                for (int i = 0; i < n; i++)
                    bestPath[i] = path[i];
            }

            return;
        }

        for (int i = 0; i < n; i++) {

            if (!visited[i] && graph[currPos][i] > 0) {

                int newCost = cost + graph[currPos][i];

                if (bound(newCost) < minCost) {

                    visited[i] = true;
                    path[count] = i;

                    tsp(i, count + 1, newCost);

                    visited[i] = false;
                }
            }
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of cities: ");
        n = sc.nextInt();

        graph = new int[n][n];
        visited = new boolean[n];

        path = new int[n];
        bestPath = new int[n];

        System.out.println("Enter cost matrix:");

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                graph[i][j] = sc.nextInt();
            }
        }

        visited[0] = true;
        path[0] = 0;

        long startTime = System.nanoTime();

        tsp(0, 1, 0);

        long endTime = System.nanoTime();

        System.out.print("\nShortest Route: ");

        for (int i = 0; i < n; i++) {
            System.out.print(bestPath[i] + " -> ");
        }

        System.out.println("0");

        System.out.println("Minimum Delivery Cost = " + minCost);

        System.out.println("Execution Time = "
                + (endTime - startTime) + " ns");

        System.out.println("\nTime Complexity: O(n!)");
        System.out.println("Space Complexity: O(n)");

        sc.close();
    }
}
