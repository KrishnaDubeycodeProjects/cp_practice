package Codecheff;

import java.util.Scanner;

public class Qno {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int test = sc.nextInt();
        while (test-- > 0) {
            int x = sc.nextInt();
            String arr = sc.next();
            boolean t = false;
            int in0 = 0;
            int in = -1;
            int count0=0;
            for (int i = 0; i < x; i++) {
                if(arr.charAt(i)=='0')count0++;
                if ((arr.charAt(i) == '0' && in0 == 0) || (arr.charAt(i) == '0' && i-in==1)) {
                    in0 = -1;
                    in = i;
                } else if (in0==-1 && i - in > 2) {
                    System.out.println("NO");
                    t = true;
                    break;
                } else if (arr.charAt(i) == '0') {
                    in0 = 0;
                    in = -1;
                }
            }
            if(!t && count0==1) System.out.println("NO");
       else if (!t) System.out.println("YES");
        }
    }
}
