package Codeforc.Contest2;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int testcase = sc.nextInt();
        while (testcase-- > 0) {
            long k = sc.nextLong();
            k%=1000000000+7;
            long t1= 0;
            long t2  = 1;
            long t3= 1;
            if(k<=3){
                if(k==1) System.out.println(0);
                else System.out.println(1);
            }
            for (int i = 3; i < k ; i++) {
                long ans = t1+t2+t3;
                ans%=1000000000+7;
                t1=t2;
                t2=t3;
                t3=ans;
            }
         if(k>3)   System.out.println(t3%(1000000000+7));
        }
    }
}
