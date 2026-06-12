package Leetcode.Contest.P;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Main {
//    public String trimTrailingVowels(String s) {
//
//       List<Character> n = new ArrayList<>();
//        for (char a:s.toCharArray()) {
//            n.addLast(a);
//        }
//        char sp = n.getLast();
//        while(!n.isEmpty() && (sp=='a'||sp=='e'||sp=='i'||sp=='o'||sp=='u')){n.removeLast();if(n.isEmpty())break;sp = n.getLast();}
//            StringBuilder p = new StringBuilder();
//            for (char a:n) {
//                p.append(a);
//            }
//            return p.toString();
//    }
public static void main(String[] args) {
    Main o = new Main();
    System.out.println(o.minimumOR(new int[][]{
            {2,22,7},
            {21,17,8}
    }));
}
    public  int minimumOR(int[][] grid) {
//        boolean[][] po = new boolean[grid.length][grid[0].length];
        Arrays.sort(grid[0]);
        for (int f = 1; f <grid.length ; f++) {
            for (int i = 0; i <grid[0].length ; i++) {
                int ind = find(grid[f-1],grid[f][i]);
                int imin = finid(grid[f-1],grid[f][i]);
                int curr= grid[f][i];
               if(ind!=-1)grid[f][i] = curr|grid[f-1][ind];
                if(imin!=-1 && ind!=-1)grid[f][i] = Math.min(grid[f][i],curr |grid[f-1][imin]);
                else if(imin!=-1)grid[f][i] = curr|grid[f-1][imin];
            }
            Arrays.sort(grid[f]);
        }
        int ans = Integer.MAX_VALUE;
        for (int i = 0; i < grid[0].length; i++) {
            ans = Math.min(grid[grid.length-1][i],ans);
        }
return ans;
    }
    public int find(int[] arr, int tar){
     int s =0;
     int e=  arr.length-1;
     int ans =-1;
     while(s<=e){
         int mid=  (e-s)/2+s;
         if(arr[mid]<=tar){
             ans = mid;
             s=mid+1;
         }
         else e=mid-1;
     }
     return ans;
    }

    public int finid(int[] arr, int tar){
        int s =0;
        int e=  arr.length-1;
        int ans =-1;
        while(s<=e){
            int mid=  (e-s)/2+s;
            if(arr[mid]>=tar){
                ans = mid;
                e = mid-1;
            }
            else   s=mid+1;
        }
        return ans;
    }

}
