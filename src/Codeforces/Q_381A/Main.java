package Codeforces.Q_381A;

import java.util.Scanner;

    public class Main {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int n = sc.nextInt();
            int[] a = new int[n];
            for (int i = 0; i < n; i++) {
                a[i] = sc.nextInt();
            }
            int left=0;
            int right =n-1;
            int sereja =0;
            int dima= 0;

            int turn= 0;
            while (left<=right){
                int card;
                if (a[left]>a[right]){
                    card = a[left];
                    left++;
                }
                else
                {
                    card = a[right];
                    right--;
                }
                if(turn == 0){
                    sereja+= card;
                }
                else
                {
                    dima += card;
                }
                turn = 1 - turn;
            }
            System.out.println(sereja + " " + dima);
        }
    }

