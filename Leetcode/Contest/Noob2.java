package Leetcode.Contest;

class Noob2 {
    public static void main(String[] args) {
        Noob2 o  = new Noob2();
        System.out.println(o.minimumDistance(new int[]{1,1,2,3,2,1,2}));
    }
    public int minimumDistance(int[] nums) {
        int max =Integer.MIN_VALUE;
        for(int i : nums)max =Math.max(i,max);
        int[] m = new int[max+1];
        for(int i : nums){
            m[i]++;
            if(m[i]==3)break;
        }
        int ans = Integer.MAX_VALUE;
        int[] prefix = new int[nums.length];
        for(int i:nums){
            if(m[i]>2){
                m[i]=0;
                set(nums,prefix,i);
                ans = Math.min(minimum(prefix),ans);
                zero(prefix);
            }
        }
        return ans==Integer.MAX_VALUE?-1:ans;

    }

    int minimum(int[] prefix){
        int max =Integer.MIN_VALUE;
        for(int i :prefix)max =Math.max(i,max);
        int[] m = new int[max+1];
        for(int i = 0 ; i<prefix.length ; i++){
            m[prefix[i]]=i;
        }
        int minn = Integer.MAX_VALUE;
        for(int i =0 ; i<prefix.length ; i++){
            if(prefix[i]>2){
                int o = m[prefix[i]-2];
                minn = Math.min(minn,((2*i)-(2*o)));
            }
        }
        return minn;
    }

    void zero(int[] z){
        for(int i = 0 ;i<z.length;  i++){
            z[i] =0;
        }
    }

    void set(int[] nums, int[] prefix,int r){
        int count=0;
        for(int i = 0 ;i<nums.length;  i++){
            if(nums[i]==r){
                count++;
                prefix[i]=count;
            }
        }
    }

}