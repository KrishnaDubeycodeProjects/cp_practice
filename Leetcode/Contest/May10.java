package Leetcode.Contest;

import java.util.*;
// 3 Q expected rank - 7k
public class May10 {
    public static void main(String[] args) {
        System.out.println(minArraySum(new int[]{3,6,2}));
    }
    public static long minArraySum(int[] nums) {
        Arrays.sort(nums);
        int[] freq=  new int[100001];
        int[] mi = new int[100001];
        for(int i :nums){freq[i]++; if(i==1)return nums.length;}

        for(int i :nums){
                int mul =2;
                while((mul*i)<mi.length){
                    if(mi[mul*i]!=0) mi[mul*i]=Math.min(mi[mul*i],i);
                    else mi[mul*i] = i;
                    mul++;
                }

        }
        long ans=0;
        for(int i =2; i<freq.length; i++){
            if(freq[i]!=0){
                ans+= (long) freq[i] *(mi[i]==0?i:mi[i]);
            }
        }
        return ans;
    }
}
