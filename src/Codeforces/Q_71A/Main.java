package Codeforces.Q_71A;


import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for(int i=0;i<n;i++){
            String s = sc.next();
            if(s.length()>10){
                char first=s.charAt(0);
                char last=s.charAt(s.length()- 1);
                int middle=s.length()-2;
                System.out.println(first+ "" + middle + last);
            }
            else
            {
                System.out.println(s);
            }
        }
    }
}

