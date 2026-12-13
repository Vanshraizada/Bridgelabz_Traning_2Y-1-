package Codeforces.Q_1840C;

import java.util.Scanner;
public class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0){
            int n = sc.nextInt();
            int k = sc.nextInt();
            long q = sc.nextLong();

            int count = 0;
            long ans = 0;
            for(int i=0;i<n;i++){
                long temp = sc.nextLong();
                if(temp<=q){
                    count++;
                }
                else
                {
                    if(count >= k){
                        long x=count -k+1;
                        ans +=x*(x+1)/2;
                    }
                    count = 0;
                }
            }
            if(count>=k){
                long x =count-k+1;
                ans += x * (x+1)/2;
            }
            System.out.println(ans);
        }
    }
}

