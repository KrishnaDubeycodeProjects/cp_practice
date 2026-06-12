package Codeforc.Contest6;

import java.util.Scanner;

public class D {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long t = sc.nextInt();
        while (t-- > 0) {
            long x = 1l*sc.nextLong();
            long y = 1l*sc.nextLong();
            long k = 1L*sc.nextLong();
            long f = 1L;
            long last = 1000000000000L;
            if(remain(last,x,y)<k) System.out.println(-1);
           else {
                while (f < last) {
                    long mid = 1L * (((last - f) / 2) + f);
                    if (remain(mid, x, y) < k) {
                        f = mid + 1;
                    } else {
                        last = mid;
                    }
                }
                System.out.println(f);
            }
        }
    }
    static long remain(long z , long x, long y ){
        long remain =0;
        while(x-->0){
           remain = z-z/y;
            z = remain;
        }
        return remain;
    }
}
