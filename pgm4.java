import java.util.*;

public class Dijkstra {

    static int V;
    static int[] dist;
    static boolean[] visited;
    static int[] parent;

    static int minDistance() {
        int min = Integer.MAX_VALUE;
        int minIndex = -1;

        for (int i = 0; i < V; i++) {
            if (!visited[i] && dist[i] < min) {
                min = dist[i];
                minIndex = i;
            }
        }

        return minIndex;
    }

    static void printPath(int j) {
        if (j == -1)
            return;

        printPath(parent[j]);
        System.out.print(j + " ");
    }

    static void dijkstra(int graph[][], int src) {

        Arrays.fill(dist, Integer.MAX_VALUE);
        Arrays.fill(parent, -1);

        dist[src] = 0;

        for (int count = 0; count < V - 1; count++) {

            int u = minDistance();
            visited[u] = true;

            for (int v = 0; v < V; v++) {

                if (!visited[v] && graph[u][v] != 0 && dist[u] + graph[u][v] < dist[v]) {

                    dist[v] = dist[u] + graph[u][v];
                    parent[v] = u;
                }
            }
        }

        System.out.println("\nShortest Paths from Source " + src);

        for (int i = 0; i < V; i++) {
            System.out.print("\nTo Vertex " + i);
            System.out.print("\nDistance = " + dist[i]);
            System.out.print("\nPath = ");
            printPath(i);
            System.out.println();
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of vertices: ");
        V = sc.nextInt();

        int graph[][] = new int[V][V];

        dist = new int[V];
        visited = new boolean[V];
        parent = new int[V];

        System.out.println("Enter adjacency matrix:");

        for (int i = 0; i < V; i++) {
            for (int j = 0; j < V; j++) {
                graph[i][j] = sc.nextInt();
            }
        }

        System.out.print("Enter source vertex: ");
        int src = sc.nextInt();

        long startTime = System.nanoTime();

        dijkstra(graph, src);

        long endTime = System.nanoTime();

        System.out.println("\nExecution Time: "
                + (endTime - startTime) + " ns");

        System.out.println("\nTime Complexity: O(V^2)");
        System.out.println("Space Complexity: O(V)");

        sc.close();
    }
}