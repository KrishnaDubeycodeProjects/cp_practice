package SkillFullSaturday;

import java.util.ArrayList;

public class Day7 {
    public static void main(String[] args) {
        int[] arr ={1,3,6,9,11};
        int diff =Integer.MIN_VALUE;
       // smallest and largest ka index nikalo
      int  prev =0;
        for (int i = 1; i <arr.length ; i++) {
            // + contain prev or else current
            if(arr[i]-arr[prev]>0){
                diff = Math.max(diff,arr[i]-arr[prev]);
            }
            else{
                prev =i;
            }
        }
        if(diff ==Integer.MIN_VALUE)diff = 0;
        System.out.println(diff);
    }
}
