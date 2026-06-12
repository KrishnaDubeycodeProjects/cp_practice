package Leetcode.biweekly180;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.PriorityQueue;

public class Solution {
    public static void main(String[] args) {
//        System.out.println(minOperations(new int[]{1,2,3,4}));
//        System.out.println(maxValue(new int[]{2288,4019},new int[]{281,10000}));
        double o = 3/5;
        System.out.println();
    }
    public static int minOperations(int[] nums) {
        int max= Integer.MIN_VALUE;
        for(int i:nums){
            max= Math.max(max,i);
        }
        boolean[] prime = new boolean[max+100];
        Arrays.fill(prime,true);
        prime[0]=false;
        prime[1] =false;
        for(int i =2; i<max+1; i++){
            int mul = i;

            if(prime[i]){
                int inc= 2;
                while(inc*i<max+100){
                    mul=inc*i;
                    prime[mul] = false;
                    inc++;
                }
            }
        }
        int count =0;
        for(int i =0 ; i<nums.length ;i++){
            if(i%2==0 && !prime[nums[i]]){
                int inc = nums[i];
                while(inc<prime.length){
                    inc++;
                    if(prime[inc])break;
                }
                count+=inc-nums[i];
            }
            if(i%2!=0 && prime[nums[i]]){
                int inc = nums[i];
                while(inc<prime.length){
                    inc++;
                    if(!prime[inc])break;
                }
                count+=inc-nums[i];
            }
        }
        return count;
    }

    public static int maxValue(int[] nums1, int[] nums0) {
        PriorityQueue<Integer> o = new PriorityQueue<>((n1,n2)->{return nums1[n2]-nums1[n1];});
        for(int i =0 ; i<nums1.length ; i++)o.offer(i);

        List<Integer> obj = new ArrayList<>();
        List<Integer> ans=  new ArrayList<>();
        while(!o.isEmpty()){
            int index=  o.poll();
            String form = "1".repeat(nums1[index]);
            String too = "0".repeat(nums0[index]);
            obj.addLast((form+too).length());
            ans.addLast((int)calc(form+too));
        }
        long calculate= 0;
       while(!ans.isEmpty()) {
           int op = ans.removeLast();
           int times= obj.removeLast();
           obj.addLast(obj.isEmpty()?0:obj.removeLast()+times);
           calculate+=op%1000000007;
           calculate %= 1000000007;
           if (ans.isEmpty()) break;
           int get = ans.getLast();
           while (times-- > 0) {
               get *= 2;
               get %= 1000000007;
           }
           ans.removeLast();
           ans.addLast(get);

       }
       return (int)calculate;
    }


  static  long calc(String nums){
        long ans= 0;
        long r =1;
        for(int i =0 ; i<nums.length(); i++){
            int in =nums.charAt(nums.length()-1-i)-48;
            r%=1000000007;
            if(in==1)ans+=r;
            ans%=1000000007;
            r<<=1;
        }
        return ans%1000000007;
    }
    }
