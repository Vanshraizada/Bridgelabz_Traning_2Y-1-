package Codeforces.Q_1462A;

import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int t=sc.nextInt();
        while (t-- >0) {
            int n = sc.nextInt();
            int[] b = new int[n];
            int[] a = new int[n];
            for (int i = 0; i < n; i++) {
                b[i] = sc.nextInt();
            }
            int left = 0;
            int right = n - 1;
            for (int i = 0; i < n; i++) {
                if (i % 2 == 0) {
                    a[i] = b[left];
                    left++;
                } else {
                    a[i] = b[right];
                    right--;
                }
            }
            for (int i = 0; i < n; i++) {
                System.out.print(a[i] + " ");
            }
            System.out.println();
        }
    }
}