package Codeforc.Contest4;

import java.util.Scanner;

public class EvenMod {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int loop = sc.nextInt();
        while (loop-- > 0) {
            int l = sc.nextInt();
            int[] arr = new int[l];
            for (int i = 0; i < l; i++) {
                arr[i] = sc.nextInt();
            }
            boolean p = false;
            for (int i = 0; i < l; i++) {
                for (int j = i+1; j < l; j++) {
                    if ((arr[j] % arr[i])%2== 0) {
                        System.out.println(arr[i] + " " + arr[j]);
                        p = true;
                        break;
                    }
                }
                if(p)break;
            }
          if(!p)  System.out.println(-1);

        }
    }
}
