package Leetcode;

public class CountSubarray {
    public static void main(String[] args) {
        System.out.println(bowlSubarrays(new int[]{3,1,2,4}));
    }
    public static long bowlSubarrays(int[] nums) {

        long k = 0;
        int l =0;
        int r  = 2;
        int max =1;

        while(r<nums.length){
            if(r-l<2) {
                r++;
                continue;
            }
            if(Math.min(nums[l],nums[r])<nums[max]){
                if(nums[l]<nums[r]){
                    l++;
                    r=l+2;
                    max=r-1;
                }else {
                    if(r+1==nums.length) {
                        l++;
                        r=l+2;
                        max = r-1;
                    }else{
                        r++;
                    }
                }
            }
            else {
                k++;
                if(r+1==nums.length) {
                    l++;
                    r=l+2;
                    max = r-1;
                }
                else{
                    r++;
                    max=r-1;
                }

            }
        }
        return k;
    }
}
