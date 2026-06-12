package CSES;

import java.util.Arrays;
import java.util.Scanner;

public class Dice {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        long s =sc.nextInt();
        long t = sc.nextInt();
        int[] j = new int[(int)s];
        for (int i = 0; i <s ; i++) {
            j[i] = sc.nextInt();
        }
        long[] arr = new long[(int)t];
            Arrays.fill(arr,-1);
        for (int i = 1; i <=t; i++) {
            call(i, 0, arr, j);
        }
        System.out.println(arr[(int)t-1]);
    }
    public static long call(long s,long count,long[]arr,int[] j)
    {
        if( count>s)return 0;
        if(count == s) {
            return 1;
        }
        if(arr[(int) (s-count-1)]!=-1)return arr[(int) (s-count-1)];

       long cal =0;
        for (int jp:j) {
            if(count+jp>s)continue;
          long json=   call(s,count+jp , arr,j);
               if(json!=-1)cal+=json;
        }
        cal%=1000000007;
         return arr[(int)(s-count-1)] = cal;

    }
}
