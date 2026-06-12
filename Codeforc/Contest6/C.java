package Codeforc.Contest6;

import java.util.Scanner;

public class C {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long t = sc.nextInt();
        while (t-- > 0) {
           int n = sc.nextInt();
           int[] arr =new int[n];
            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
            }
           int s = sum(arr);
           int l = n;
           int r =n;
            for (int i =arr.length-1 ; i>=0 ; i--) {
                if(l+r>arr[i]){
                    break;
                }
                else {
                    l = i;
                    r = i;
                }
            }
            int rc = 1;
            int lc = 1;
            for (int i =0; i<arr.length ; i++) {
                if(lc+rc>arr[i]){
                    break;
                }
                else{
                    lc = i+2;
                    rc = i+2;
                }
            }
            for (int i = 0; i < n; i++) {
               if(i>=lc-1 && i<=r-1) arr[i] = lc+r;
            }
            System.out.println(Math.max(s,sum(arr)));
        }
    }
   static int sum(int[] arr){
        int s =0;
       for (int i : arr) {
           s+=i;

       }return s;
   }

}
