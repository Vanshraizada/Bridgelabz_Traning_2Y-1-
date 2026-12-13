package Codeforces.Q_1690D;

import java.util.*;
public class Main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-->0){
            int n = sc.nextInt();
            int k = sc.nextInt();
            String s = sc.next();
            int count = 0;
            for(int i=0;i<k;i++){
                if(s.charAt(i)== 'W'){
                    count++;
                }
            }
            int min=count;
            for(int i=k;i<n;i++){
                if(s.charAt(i - k)=='W'){
                    count--;
                }
                if(s.charAt(i)=='W'){
                    count++;
                }
                min = Math.min(min, count);
            }
            System.out.println(min);
        }
    }
}


