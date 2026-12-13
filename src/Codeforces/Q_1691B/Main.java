package Codeforces.Q_1691B;

import java.util.*;
public class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int t = sc.nextInt();
        while (t-->0){
            int n= sc.nextInt();
            int[] s =new int[n];
            for(int i=0;i<n;i++){
                s[i] = sc.nextInt();
            }
            int[] p=new int[n];
            boolean possible = true;
            int i=0;
            while(i<n){
                int j = i;
                while(j<n && s[j] == s[i]){
                    j++;
                }
                if(j-i==1){
                    possible = false;
                    break;
                }
                for(int k=i; k<j - 1 ;k++){
                    p[k] = k + 2;
                }
                p[j-1]=i+1;
                i = j;
            }
            if(!possible){
                System.out.println(-1);
            } else {
                for(int k = 0; k < n; k++) {
                    System.out.print(p[k] + " ");
                }
                System.out.println();
            }
        }
    }
}

