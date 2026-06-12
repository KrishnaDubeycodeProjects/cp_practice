package Leetcode.biweekly180;
public class Main {

    public long maxAlternatingSum(int[] nums, int k) {
        return max(nums, k, 0, true, -1);
    }

    public long max(int[] nums, int k, int i, boolean inc, int num) {
        if (i >= nums.length)
            return 0;
        long max = 0;
        for (int j = i; j < nums.length; j++) {
            if (num == -1) {
                max = Math.max(max,
                        nums[j] + Math.max(max(nums, k, j + k, true, nums[j]), max(nums, k, j + k, false, nums[j])));
            } else {
                if (inc && nums[j] > num) {
                    max = Math.max(max, nums[j] + max(nums, k, j + k, false, nums[j]));
                } else if (!inc && nums[j] < num) {
                    max = Math.max(max, nums[j] + max(nums, k, j + k, true, nums[j]));
                }
            }
        }
        return max;
    }
}