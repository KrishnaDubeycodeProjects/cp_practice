package Leetcode;

import java.util.Arrays;

public class ConstructaTriangle {
    public static void main(String[] args) {
        System.out.println(Arrays.toString(constructRectangle(18)));
    }
    public static int[] constructRectangle(int area) {
        int[] arr = new int[2];
        int x =1;
        int diff = Integer.MAX_VALUE;
        while(x<=area/2){
            if(area%x==0){
                int q = area/x;
                int pos = q-x;
                pos = (pos<0)?-pos:pos;
                if(diff>pos){
                    diff =pos;
                    arr[0] = q;

                    arr[1] = x;
                }
            }
            x++;

        }
        return arr;
    }
}
