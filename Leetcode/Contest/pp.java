package Leetcode.Contest;

import java.util.HashMap;
import java.util.Map;

public class pp {
    public static void main(String[] args) {
//        System.out.println(minimumOR(new int[][]{{3,5},{6,4}}));
        System.out.println(countSubarrays(new int[]{1,2,1,2,2,2,2,3,43,3,2,2,2534,4,52,5325,23,235,235,3,1,1,235,3,524,43,2,23,523,52,532,532,5,235,235,235,235,235,32,5235,235,23,542,346,35,6547,54,74,737,57,36,345,45,236,46,356,32,546,26,355,2523,5,4342,51,532,54,524,64,65,5236,436,345,3465,2,26,45,2352,35,534,524,53,532,54,54,2,24,5}
        ,1,2));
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
        for(int i=0 ;i<nums.length ;i++){
            if(obj.keySet().contains(nums[i])){
                if(obj.get(nums[i])<m)need++;
                obj.put(nums[i],obj.get(nums[i])+1);
            }else{
                if(obj.keySet().size()==k){
                    while(obj.get(nums[p])>0){
                        int v = obj.get(nums[p]);
                        if(v<=m)need--;
                        int ll=p++;
                        if(v==1){
                            obj.remove(nums[ll]);
                            break;}
                        obj.put(nums[ll],v-1);
                    }
                }
                int value = obj.getOrDefault(nums[i],0);
                if(value<m)need++;
                obj.put(nums[i],value+1);

            }


            if(need==k*m) {
                Map<Integer,Integer> ob= new HashMap<>(obj);
                int cal = i;
                for(int pl =p ; pl<i;pl++){

                    cal =pl;
                    if(ob.get(nums[pl])<=m)break;
                    ob.put(nums[pl],ob.get(nums[pl])-1);
                }
                ans+=cal-p+1;
            }
        }
        return ans;
    }
//    public static int minimumOR(int[][] grid) {
//        int m = grid.length ;
//        int n = grid[0].length;
//        int ans =0;
//        for(int i =20 ; i>0 ;i--){
//            boolean p =false;
//            for(int j = 0 ; j<m; j++){
//
//                boolean o = false;
//                for(int k =0 ; k<n ;k++){
//                    int l = ans>>(i-1);
//                    int pl = (grid[j][k]>>(i-1));
//                    int ok = pl|l;
//                    if((ok==l)&&(grid[j][k]>>(i-1))%2==0) {
//                        o = true;
//                        break;
//                    }
//                }
//                if(!o){
//                    p = true;
//                    break;
//                }
//            }
//            if(p)ans|=1<<(i-1);
//
//        }
//        return ans;
//    }

}
