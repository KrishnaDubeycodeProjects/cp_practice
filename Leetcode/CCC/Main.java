package Leetcode.CCC;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
//        System.out.println(maximumSum(new int[]{8,7,4,3}));
        System.out.println(minCost("aaa",new int[]{907055607,714321275,852902050}));
    }
    public static int maximumSum(int[] nums) {
        int var= 0;
        int most= 0;

        for(int i =0 ; i<3;i++)var+=nums[i];
        if(var!=0 &&var%3==0)most = var;
        for(int i =1; i<nums.length-2;i++){
            var=var-nums[i-1]+nums[i+2];
            if(var%3==0)   most = Math.max(most,var);
        }
        return most;
    }
    public static  long minCost(String s, int[] cost) {
        long max = 0;
        for(int i : cost)max+=i;
        long[] a = new long[26];
        for(int i =0 ; i<s.length(); i++){
            a[s.charAt(i)-'a']+=cost[i];
        }
        long max2 =0;
        for(long i:a){
            max2 = Math.max(max2,i);
        }
        return max-max2;
    }
}
