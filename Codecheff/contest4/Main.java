package Codecheff.contest4;

import java.util.Scanner;

public class Main {

    public static void main (String[] args) throws java.lang.Exception
    {
        // your code goes here

        Scanner sc =new Scanner(System.in);
        int t = sc.nextInt();
        while(t-->0){
            int x = sc.nextInt();
            int o = 0;
            int p= 0;
            int h= 0;
            for(int i = 0; i<x; i++){
                int ii = sc.nextInt();
                if(ii == 1)o++;
                else if(ii == 2)p++;
                else h++;
            }
            if(p>0) {
                System.out.println(p - 1 + (Math.min(h, o)));
            }
           else System.out.println(Math.min(h,o));
        }
    }
}
