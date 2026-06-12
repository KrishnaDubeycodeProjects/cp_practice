package Codeforc.rated1000;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int test =sc.nextInt();
        while(test-->0) {
            int s = sc.nextInt();
            int a = sc.nextInt();
            int b = sc.nextInt();
            System.out.println((s & a & b) == 0 ? "No" : "Yes");
        }
    }
}
