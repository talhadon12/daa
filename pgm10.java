import java.util.*;

public class NQueens {

    static int N;
    static int solutionCount = 0;
    static int board[][];

    static boolean isSafe(int row, int col) {

        for (int i = 0; i < row; i++) {
            if (board[i][col] == 1)
                return false;
        }

        for (int i = row - 1, j = col - 1; i >= 0 && j >= 0; i--, j--) {
            if (board[i][j] == 1)
                return false;
        }

        for (int i = row - 1, j = col + 1; i >= 0 && j < N; i--, j++) {
            if (board[i][j] == 1)
                return false;
        }

        return true;
    }

    static void printBoard() {

        solutionCount++;

        System.out.println("\nSolution " + solutionCount + ":");

        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
            System.out.print(board[i][j] == 1 ? "Q " : "- ");
            }
            System.out.println();
        }

        // optional :

        int q = 1;

         for(int i = 0; i < N; i++) {
            for(int j = 0; j < N; j++){
                if(board[i][j] == 1)
                {
                    System.out.println("Queen " + q +" is placed at Row " + i+1 +" and Column " + j+1);
                    q++;
                }
            }
        }

        //--------------
    }

    static void solve( int row) {

        if (row == N) {
            printBoard();
            return;
        }

        for (int col = 0; col < N; col++) {

            if (isSafe(row, col)) {
                board[row][col] = 1;
                solve( row + 1);
                board[row][col] = 0;
            }
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter value of N: ");
        N = sc.nextInt();

         board = new int[N][N];

        long startTime = System.nanoTime();

        solve( 0);

        long endTime = System.nanoTime();

        if (solutionCount == 0)
            System.out.println("No Solution Exists");

        System.out.println("\nTotal Solutions = " + solutionCount);

        System.out.println("Execution Time = "
                + (endTime - startTime) + " ns");

        System.out.println("\nTime Complexity: O(N!)");
        System.out.println("Space Complexity: O(N^2)");

        sc.close();
    }
}