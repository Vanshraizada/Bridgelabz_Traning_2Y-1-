package Codeforces.Q_1430C;


import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            StringBuilder sb = new StringBuilder();
            sb.append(2).append("\n");

            int current = n;
            for (int i = n - 1; i >= 1; i--) {
                sb.append(current).append(" ").append(i).append("\n");
                current = (current + i + 1) / 2;
            }
            System.out.print(sb);
        }
    }
}

