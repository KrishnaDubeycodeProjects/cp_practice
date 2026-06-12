package Leetcode.Contest5;

public class Solution {
    public static int minOperations(int[] nums) {
        int index = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == 0) {
                index = i;
                break;
            }
        }
        int val = 1;
        boolean f = true;
        int indc = index;
        while (nums[((index + 1) % nums.length)] != 0) {
            if (val != nums[((index + 1) % nums.length)]) {
                f = false;
                break;
            } else {
                val++;
                index = (index + 1) % nums.length;
            }
        }
        val = 1;
        index = indc;
        boolean ff = f;
        f= true;
        while (nums[((index - 1 + nums.length) % nums.length)] != 0) {
            if (val != nums[((index - 1 + nums.length) % nums.length)]) {
                f = false;
                break;
            } else {
                val++;
                index = (((index - 1) + nums.length) % nums.length);
            }
        }
        if (!f && !ff) return -1;
        if(f && !ff){
            return Math.min(indc+2,nums.length-indc);
        }
        else if(f && ff){
           return Math.min(Math.min(indc+2,nums.length-indc),Math.min(indc,nums.length-indc+2) );
        }
        return Math.min(indc,nums.length-indc+2);
    }
    public static void main(String[] args) {

        System.out.println(minOperations(new int[]{1,2,3,0}));
    }
}
