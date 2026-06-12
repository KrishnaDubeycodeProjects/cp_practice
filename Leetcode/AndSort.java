package Leetcode;

import java.util.Arrays;

public class AndSort {
    public static void main(String[] args) {
        int[] arr = {0,1,2,3,7,6,4,5};
        System.out.println(sortPermutation(arr));

    }
    public static int sortPermutation(int[] arr) {
        boolean sorted = true;
        boolean t =true;
        int k =0;

        int[] a = new int[arr.length];
        for(int i=0 ; i<a.length ; i++){
            a[i] = i;
        }
        for(int i=0 ; i<a.length ; i++){
            if(a[i]!=arr[i]){
                sorted = false;
                if(t){
                    k=a[i]&arr[i];
                    t =false;
                }
                if(k!=(a[i]&arr[i])) return 0;
                else{
                   a[arr[i]] = a[i];
                   arr[arr[i]] = arr[i];
                }

            }
        }
        return (sorted==true)?0:k;
    }
    static int findIndex(int[] arr, int num , int i){
        for (int j = i; j < arr.length; j++) {
            if(num==arr[j]) return j;
        }
        return -1;
    }
}
