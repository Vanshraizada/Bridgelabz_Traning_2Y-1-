package Codeforces.Q_281A;


import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String s = sc.next();
        char first = Character.toUpperCase(s.charAt(0));
        System.out.print(first);
        System.out.println(s.substring(1));

        sc.close();
    }
}

