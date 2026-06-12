//package Leetcode.Contest2;
//
//import SkillFullSaturday.Index;
//
//import java.util.*;
//
//public class Main {
   static class Pair{
        int d;
        int e;

       public Pair(int d, int e) {
           this.d = d;
           this.e = e;
       }
    }
    public static void main(String[] args) {

//        System.out.println(Arrays.toString(sumAndMultiply( "9223538386222334255",new int[][]{{0,9}}

    Set<Integer> o = new HashSet<>();
    }

////        System.out.println(maxBalancedSubarray(new int[]{4,4,3,4,1,4,0,4,1,1,1,2,0,3,2,2,3,3,4,2,1,1,1,1,0,4,2,2,4,3,1,0,0,3,2,0,3,1,1,3,0,3,0,0,0,1,2,1,3,1,1,2}));
//    }
////    public static long sumAndMultiply(int n) {
////        long x =0;
////        int sum =0 ;
////        int mul =1;
////        while(n>0){
////            int div = n%10;
////            n/=10;
////            if(div==0)continue;
////            x=x+ (long) div *mul;
////            mul*=10;
////            sum+=div;
////        }
////        return (long)sum*x;
////
////    }
//
////    public static int maxBalancedSubarray(int[] nums) {
////        int n = nums.length;
////        int[] arr = new int[n];
////        int[] oe = new int[n];
////
////        arr[0] = nums[0];
////        if(nums[0]%2==0)oe[0]=1;
////        else oe[0]=-1;
////        for (int i = 1; i <n; i++) {
////          arr[i] = nums[i]^arr[i-1];
////          if(nums[i]%2==0)oe[i]=oe[i-1]+1;
////          else oe[i]=oe[i-1]-1;
////        }
////        int ans=0;
////        Map<List<Integer>,Integer> obj = new HashMap<>();
////        for (int i = 0; i < n; i++){
////            if(arr[i]==0 && oe[i]==0){
////                ans =Math.max(ans,i+1);
////            }
////           int oo =obj.getOrDefault(Arrays.asList(arr[i],oe[i]),-1);
////            System.out.println(oo);
////          if(oo == -1) {
////              obj.put(Arrays.asList(arr[i],oe[i]),i);
////          }
////          else {
////              ans = Math.max(ans, i - oo);
////          }
////        }return ans;
////    }
//
//
//    public static int[] sumAndMultiply(String s, int[][] queries) {
//        int n = s.length();
//       String[] prefix =new String[n+1];
//        int[] sum = new int[n+1];
//        long f =(long) (Math.pow(10,9) + 7);
//        prefix[0]="";
//        for (int i = 0; i < n; i++) {
//            String ss = ((s.charAt(i) == '0') ? "" : "" + s.charAt(i));
//            prefix[i + 1] = prefix[i] + ss;
//            if(!prefix[i+1].isEmpty() && Long.parseLong(prefix[i+1])>f)
//            {  Long j = (Long.parseLong(prefix[i+1])%f);
//                prefix[i+1] = j.toString();
//                int su =0;
//                for(int k =0 ; k<prefix[i+1].length(); k++){
//                    su+=prefix[i+1].charAt(k)-48;
//                }
//                sum[i+1]+=(int) (su%f);
//
//            sum[i + 1] += (int) ((sum[i] + s.charAt(i) - 48) % f);
//
//        }
//        int[] ans = new int[queries.length];
//        for (int i = 0; i < queries.length; i++) {
//            String o = prefix[queries[i][1]+1].substring(prefix[queries[i][0]].length());
//         if(o.isEmpty())o="0";
//           long a =(Long.parseLong(o)%f);
//          int so =(sum[queries[i][1]+1]-sum[queries[i][0]])%(int)f;
//          ans[i] = (int)((a*so)%f);
//        }
//        return ans;
//    }
//}
