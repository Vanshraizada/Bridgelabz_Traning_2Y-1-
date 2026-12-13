package Codeforces.Q_791A;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int years=0;
        int a= sc.nextInt();
        int b= sc.nextInt();
        while (a<=b){
            a=a*3;
            b=b*2;
            years++;
        }
        System.out.println(years);
    }
}
