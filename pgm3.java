import java.util.*;

public class TopologicalSortDFS {

    static int n;
    static int[][] graph;
    static boolean[] visited;
    static Stack<Integer> stack = new Stack<>();

    static void dfs(int vertex) {

        visited[vertex] = true;

        for (int i = 0; i < n; i++) {

            if (graph[vertex][i] == 1 && !visited[i]) {
                dfs(i);
            }
        }

        stack.push(vertex);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of activities: ");
        n = sc.nextInt();

        graph = new int[n][n];
        visited = new boolean[n];

        System.out.print("Enter number of dependencies: ");
        int edges = sc.nextInt();

        System.out.println("\nEnter dependencies (Example: A C means A -> C)");

        for (int i = 0; i < edges; i++) {

            char from = sc.next().toUpperCase().charAt(0);
            char to = sc.next().toUpperCase().charAt(0);

            graph[from - 'A'][to - 'A'] = 1;
        }

        for (int i = 0; i < n; i++) {

            if (!visited[i]) {
                dfs(i);
            }
        }

        System.out.println("\nTopological Order:");

        while (!stack.isEmpty()) {
            System.out.print((char) ('A' + stack.pop()) + " ");
        }

        System.out.println("\nTime Complexity: O(V^2)");
        System.out.println("Space Complexity: O(V)");

        sc.close();
    }
}