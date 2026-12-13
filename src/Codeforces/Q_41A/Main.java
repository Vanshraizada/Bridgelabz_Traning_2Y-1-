package Codeforces.Q_41A;

import java.util.Scanner;
public class Main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        String t = sc.next();
        String reverse = "";
        for(int i=s.length()-1;i>= 0;i--){
            reverse = reverse + s.charAt(i);
        }
        if(reverse.equals(t)){
            System.out.println("YES");
        } else
        {
            System.out.println("NO");
        }
    }
}

