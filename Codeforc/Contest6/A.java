package Codeforc.Contest6;


import java.util.Scanner;


// Bhai tune galti ki hai maan le
public class A {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            long a =sc.nextInt();
            int[] arr = new int[n];
            for (int i = 0; i <n ; i++) {
                arr[i] = sc.nextInt();
            }
           long b = a+1;
            long ans =0;
            for (int i = 0; i <n ; i++) {
                long am = Math.abs(b-arr[i]);
                long pp= Math.abs(a-arr[i]);
                if(am>=pp){
                    ans--;
                }
                else ans++;
            }
            long an = 0;
            long bs =a-1;
            // Noob
            for (int i = 0; i <n ; i++) {
                long am = Math.abs(bs-arr[i]);
                long pp= Math.abs(a-arr[i]);
                if(am>=pp){
                    an--;
                }
                else an++;
            }
           if(an>ans) System.out.println(bs);
           else System.out.println(b);
        }
    }

}
