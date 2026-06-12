package Codecheff;

import java.util.Arrays;
import java.util.Scanner;

public class Mod3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int test = sc.nextInt();

        while (test-- > 0) {
            int N = sc.nextInt();
            int countZ=0;
            boolean[] n = new boolean[N];

            int[] arr = new int[N];
            for (int i = 0; i < N; i++) {
                arr[i] = sc.nextInt();

                if(arr[i]==0)countZ++;
                else n[arr[i]-1]=true;
            }
            int start=0;
            for (int i = 0; i < N; i++) {
                if(arr[i]!=i+1){
                    start = i;
                    break;
                }
            }
            int last=N-1;
            for (int i = N-1; i>=0; i--) {
                if(arr[i]!=i+1){
                   last = i;
                    break;
                }
            }
            int ans=0;
            if(arr[start]==0 && countZ==1 && !n[start]) ans--;
            ans+=last-start+1;
            System.out.println(ans);
        }
    }
}
