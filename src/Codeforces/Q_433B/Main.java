package Codeforces.Q_433B;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int[] sorted = arr.clone();
        Arrays.sort(sorted);
        long[] prefixOriginal = new long[n + 1];
        long[] prefixSorted = new long[n + 1];
        for (int i = 1; i <= n; i++) {
            prefixOriginal[i] =
                    prefixOriginal[i - 1] + arr[i - 1];
        }
        for (int i = 1; i <= n; i++) {
            prefixSorted[i] =
                    prefixSorted[i - 1] + sorted[i - 1];
        }
        int m = sc.nextInt();
        for (int i = 0; i < m; i++) {

            int type = sc.nextInt();
            int l = sc.nextInt();
            int r = sc.nextInt();

            long answer;

            if (type == 1)
            {
                answer = prefixOriginal[r]
                        - prefixOriginal[l - 1];
            }
            else
            {
                answer = prefixSorted[r]
                        - prefixSorted[l - 1];
            }
            System.out.println(answer);
        }
        sc.close();
    }
}

