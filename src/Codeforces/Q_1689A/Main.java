package Codeforces.Q_1689A;

import java.util.*;
public class Main {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-->0){
            int n = sc.nextInt();
            int m = sc.nextInt();
            int k = sc.nextInt();
            String a = sc.next();
            String b = sc.next();
            char[] x = a.toCharArray();
            char[] y = b.toCharArray();

            Arrays.sort(x);
            Arrays.sort(y);
            int i = 0;
            int j = 0;
            int countA = 0;
            int countB = 0;

            StringBuilder ans = new StringBuilder();
            while(i<n && j<m){
                if(countA == k){
                    ans.append(y[j]);
                    j++;
                    countB++;
                    countA=0;
                }
                else if(countB==k){
                    ans.append(x[i]);
                    i++;
                    countA++;
                    countB=0;
                }
                else if(x[i]<y[j]){
                    ans.append(x[i]);
                    i++;
                    countA++;
                    countB=0;
                }
                else{
                    ans.append(y[j]);
                    j++;
                    countB++;
                    countA = 0;
                }
            }
            System.out.println(ans);
        }
    }
}

