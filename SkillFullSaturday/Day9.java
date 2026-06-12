package SkillFullSaturday;

import java.util.*;

public class Day9 {
    public static void main(String[] args) {
//        System.out.println(longestAlternating(new int[]{3,2,1,2,3,2,1}));
//        System.out.println(diffWaysToCompute("2*3-4*5"));
//        System.out.println(maxCoins(new int[]{1,5}));
//        System.out.println(allPossibleFBT(7));
        Day9 n = new Day9();
        System.out.println(n.countSubarrays(new int[]{1,3,2},4));
    }


    /**
     * Definition for a binary tree node.
     * public class TreeNode {
     *     int val;
     *     TreeNode left;
     *     TreeNode right;
     *     TreeNode() {}
     *     TreeNode(int val) { this.val = val; }
     *     TreeNode(int val, TreeNode left, TreeNode right) {
     *         this.val = val;
     *         this.left = left;
     *         this.right = right;
     *     }
     * }
     */
    static class SegmentTree {
        int max;
        int min;
        SegmentTree left;
        SegmentTree right;

        SegmentTree(int max, int min) {
            this.max = max;
            this.min = min;
        }

    }

    SegmentTree n = new SegmentTree(Integer.MIN_VALUE, Integer.MAX_VALUE);

    public void insert(int[] nums) {
        n = insert(nums, n, 0, nums.length - 1);
    }

    public SegmentTree insert(int[] nums, SegmentTree n, int l, int r) {
        if (n == null)
            n = new SegmentTree(Integer.MIN_VALUE, Integer.MAX_VALUE);
        if (l == r) {
            n = new SegmentTree(nums[l], nums[l]);
            return n;
        }
        n.left = insert(nums, n.left, l, l + r >> 1);
        n.right = insert(nums, n.right, (l + r >> 1) + 1, r);
        n.min = Math.min(n.left.min, n.right.min);
        n.max = Math.max(n.right.max, n.left.max);
        return n;
    }

    public int retireve(int[] nums, int l, int r, boolean low) {
        return retireve(n, 0, nums.length - 1, l, r, low);
    }

    public int retireve(SegmentTree n, int cul, int cur, int l, int r, boolean low) {
        if (cul >= l && cur <= r)
            return (low) ? n.min : n.max;
        int left = low ? Integer.MAX_VALUE : Integer.MIN_VALUE;
        int right = low ? Integer.MAX_VALUE : Integer.MIN_VALUE;
        int mid = (cul + cur) >> 1;
        if (mid >= l && cul <= r) {
            left = retireve(n.left, cul, mid, l, r, low);
        }

        if (mid + 1 <= r && cur >= l) {
            right = retireve(n.right, mid + 1, cur, l, r, low);
        }
        int current = (low) ? Math.min(left, right) : Math.max(left, right);
        return current;
    }

    public long countSubarrays(int[] nums, long k) {
        insert(nums);
        int j = nums.length - 1;
        int i = 0;
        long count = 0;
        int minimum = -1;
        while (i <= j) {
            int c = calc(i,j,nums,k);
            count+=(c-i+1);
            i++;
        }
        return count;
    }
    int calc(int i , int j , int[] nums,long k){
        int ans = j;
        int start = i;
        while(i<=j){
            int mid = (j-i)/2+i;
            long max = retireve(nums, start, mid, false);
            long min = retireve(nums, start, mid, true);
            long m = (mid-start+1);
            if((max-min)>k){j=mid-1;continue;}
            else if((max-min)*m<=k){
                ans = mid;
                i=mid+1;
            }else j = mid-1;
        }
        return ans;
    }


//  static  class TreeNode {
//        TreeNode left;
//        TreeNode right;
//        int val;
//
//    }
//        public static List<TreeNode> allPossibleFBT(int n) {
//            TreeNode root = new TreeNode();
//            return obj(root,root,n-1);
//        }
//        public static List<TreeNode> obj(TreeNode root ,TreeNode left, int n){
//            if(n == 0 ){
//                List<TreeNode> o = new ArrayList<>();
//                o.add(root);
//                return o;
//            }
//            left.left = new TreeNode();
//            left.right = new TreeNode();
//            List<TreeNode> o = new ArrayList<>();
//            o.addAll(obj(root,left.left,n-2));
//            o.addAll(obj(root,left.right, n-2));
//            List<TreeNode> l = new ArrayList<>();
//            return o;
//        }

//    public static  int maxCoins(int[] nums) {
//        int[][] nn = new int[nums.length][nums.length];
//        return method(nums,-1,nums.length , nn);
//    }
//    public static int method(int[] nums,int left , int right, int[][] nn){
//        if(left>=nums.length-1 || right<=0 || left>=right)return 0;
//        if(nn[left+1][right-1]!=0)return nn[left+1][right-1];
//        int ans =0;
//        for(int i = left+1 ; i<right; i++){
//            ans = Math.max(ans,(nums[i]*(i-1<0?1:nums[i-1])*(i+1>nums.length-1?1:nums[i+1]))+method(nums,left,i,nn)+method(nums,i,right,nn));
//        }
//        nn[left+1][right-1] = ans;
//        return ans;
//    }
//    public static int longestAlternating(int[] nums) {
//        int ans =1;
//        boolean fix = false;
//        int max = 1;
//        int fi  = 0;
//
//        int[] up = new int[nums.length];
//
//        up[0] =-1;
//        for(int i = 0 ; i<nums.length ; i++){
//            if(i == 0)continue;
//            if(nums[i]>nums[i-1])up[i]=1;
//            else if(nums[i]<nums[i-1])up[i] = 0;
//            else up[i] = up[i-1];
//
//        }
//        List<Integer> obj = new ArrayList<>();
//        obj.add(0);
//        for(int i = 1 ; i<nums.length; i++){
//            if(up[obj.getLast()]!=up[i]){
//                ans++;
//            }
//            else{
//                if(!fix) { fix = true;
//                    fi = ans-1;
//
//                }
//                else{
//                    max = Math.max(ans,max);
//                    ans -=fi;
//                    fi =ans-1;
//                }
//                if(obj.getLast()>1 && up[obj.getLast()-1]!=up[i])ans++;
//            }
//            obj.add(i);
//        }
//        max = Math.max(ans,max);
//        return max;
//
//    }
//
//    public static int[][] matrix(int[][] mat, int m, int n) {
//        int cur = 0;
//        while (m > 0 && n > 0) {
//            for (int i = cur + 1; i < m; i++) {
//                int swap = mat[cur][cur];
//                mat[cur][cur] = mat[cur][i];
//                mat[cur][i] = swap;
//            }
//            for (int i = cur + 1; i < n; i++) {
//                int swap = mat[cur][cur];
//                mat[cur][cur] = mat[i][m - 1];
//                mat[i][m - 1] = swap;
//            }
//            for (int i = m - 2; i >= cur; i--) {
//                int swap = mat[cur][cur];
//                mat[cur][cur] = mat[n - 1][i];
//                mat[n - 1][i] = swap;
//            }
//            for (int i = n - 2; i >= cur; i--) {
//                int swap = mat[cur][cur];
//                mat[cur][cur] = mat[i][cur];
//                mat[i][cur] = swap;
//            }
//            cur++;
//            m--;
//            n--;
//        }
//        return mat;

//    }

    public static  List<Integer> diffWaysToCompute(String expression) {
        return m(expression,Integer.parseInt(expression.charAt(0)+""),2);
    }
    public static List<Integer> m(String e, int ans, int i){
        if(i==e.length()-1) {
            List<Integer> o = new ArrayList<>();
            int cur = Integer.parseInt(e.charAt(i)+"");
            char a = e.charAt(i-1);
            int ansc =ans;
            switch(a){
                case '*'->
                        ans*=cur;
                case '+'->
                        ans+=cur;
                case '-'->
                        ans-=cur;
                case '/'->
                        ans/=cur;
            }
            o.add(ans);
            return o;
        }
        // add
        int cur = Integer.parseInt(e.charAt(i)+"");
        List<Integer> o = new ArrayList<>();

        List<Integer> p = m(e,cur , i+2);
        for(int ok : p)
        {char ap = e.charAt(i-1);
            int cu = ans;
            switch(ap){
                case '*'->
                        cu*=ok;
                case '+'->
                        cu+=ok;
                case '-'->
                        cu-=ok;
                case '/'->
                        cu/=ok;
            }
            o.add(cu);
        }

        char a = e.charAt(i-1);
        switch(a){
            case '*'->
                    ans*=cur;
            case '+'->
                    ans+=cur;
            case '-'->
                    ans-=cur;
            case '/'->
                    ans/=cur;
        }  o.addAll(m(e,ans,i+2));
        return o;
    }
//
//        public static  int maxCoins(int[] nums) {
//            String k ="";
//            for(int i =0 ;i<nums.length; i++)k+=i+"%";
//            Map<String,Integer> obj = new HashMap<>();
//            return method(k,nums,obj);
//        }
//
//        public static int method(String s , int[] nums,Map<String,Integer> obj){
//        if(s.indexOf("%")==s.length()-1)return nums[Integer.parseInt(s.substring(0,s.length()-1))];
//            int ans = 0;
//            if(obj.getOrDefault(s,-1)!=-1)return obj.getOrDefault(s,0);
//            for(int i =0 ; i<s.length() ;i++){
//                int a = (i==0)?1:nums[Integer.parseInt(s.substring(s.lastIndexOf("%",i-2)+1,i-1))];
//                int curr = s.indexOf('%',i);
//                int b = ((s.indexOf("%",i))==s.length()-1)?1:nums[Integer.parseInt(s.substring(curr+1,s.indexOf("%",curr+1)))];
//                String p = "";
//                if(i>0)p = s.substring(0,i);
//                String q = "";
//                if(i<s.length()-1)q =s.substring(curr+1);
//                ans = Math.max(ans,(a*b*nums[Integer.parseInt(s.substring(i,curr))])+method(p+q,nums,obj));
//                i=curr;
//            }
//            obj.put(s,ans);
//            return ans;
//        }

}
