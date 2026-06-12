package Codeforc.Contest2;

import java.util.Scanner;

public class LL {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
            String k = sc.next();
            long len = sc.nextLong();
            int l = k.length() - 1;
            int s = 0;
            long count = 0;
            long lx = len;
            while (s < l) {
                if (k.charAt(s) != k.charAt(l)) count++;
                count %= 10007;
                s++;
                l--;
            }
            len -= count;
            if (len > 0) {
                System.out.println(count * 2 + len * 26);
            }
            else if(len<0) System.out.println(lx);
            else System.out.println(count/2);
    }


}