package Leetcode.Contest.C.Q1;

import java.util.HashMap;
import java.util.*;

public class Solution {
    public static void main(String[] args) {
        StringBuilder o = new StringBuilder();
//        System.out.println(countPairs(new String[]{"fusion","layout"}));
        System.out.println(maximumAND(new int[]{3,1,2},8,2));

    }
//    public static long countPairs(String[] words) {
//
//        Map<String, Long> obj = new HashMap<>();
//        for (int i = 0; i < words.length; i++) {
//            String s = words[i];
//            int test = s.charAt(0) - 'a';
//            int diff;
//            StringBuilder ok = new StringBuilder();
//            ok.append('a');
//            for (int j = 1; j < s.length(); j++) {
//                int tp = s.charAt(j) - 'a';
//                if (tp >= test) {
//                    diff = tp - test;
//                    test = tp;
//                } else {
//                    diff =(26-( test - tp))%26;
//                    test = tp;
//                }
//                char p = (char)(ok.charAt(ok.length() - 1) + diff);
//                ok.append((char) (((char)(ok.charAt(ok.length() - 1) + diff)-'a') % 26 + 'a'));
//            }
//            words[i] = ok.toString();
//        }
//        long ans = 0;
//        for (String i : words) {
//            long get = obj.getOrDefault(i, (long) 0);
//            obj.put(i, get + 1);
//            ans += get;
//        }
//        return ans;
//    }

    public static int maximumAND(int[] nums, int k, int m) {
        Arrays.sort(nums);
        int p1 =nums.length-1;
        int p2 = nums.length-1-(m-1);
        int sum =0;
        int count=0;
        for(int i =p1 ; i>=p2 && i>=0; i--){
            sum+=nums[i];
        }
        for(int i =p2-1; i>=0 ; i--){
            sum-=nums[p1];
            int optimal = (m-1)*nums[p1];
            int req = optimal-sum;
            if(k>=req){
                count = Math.max(count,nums[p1]+((k-req)/m));
            }
            p1--;
            sum +=nums[i];
        }
       sum-=nums[p1];
        int optimal = (m-1)*nums[p1];
        int req = optimal-sum;
        if(k>=req){
            count = Math.max(count,nums[p1]+((k-req)/m));
        }

        return count;
    }
}
