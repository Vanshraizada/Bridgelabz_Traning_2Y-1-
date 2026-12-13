package Codeforces.Q_1789B;

import java.util.*;
public class Main {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0){
            int n=sc.nextInt();
            String s=sc.next();
            boolean foundMismatch = false;
            boolean mismatchEnded = false;
            boolean possible = true;
            for (int i=0;i<n/2; i++){
                char left = s.charAt(i);
                char right = s.charAt(n-1 -i);
                if(left!=right){
                    if(mismatchEnded){
                        possible = false;
                        break;
                    }
                    foundMismatch = true;
                }
                else
                {
                    if(foundMismatch){
                        mismatchEnded = true;
                    }
                }
            }
            if(possible){
                System.out.println("YES");
            }
            else{
                System.out.println("NO");
            }
        }
    }
}

