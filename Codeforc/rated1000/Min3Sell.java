package Codeforc.rated1000;

import java.util.Arrays;
import java.util.Scanner;

public class Min3Sell {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int test =sc.nextInt();
        while(test-->0){
           int s= sc.nextInt();
           int[] arr = new int[s];

            for (int i = 0; i < s; i++) {
                arr[i] = sc.nextInt();
            }
            Arrays.sort(arr);
            int l = 0;
            int count=1;
            for (int i = 0; i < s ; i++) {if(arr[i]!=arr[l]){count++;l = i;}}System.out.println(count);}}}
