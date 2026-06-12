package Codeforc;

import java.util.*;

class Solution {

    //    static class P implements Comparable<P>{
//        int data;
//        int index;
//        P(int data,int index){
//            this.data=  data;
//            this.index= index;
//        }
//        public int compareTo(P other) {
//            return Integer.compare(this.data, other.data);
//        }
//    }
//    public int kthSmallest(int[][] matrix, int k) {
//        PriorityQueue<P> o = new PriorityQueue<>();
//        int[] arr = new int[matrix.length];
//        for(int i= 0 ;i<arr.length ; i++){
//            P obj = new P(matrix[i][arr[i]],i);
//            o.offer(obj);
//        }
//        int data =0;
//        while(k-->0){
//            P obj = o.poll();
//            data = obj.data;
//            arr[obj.index] +=1;
//            if(arr[obj.index]<arr.length){
//                obj.data = matrix[obj.index][arr[obj.index]];
//                o.offer(obj);
//            }
//        }
//        return data;
//    }
//
    public static void main(String[] args) {
        Solution o = new Solution();
        System.out.println(o.specialNodes(4,new int[][]{{0,1},{0,2},{1,3}},2,1,3));
    }

    //        public static  int findKthNumber(int m, int n, int k) {
//            // so just find out the the index for the kth range
//            // take a longer one and then just apply binary search on it take out
//
//            int start= 1;
//            int end =m*n;
//            int ans =0;
//            while(start<=end){
//                int tar= (start+end)>>1;
//                int small = 0;
//                for(int i = 1 ; i<=m  ;i++){
//                    small+=validate(1,i,n,tar);
//                }
//                if(small>=k){
//                    ans = tar;
//                    end = tar-1;
//                }
//                else start=tar+1;
//            }
//            return ans;
//        }
//        public static int validate(int i , int store ,int n ,int tar){
//            int an = 0;
//
//            while(i<=n){
//                int mid = (i+n)>>1;
//                int val = store*mid;
//                if(val<=tar){
//                    an=mid;
//                    i = mid+1;
//                }else n=mid-1;
//            }
//            return an;
//
//
//    }
    public int specialNodes(int n, int[][] edges, int x, int y, int z) {
        Map<Integer, List<Integer>> obj = new HashMap<>();
        int[][] dist = new int[n][n];
        for (int[] i : edges) {
            List<Integer> o = obj.getOrDefault(i[0], new ArrayList<>());
            List<Integer> op = obj.getOrDefault(i[1], new ArrayList<>());
            o.add(i[1]);
            op.add(i[0]);
            obj.put(i[0], o);
            obj.put(i[1], op);
            dist[i[0]][i[1]] = 1;
            dist[i[1]][i[0]] = 1;
        }
        int cal = 0;
        for (int i = 0; i < n; i++) {
            boolean[] a = new boolean[n];
            Arrays.fill(a, false);
            int disx = 0;
            if (dist[i][x] == 0) {
                disx = dfs(obj, i, x, a, 0, dist);
                dist[i][x] = disx;
            }
            else disx = dist[i][x];
            Arrays.fill(a, false);
            int disy = 0;
            if (dist[i][y] == 0) {
                disy = dfs(obj, i, y, a, 0, dist);
                dist[i][y] = disy;
            }
            else disy = dist[i][y];
            Arrays.fill(a, false);
            int disz =0;
            if (dist[i][z] == 0) {
                disz = dfs(obj, i, z, a, 0, dist);
                dist[i][z] = disz;
            }
            else disz = dist[i][z];
            int ddx = disx * disx;
            int ddy = disy * disy;
            int ddz = disz * disz;
            if (ddx + ddy == ddz || ddz + ddy == ddx || ddx + ddz == ddy) cal++;
        }
        return cal;
    }
    int dfs(Map<Integer, List<Integer>> obj, int src, int dest, boolean[] a, int count, int[][] dist) {
        if (src == dest) return count;
        if (a[src]) return 0;
        if (dist[src][dest] != 0) return dist[src][dest]+count;
        a[src] = true;
        int ff = Integer.MAX_VALUE;
        for (int i : obj.get(src)) {
            if (!a[i]) {
                int jp = dfs(obj, i, dest, a, count + 1, dist);
              if(jp!=0)ff =Math.min(ff,jp);
            }
        }
        return ff;
    }
}
