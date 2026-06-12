package Codeforc.rated1000;

import java.util.Arrays;
import java.util.Scanner;

public class DiscountShopping {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int t=  sc.nextInt();
        while (t-->0){
            int x=sc.nextInt(),n=sc.nextInt();
            int[] arr,brr;
            arr = new int[x];
            brr = new int[n];
            for (int i = 0; i < x; i++) {
                arr[i]= sc.nextInt();
            }
            for (int i = 0; i < n; i++) {
                brr[i]= sc.nextInt();
            }
            Arrays.sort(arr);
            Arrays.sort(brr);
            int l  = x-1;
            int s=  0;
            long sum =0;
            for (int i : arr) {
                sum+=i;
            }
            while(l>-1 && s<brr.length) {
            if(brr[s]<=l+1){
                sum-=arr[l-brr[s]+1];
                l-=brr[s];
              s++;
            }
            else break;
            }
            System.out.println(sum);
        }
    }
}
