package CSES;

import java.util.Arrays;
import java.util.Scanner;

public class MinimizingCoin {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        int[] dp = new int[m+1];
        int[]arr=  new int[n];
        for (int i = 0; i <n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println(minimizingCoins(dp,arr,0,m,0,0));
    }
  static  int minimizingCoin(int[][] dp,int[] n,int i,int target,int sum, int len){
        if( target == sum)return len;
        if(i == n.length || target<sum)return Integer.MAX_VALUE;
        if(dp[sum][i]!=-1)return dp[sum][i];
        return dp[sum][i]=Math.min(minimizingCoin(dp,n,i,target,sum+n[i],len+1),i+1>=n.length?Integer.MAX_VALUE:minimizingCoin(dp,n,i+1,target,sum,len+1));
    }
    static int minimizingCoins(int[] dp,int[] n,int i,int target,int sum, int len){

        for (int j = 0; j < n.length; j++) {
            for (int k = 1; k <=target ; k++) {
                if(k == n[j])dp[k] =1;
                if(dp[k]!=0&& n[j]+k<dp.length){
                    dp[k+n[j]]=dp[k+n[j]]==0?1+dp[k]:Math.min(dp[k+n[j]],1+dp[k]);
                }
            }
        }
        return dp[target]==0?-1:dp[target];
    }
}
