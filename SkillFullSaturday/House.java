package SkillFullSaturday;

import java.util.*;

public class House {

    public static void main(String[] args) {
        Solution  p= new Solution();
        System.out.println(p.permute(new int[]{0,1}));
    }
//        public static int specialNodes(int n, int[][] edges, int x, int y, int z) {
//            Map<Integer, List<Integer>> obj = new HashMap<>();
//            Map<Integer, int[]> oj = new HashMap<>();
//            for (int[] i : edges) {
//                List<Integer> o = obj.getOrDefault(i[0], new ArrayList<>());
//                List<Integer> op = obj.getOrDefault(i[1], new ArrayList<>());
//                o.add(i[1]);
//                op.add(i[0]);
//                obj.put(i[0], o);
//                obj.put(i[1], op);
//            }
//            boolean[] ok  = new boolean[n];
//            method(oj,obj,ok,0,x);
//            Arrays.fill(ok,false);
//            method(oj,obj,ok,1,y);
//            Arrays.fill(ok,false);
//            method(oj,obj,ok,2,z);
//
//            int cal = 0;
//
//            for(int i = 0;i<n ; i++){
//                int[] p = oj.get(i)
//                        ;
//                int a= p[0];
//                int b = p[1];
//                int c = p[2];
//                int sqa= (int)Math.pow(a,2);
//                int sqb=(int) Math.pow(b,2);
//                int sqc=(int) Math.pow(c,2);
//                if(sqa+sqb==sqc||sqc+sqb==sqa||sqa+sqc==sqb)cal++;
//            }
//            return cal;
//        }
//    static    void method(Map<Integer, int[]> oj , Map<Integer, List<Integer>> obj , boolean[] ok , int index , int src){
//
//            Queue<Integer> o = new ArrayDeque<>();
//            o.offer(src);
//            while(!o.isEmpty()){
//                int  i = o.poll();
//                for(int j : obj.get(i)){
//                    if(ok[j])continue;
//                    int[] p = oj.getOrDefault(j,new int[3]);
//                    if(i == src) p[index] = 1;
//                    else{
//                        p[index] = oj.get(i)[index]+1;
//
//                    }
//                    oj.put(j,p);
//                    o.offer(j);
//                }
//                ok[i] = true;
//            }
//        }
    static
class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<Integer> p = new ArrayList<>();
        for(int i :nums)p.add(i);
        return f(new ArrayList<>(),p);
    }
    public List<List<Integer>> f(List<Integer> o,List<Integer> m){
        if(m.isEmpty()){
            List<List<Integer>> obj  = new ArrayList<>();
            obj.add(o);
            return obj;}
        List<List<Integer>> obj = new ArrayList<>();
        for(int i:m){
            List<Integer> op = new ArrayList<>(m);
            op.remove(Integer.valueOf(i));
            List<Integer> ol = new ArrayList<>(o);
            ol.addLast(Integer.valueOf(i));
            obj.addAll(f(ol,op));
        }
        return obj;
    }

}
//   static class Solution {
//
//        public static long nthSmallest(long n, int k) {
//            long ans  = 0;
//            long range = 0;
//            long place = k-1;
//            long placesp = k-1;
//            if(k == 1){
//                return (long)1<<(n-1);
//            }
//            while(k>0){
//                long store = (long)1<<(k-1);
//                range++;
//                long p = fact(place,placesp);
//                while(range<n){
//                    store<<=1;
//                    List<Integer> o =new ArrayList<>();
//
//                    placesp++;
//                    p*=placesp;
//                    p/=(placesp-place);
//                    if(range+p>=n){
//                        break;
//                    }
//                    range +=p;
//                }
//                place--;
//                placesp= place;
//                ans=ans|store;
//                k--;
//            }
//            return ans;
//        }
//        public static long fact(long r ,long n){
//            if(n/2<r){
//                r = n-r;
//            }
//            long mul = 1;
//            for(long i = n ; i>n-r ; i--){
//                mul*=i;
//            }
//            long mulr = 1;
//            for(long i = r ; i>=1 ; i--){
//                mulr*=i;
//            }
//            return mul/mulr;
//        }
//    }
    }


