import java.util.Arrays;
import java.util.Scanner;

public class HorspoolStringMatching {

    static int[] table;
    static String pattern;
    static String text;

    static int SIZE = 256;

    static void buildShiftTable() {

        int m = pattern.length();
        Arrays.fill(table, m);

        for (int i = 0; i < m - 1; i++) {

            table[(int) pattern.charAt(i)] = m - i - 1;
        }
    }

    static int horspool() {

        int n = text.length();
        int m = pattern.length();

        table = new int[SIZE];
        buildShiftTable();

        int i = m - 1;

        while (i < n) {

            int k = 0;

            while (k < m && pattern.charAt(m - k - 1) == text.charAt(i - k)) {
                k++;
            }

            if (k == m) {
                return i - m + 1;
            }
            
            else {
                i += table[text.charAt(i)];
            }
        }
        return -1;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter text: ");
        text = sc.nextLine();

        System.out.print("Enter pattern: ");
        pattern = sc.nextLine(); 

        int result = horspool();

        if (result != -1)

            System.out.println("Pattern found at index: " + result);

        else

            System.out.println(
                    "Pattern not found");

        System.out.println("\nTime Complexity: O(nm)");
        System.out.println("Space Complexity: O(1)");

        sc.close();
    }
}