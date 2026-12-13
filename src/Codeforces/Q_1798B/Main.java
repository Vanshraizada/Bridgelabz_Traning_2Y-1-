package Codeforces.Q_1798B;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {

            int m = sc.nextInt();

            int[][] days = new int[m][];
            for (int i = 0; i < m; i++) {

                int n = sc.nextInt();

                days[i] = new int[n];

                for (int j = 0; j < n; j++) {
                    days[i][j] = sc.nextInt();
                }
            }

            boolean[] appearsLater = new boolean[50001];

            int[] winners = new int[m];

            boolean possible = true;
            for (int i = m - 1; i >= 0; i--) {
                int winner = -1;
                for (int j = 0; j < days[i].length; j++) {

                    int person = days[i][j];

                    if (!appearsLater[person]) {
                        winner = person;
                        break;
                    }
                }

                if (winner == -1) {
                    possible = false;
                }

                winners[i] = winner;
                for (int j = 0; j < days[i].length; j++) {
                    appearsLater[days[i][j]] = true;
                }
            }

            if (!possible) {
                System.out.println(-1);
            } else {
                for (int i = 0; i < m; i++) {
                    System.out.print(winners[i] + " ");
                }
                System.out.println();
            }
        }


    }
}
