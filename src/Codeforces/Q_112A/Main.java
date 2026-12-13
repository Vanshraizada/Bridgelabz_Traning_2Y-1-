package Codeforces.Q_112A;

import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s1 = sc.nextLine();
        String s2 = sc.nextLine();
        int result = s1.compareToIgnoreCase(s2);
        if(result<0){
            System.out.println(-1);
        }
        else if(result>0){
            System.out.println(1);
        }
        else{
            System.out.println(0);
        }
    }
}

