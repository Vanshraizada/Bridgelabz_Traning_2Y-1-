package Codeforces.Q_1843B;

import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-- > 0){
            int n = sc.nextInt();
            long sum = 0;
            int operations = 0;
            boolean inNegativeGroup = false;
            for (int i = 0;i<n;i++){
                int x = sc.nextInt();
                sum += Math.abs((long) x);
                if(x<0){
                    if(!inNegativeGroup){
                        operations++;
                    }
                    inNegativeGroup = true;
                }
                else if(x > 0)
                {
                    inNegativeGroup = false;
                }
            }
            System.out.println(sum+" "+operations);
        }
    }
}

