package Codeforces.Q_978C;

import java.util.Scanner;
public class Main {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        long[] prefix = new long[n];
        for (int i=0;i<n;i++){
            long rooms = sc.nextLong();
            if(i==0){
                prefix[i] = rooms;
            }
            else
            {
                prefix[i] =prefix[i-1]+rooms;
            }
        }
        for(int i=0;i<m;i++){
            long b = sc.nextLong();
            int left = 0;
            int right = n - 1;
            int ans = 0;
            while(left <= right){
                int mid = (left+right)/2;
                if(prefix[mid]>=b){
                    ans = mid;
                    right = mid - 1;
                }
                else
                {
                    left=mid+1;
                }
            }
            long previous = (ans == 0) ? 0 : prefix[ans - 1];
            long room = b - previous;
            System.out.println((ans+1)+" "+room);
        }
    }
}

