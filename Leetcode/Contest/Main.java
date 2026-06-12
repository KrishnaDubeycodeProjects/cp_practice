package Leetcode.Contest;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        System.out.println(Arrays.toString(subsequenceSumAfterCapping(new int[]{4,3,2,4},5)));
    }

    public static boolean[] subsequenceSumAfterCapping(int[] nums, int k) {
        int max = 0;
        for (int i : nums) max = Math.max(max, i);
        int freq[] = new int[max + 1];
        for (int i : nums) freq[i]++;
        boolean[] boo = new boolean[nums.length];
        int index = 0;
        for (int i = 1; i <= nums.length; i++) {

        }
        return boo;
    }

}