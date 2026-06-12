package Leetcode.Contest;

import java.util.HashMap;
import java.util.Map;

class SubaarayFL {
    public static void main(String[] args) {
        System.out.println(countStableSubarrays(new int[]{-4,4,0,0,-8,-4}));
    }
    public static long countStableSubarrays(int[] capacity) {
        int[] prefix = new int[capacity.length];
        prefix[0] = capacity[0];
        for(int i = 1; i<capacity.length ; i++){
            prefix[i]+=prefix[i-1]+capacity[i];
        }
        long ans= 0;
        Map<Long,Integer> obj = new HashMap<>();
        obj.put((long)capacity[0],1);
        for(int i =2 ;i<capacity.length ; i++){
            int count = obj.getOrDefault((long)capacity[i],0);
            if(count!=0){
                ans+=  Detect(count,i,prefix,capacity);
            }
            int countp = obj.getOrDefault((long)capacity[i-1],0);
            obj.put((long)capacity[i-1],countp+1);
        }
        return ans;
    }
    static long Detect(int count , int i , int[] prefix,int[] capacity){
        long p = 0;
        long pl=0;
        for(int j= 0 ; j<i-1; j++){
            if(count==0)break;
            if(capacity[j]==capacity[i]){
                int t =    prefix[i];
                t-=p;
                if(t%3==0 && t/3==capacity[j]){
                    pl++;
                    count--;
                }
            }
            p+=capacity[j];


        }
        return pl;
    }

}
