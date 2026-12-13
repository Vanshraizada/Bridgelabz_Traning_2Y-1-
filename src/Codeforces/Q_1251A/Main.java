package Codeforces.Q_1251A;


import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            String s = sc.next();
            TreeSet<Character> set = new TreeSet<>();
            int i = 0;
            while(i < s.length()){
                char ch = s.charAt(i);
                int count = 0;
                while(i < s.length() && s.charAt(i) == ch){
                    count++;
                    i++;
                }
                if(count % 2 == 1){
                    set.add(ch);
                }
            }
            for(char ch :set){
                System.out.print(ch);
            }
            System.out.println();
        }
    }
}

