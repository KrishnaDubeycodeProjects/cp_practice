package Leetcode.Contest;

class Noob {
    public static void main(String[] args) {
        System.out.println(minimumDistance(new int[]{1,1,2,3,2,1,2}));
    }
    public static int minimumDistance(int[] nums) {
        int max =Integer.MIN_VALUE;
        for(int i : nums)max =Math.max(i,max);
        int[] m = new int[max+1];
        for(int i : nums){
            m[i]++;
        }
        int x = Integer.MAX_VALUE;
        for(int i =0 ; i<nums.length ; i++){
            if(m[nums[i]]<3){
                continue;
            }
            for(int j= i+1 ; j<nums.length ; j++){
                if(nums[i]==nums[j]){
                    for(int k =j+1 ; k<nums.length ; k++){
                        if(nums[j]==nums[k]){
                            x = Math.min(x,((2*k)-(2*i)));
                        }
                    }
                }
            }
        }
        return x;
    }
}