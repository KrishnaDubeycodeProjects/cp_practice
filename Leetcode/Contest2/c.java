package Leetcode.Contest2;

import java.util.HashMap;
import java.util.Map;

public class c {
    public static void main(String[] args) {
        c obj = new c();
        System.out.println(obj.countSubarrays(new int[]{2,2,2,1,1,2,2,3,3},2,2));
    }
    public static long countSubarrays(int[] nums, int k, int m) {
       /*
       so in this
       :--
            map this and take a variable up  to thressold and keep remove and add based on variable
            to remove need pq

       */
        long ans= 0;
        int p =0;
        Map<Integer,Integer> obj = new HashMap<>();
        int need = 0;
        int extra = 0;

        for(int i=0 ;i<nums.length ;i++){
            if(obj.keySet().contains(nums[i])){
                if(obj.get(nums[i])<m)need++;
                int vs=obj.get(nums[i]);
                obj.put(nums[i],vs+1);

            }else{
                if(obj.keySet().size()==k){
                    while(obj.get(nums[p])>0){
                        int v = obj.get(nums[p]);
                        if(v<=m)need--;
                        int ll=p++;
                        if(v==1){
                            obj.remove(nums[ll]);
                            extra =0;
                            break;}

                        obj.put(nums[ll],v-1);
                    }
                }
                int value = obj.getOrDefault(nums[i],0);
                if(value<m)need++;
                obj.put(nums[i],value+1);
            }
            if(need==k*m) {
                while(obj.get(nums[p])>m){
                    obj.put(nums[p],obj.get(nums[p])-1);
                    p++;
                    extra++;
                }
                ans +=extra+1;
            }
        }
        return ans;
    }
}
