package Leetcode;

import HackerRank.Main;

import java.util.*;

public class DistanceQueue {

    public static void main(String[] args) {
        DistanceQueue obj = new DistanceQueue();
        ;
        System.out.println(obj.perfectPairs(new int[]{-3,2,-1,4}));
    }

    public long perfectPairs(int[] nums) {
        for (int i = 0; i < nums.length; i++) {
            nums[i] = (nums[i] < 0) ? -nums[i] : nums[i];

        }
        Arrays.sort(nums);
        Deque<Integer> oj = new ArrayDeque<>();
        oj.addFirst(nums[0]);
        long count = 0;
        for (int i = 1; i < nums.length; i++) {
            int p = nums[i]-oj.peek();
            p = (p < 0) ? -p : p;
            if (oj.peek() >= p) {
                count = count + oj.size();
                oj.addLast(nums[i]);

            } else {
                oj.removeFirst();
               while(!oj.isEmpty()){
                   p = nums[i]-oj.peek();
                    p = (p < 0) ? -p : p;
                    if (oj.peek() >= p) {
                        count = count + oj.size();
                        break;
                    }
                    else {
                        oj.removeFirst();
                    }
                }
               oj.addLast(nums[i]);
            }
        }
        return count;
    }


}
