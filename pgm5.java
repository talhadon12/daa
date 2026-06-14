import java.util.*;

public class Prims {

    static int V;
    static int[] key;
    static boolean[] visited;
    static int[] parent;

    static int minKey() {
        int min = Integer.MAX_VALUE;
        int minIndex = -1;

        for (int i = 0; i < V; i++) {
            if (!visited[i] && key[i] < min) {
                min = key[i];
                minIndex = i;
            }
        }

        return minIndex;
    }

    static void prims(int graph[][]) {

        Arrays.fill(key, Integer.MAX_VALUE);
        Arrays.fill(parent, -1);

        key[0] = 0;

        for (int count = 0; count < V - 1; count++) {

            int u = minKey();
            visited[u] = true;

            for (int v = 0; v < V; v++) {

                if (!visited[v] && graph[u][v] != 0 && graph[u][v] < key[v]) {
                    key[v] = graph[u][v];
                    parent[v] = u;
                }
            }
        }

        int cost = 0;

        System.out.println("\nMinimum Spanning Tree:");

        for (int i = 1; i < V; i++) {
            System.out.println((char)('A'+parent[i]) + " - " + (char)('A'+ i)+ " Weight = " + graph[i][parent[i]]);
            cost += graph[i][parent[i]];
        }

        System.out.println("\nMinimum Cost = " + cost);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of vertices: ");
        V = sc.nextInt();

        int[][] graph = new int[V][V];

        key = new int[V];
        visited = new boolean[V];
        parent = new int[V];

        System.out.println("Enter adjacency matrix:");

        for (int i = 0; i < V; i++) {
            for (int j = 0; j < V; j++) {
                graph[i][j] = sc.nextInt();
            }
        }

        long startTime = System.nanoTime();

        prims(graph);

        long endTime = System.nanoTime();

        System.out.println("\nExecution Time = "
                + (endTime - startTime) + " ns");

        System.out.println("\nTime Complexity: O(V^2)");
        System.out.println("Space Complexity: O(V)");

        sc.close();
    }
}