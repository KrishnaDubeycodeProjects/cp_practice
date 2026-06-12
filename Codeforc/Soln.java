package Codeforc;
import java.util.*;
import java.lang.*;


public class Soln {
    //    public static void main (String[] args) throws java.lang.Exception
//    {
//        // your code goes here
//
//        Scanner sc = new Scanner(System.in);
//        int t = sc.nextInt();
//        while(t-->0){
//            long l = sc.nextLong();
//            long w = sc.nextLong();
//            long r = sc.nextLong();
//            long g= sc.nextLong();
//            long b= sc.nextLong();
//            long mmm = (l>w)?l:w;
//            long mmmm = (l<=w)?l:w;
//            PriorityQueue<Long> obj = new PriorityQueue<>(Collections.reverseOrder());
//            obj.add(r);
//            obj.add(g); obj.add(b);
//            long ans =0;
//            int k =2;
//            while(k-->0)
//            {   long max = mmm;
//                while(max>0){
//                    Long m = obj.poll();
//                    if(m>=max){
//                        obj.add(m-max);
//                        ans++;
//                        break;
//                    }
//                    else{
//                        max-=m;
//                        ans++;
//                    }
//                }
//            }
//            k=2;
//            while(k-->0)
//            {   long min=mmmm;
//                while(min>0){
//                    Long m = obj.poll();
//                    if(m>=min){
//                        obj.add(m-min);
//                        ans++;
//                        break;
//                    }
//                    else{
//                        min-=m;
//                        ans++;
//                    }
//                }
//            }
//            PriorityQueue<Long> obj2 = new PriorityQueue<>();
//            obj2.add(r);
//            obj2.add(g); obj2.add(b);
//           k =2;
//           long ml = ans;
//           ans=0;
//           String s ="e";
//            while(k-->0)
//            {   long max = mmm;
//                while(max>0){
//                    Long m = obj2.poll();
//                    if(m>=max){
//                        obj2.add(m-max);
//                        ans++;
//                        break;
//                    }
//                    else{
//                        max-=m;
//                        ans++;
//                    }
//                }
//            }
//            k=2;
//            while(k-->0)
//            {   long min=mmmm;
//                while(min>0){
//                    Long m = obj2.poll();
//                    if(m>=min){
//                        obj2.add(m-min);
//                        ans++;
//                        break;
//                    }
//                    else{
//                        min-=m;
//                        ans++;
//                    }
//                }
//            }
//            System.out.println(Math.min(ml,ans));
//        }
//    }
//        public static String lexSmallestAfterDeletion(String s) {
//            int[] a=  new int[26];
//            int l = s.length();
//            boolean[] p = new boolean[l];
//            StringBuilder pl = new StringBuilder();
//            for(int i =0 ;i<l ;i++){
//                a[s.charAt(i)-'a']++;
//            }
//            List<Integer> ll = new ArrayList<>();
//            ll.addFirst(0);
//            for(int i =1 ; i<l; i++){
//                while(!ll.isEmpty() && s.charAt(ll.getLast())>s.charAt(i) && a[s.charAt(ll.getLast())-'a']>1  ){
//                    a[s.charAt(ll.getLast()) - 'a']--;
//                    p[ll.getLast()] = true;
//                    ll.removeLast();
//                }
//                ll.addLast(i);
//            }
//            for(int i=l-1; i>=0 ;i--){
//                if(a[s.charAt(i)-'a']>1){
//                    p[i]=true;
//                    a[s.charAt(i)-'a']--;
//                }
//                else if(!p[i] && a[s.charAt(i)-'a']==1)break;
//            }
//            for(int i = 0;i<l ;i++){
//                if(!p[i])pl.append(s.charAt(i));
//            }
//            return pl.toString();
//        }
//    }

//    public static int maxCapacity(int[] costs, int[] capacity, int budget) {
//        int[] cp = new int[budget];
//        int[] prefix= new int[budget];
//        Map<Integer,List<Integer>> p = new HashMap<>();
//        for(int i=0 ; i<costs.length ; i++){
//            if(costs[i]<cp.length) {
//                cp[costs[i]] = Math.max(cp[costs[i]], capacity[i]);
//                List<Integer> l =  p.getOrDefault(costs[i], new ArrayList<>());
//                l.add(capacity[i]);
//                p.put(costs[i],l);
//            }
//        }
//        for(int i =1; i<prefix.length ; i++){
//            if(i==1)prefix[1]=cp[i];
//            else {
//                prefix[i]=Math.max(prefix[i-1],cp[i]);
//            }
//        }
//        int max =0;
//        for(int i =0 ; i<budget;i++) {
//            if(i>budget-i-1)    max = Math.max(max,prefix[budget-i-1]+cp[i]);
//            else if(i>0)max =Math.max(max,prefix[i-1]+cp[i]);
//        }
//        for (int i : p.keySet()) {
//            List<Integer> l=p.get(i);
//            if(i*2<budget && l.size()>1){
//                int max1 =0;
//                int max2 =0;
//                for(int j:l){
//                    if(max1<j){
//                        max2 = max1;
//                        max1 = j;
//                    }else if(max2<j){
//                        max2=j;
//                    }
//                }
//                max = Math.max(max,max2+max1);
//            }
//        }
//        StringBuilder po = new StringBuilder();
//
//        return max;
//    }

//    public static double findMedianSortedArrays(int[] arr, int[] brr) {
//
//        if (arr.length > brr.length) return findMedianSortedArrays(brr, arr);
//        int l1 = arr.length;
//        int l2 = brr.length;
//
//       int mid = (l1+l2)/2;
//       if((l1+l2)%2==0){
//         return (ff(arr,brr,mid)+ff(arr,brr,mid+1))/2.0;
//       }
//       return ff(arr,brr,mid+1
//       );
//    }
//
//    public static int ff(int[] arr, int[] brr, int req) {
//
//        int l1 = arr.length;
//        int l2 = brr.length;
//        int start = 0;
//        int last = l1 - 1;
//        while (start <= last) {
//            int mid = (last - start) / 2 + start;   // index of arr
//            int reg = req - (mid + 1) - 1;   // index of brr
//
//            int midg = 0;
//            int regg = 0;
//            if (mid == l1 - 1) midg = Integer.MAX_VALUE;
//            else midg = arr[mid + 1];
//            if (reg >= l2 - 1) regg = Integer.MAX_VALUE;
//            else regg = brr[reg + 1];
//            int regv = 0;
//            int midv = arr[mid];
//            if (reg >= 0 && reg <= l2 - 1) regv = brr[reg];
//            else  if (reg == -1) regv = Integer.MIN_VALUE;
//            else regv = Integer.MAX_VALUE;
//            if (regv < midv) {
//                if (midv <= regg) return midv;
//                else last = mid - 1;
//            } else if (regv > midv) {
//                if (regv <= midg) return regv;
//                else start = mid + 1;
//            } else return midv;
//        }
//        return brr[req - 1-l1];
//
//    }

    public static void main(String[] args) {

//        System.out.println(findMedianSortedArrays(new int[]{1, 3}, new int[]{2}));
    }

}

