import java.util.*;

public class GaleShapley {

    static boolean prefersNewMan(int[][] womenPref, int woman, int newMan, int currentMan) {

        for (int man : womenPref[woman]) {

            if (man == newMan)
                return true;

            if (man == currentMan)
                return false;
        }

        return false;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = 4;

        int[][] menPref = new int[n][n];
        int[][] womenPref = new int[n][n];

        // Input men's preferences
        for (int i = 0; i < n; i++) {

            System.out.println("\nEnter preferences for Man "+ (char) ('A' + i));

            for (int j = 0; j < n; j++) {

                char ch = sc.next().toUpperCase().charAt(0);

                // W->0, X->1, Y->2, Z->3
                menPref[i][j] = ch - 'W';
            }
        }

        // Input women's preferences
        for (int i = 0; i < n; i++) {

            System.out.println("\nEnter preferences for Woman " + (char) ('W' + i));

            for (int j = 0; j < n; j++) {

                char ch = sc.next().toUpperCase().charAt(0);

                // A->0, B->1, C->2, D->3
                womenPref[i][j] = ch - 'A';
            }
        }

        int[] womenPartner = new int[n];
        Arrays.fill(womenPartner, -1);

        boolean[] manFree = new boolean[n];
        Arrays.fill(manFree, true);

        int[] nextProposal = new int[n];

        while (true) {

            int freeMan = -1;

            for (int i = 0; i < n; i++) {

                if (manFree[i]) {
                    freeMan = i;
                    break;
                }
            }

            if (freeMan == -1)
                break;

            int woman = menPref[freeMan][nextProposal[freeMan]];

            nextProposal[freeMan]++;

            if (womenPartner[woman] == -1) {

                womenPartner[woman] = freeMan;
                manFree[freeMan] = false;

            } else {

                int currentPartner =womenPartner[woman];
  
                if (prefersNewMan(womenPref,woman,freeMan,currentPartner)) {

                    womenPartner[woman] = freeMan;

                    manFree[freeMan] = false;
                    manFree[currentPartner] = true;
                }
            }
        }

        System.out.println("\nStable Matching:");

        for (int i = 0; i < n; i++) {

            System.out.println((char) ('W' + i) + " <-> " + (char) ('A' + womenPartner[i]));
        }

        System.out.println("\nTime Complexity: O(n^2)");
        System.out.println("Space Complexity: O(n)");

        sc.close();
    }
}