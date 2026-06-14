import java.util.*;

public class BellmanFord {

    static int V;
    static int[] dist;

    static void bellmanFord(int graph[][], int source) {

        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[source] = 0;

        // Relax all edges V-1 times
        for (int count = 1; count < V; count++) {

            for (int u = 0; u < V; u++) {

                for (int v = 0; v < V; v++) {

                    if (graph[u][v] != 0 && dist[u] != Integer.MAX_VALUE && dist[u] + graph[u][v] < dist[v]) {

                        dist[v] = dist[u] + graph[u][v];
                    }
                }
            }
        }

        // Check for negative weight cycle
        for (int u = 0; u < V; u++) {

            for (int v = 0; v < V; v++) {

                if (graph[u][v] != 0 && dist[u] != Integer.MAX_VALUE && dist[u] + graph[u][v] < dist[v]) {

                    System.out.println("Negative Weight Cycle Detected");
                    return;
                }
            }
        }

        System.out.println("\nVertex\tDistance from Source");

        for (int i = 0; i < V; i++) {
            System.out.println(i + "\t" + dist[i]);
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of vertices: ");
        V = sc.nextInt();

        int graph[][] = new int[V][V];
        dist = new int[V];

        System.out.println("Enter adjacency matrix:");

        for (int i = 0; i < V; i++) {
            for (int j = 0; j < V; j++) {
                graph[i][j] = sc.nextInt();
            }
        }

        System.out.print("Enter source vertex: ");
        int source = sc.nextInt();

        long startTime = System.nanoTime();

        bellmanFord(graph, source);

        long endTime = System.nanoTime();

        System.out.println("\nExecution Time = "
                + (endTime - startTime) + " ns");

        System.out.println("\nTime Complexity: O(V^3)");
        System.out.println("Space Complexity: O(V)");

        sc.close();
    }
}