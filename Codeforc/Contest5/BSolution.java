package Codeforc.Contest5;

import java.util.Scanner;

public class BSolution {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        int t =sc.nextInt();
        while(t-->0){
            int n =sc.nextInt();
            int[][] arr = new int[2][n];
            for (int i = 0; i < 2; i++) {
                for (int j = 0; j <n ; j++) {
                    arr[i][j] = sc.nextInt();
                }
            }
            print();


        }
    }
    static void print(){
//        if(x.charAt(0)=='1'|| x.charAt(n-1)=='1' || x.charAt(lmax)=='1' || x.charAt(lmin)=='1' ){
//            System.out.println(-1);
//            return;
//        }
//        int count =5;
//        if(lmax==0 || lmax==n-1)count--;
//        if(lmin==0 || lmin==n-1)count--;
//        System.out.println(count);
//        if(lmax!=0)  System.out.println(1+" "+(lmax+1));
//    if(lmin!=0)    System.out.println(1+" "+(lmin+1));
//    if(lmin!=n-1)   System.out.println((lmin+1)+" "+(n));
//    if(lmax!=n-1)    System.out.println((lmax+1)+" "+(n));
//    if(lmax<lmin) System.out.println((lmax+1)+" "+(lmin+1));
//        else System.out.println((lmin+1)+" "+(lmax+1));
        System.out.println(1);
    }
}
