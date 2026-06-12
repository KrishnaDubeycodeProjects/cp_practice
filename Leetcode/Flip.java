package Leetcode;

import java.util.Arrays;

public class Flip {
    public static void main(String[] args) {
        int[][] arr = {{1,2,3,4},{5,6,7,8},{9,10,11,12},{13,14,15,16}};
        System.out.println(Arrays.toString(reverseSubmatrix(arr,1,0,3

        )));
        for (int[] i : arr) {
            for(int j:i){
                System.out.println(j);
            }
        }
    }
    public static int[][] reverseSubmatrix(int[][] arr, int x, int y, int k) {
        int k_cop = k;
        for(int i = x ;i<x+k ; i++) {
            if (i >= k_cop) break;
            for (int j = y; j < y + k; j++) {
                int swap = arr[i][j];

                arr[i][j] = arr[k_cop + x- 1][j];
                arr[k_cop + x - 1][j] = swap;

            }
            k_cop--;
        }
         return arr;

    }
}
