package Codeforc.Contest4;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int loop = sc.nextInt();
        while (loop-- > 0) {
            int l = sc.nextInt();
            int[ ] arr = new int[l];
            int small=Integer.MAX_VALUE;
            int large= Integer.MIN_VALUE;
            for (int i = 0; i < l; i++) {
                arr[i] = sc.nextInt();
                if(small>arr[i]){
                    small= arr[i];
                }
                if(large<arr[i]){
                    large= arr[i];
                }
            }
            int x =sc.nextInt();
            if(small<=x && x<=large) System.out.println("YES");
            else System.out.println("NO");
        }
    }
}
