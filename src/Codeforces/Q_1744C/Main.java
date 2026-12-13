package Codeforces.Q_1744C;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            char c = sc.next().charAt(0);
            String s = sc.next();

            if(c=='g'){
                System.out.println(0);
                continue;
            }
            String doubled = s + s;
            int lastGreen = -1;
            int maxWait = 0;

            for(int i=2*n-1;i>= 0; i--){
                if(doubled.charAt(i) == 'g'){
                    lastGreen = i;
                }
                if(i < n && doubled.charAt(i) == c && lastGreen != -1){
                    maxWait = Math.max(maxWait, lastGreen - i);
                }
            }
            System.out.println(maxWait);
        }
    }
}
