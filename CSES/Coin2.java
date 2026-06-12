package CSES;

import java.util.Arrays;
import java.util.Scanner;

public class Coin2 {
//    public static void main(String[] args) {
//        Scanner sc =new Scanner(System.in);
//        int n = sc.nextInt();
//        int t = sc.nextInt();
//        int[] c= new int[n];
//        for (int i = 0; i < n; i++) {
//            c[i] = sc.nextInt();
//        }
//        long[][] arr = new long[n][t];
//        for (long[] i :arr) {
//            Arrays.fill(i,-1);
//        }
//        for (int j = 0; j < n; j++) {
//            for (int i = c[j]; i <= t; i++) {
//                fun(n,i,c,arr,j);
//            }
//        }
//        System.out.println(arr[0][t-1]);
//}
//    public static long fun(int n , int t ,int[] c ,long[][] arr,int i){
//        if(t==0)return 1;
//        if(t<0)return 0;
//        if(arr[i][t-1]!=-1)return arr[i][t-1];
//        long g  =0;
//        for (int j = i; j < n; j++) {
//           g+= fun(n,t-c[j],c,arr,j);
//        }
//        g%=1000000007;
//        arr[i][t-1]=g;
//        return arr[i][t-1];
//    }

















//    public static void main(String[] args) {
//        Scanner sc =new Scanner(System.in);
//        int n = sc.nextInt();
//        int t = sc.nextInt();
//        int[] c= new int[n];
//        for (int i = 0; i < n; i++) {
//            c[i] = sc.nextInt();
//        }
//        long[] arr = new long[t+1];
//            arr[0]=1;
//        for (int i = n-1; i >=0; i--) {
//            for (int j = c[i]; j <=t; j++) {
//              arr[j] = (arr[j]+arr[j-c[i]])%1000000007;
//            }
//        }
//        System.out.println(arr[t]);
//    }



//    public static void main(String[] args) {
//        Scanner sc =new Scanner(System.in);
//        int n = sc.nextInt();
//        int x = sc.nextInt();
//        int[] h = new int[n];
//        int[] s = new int[n];
//        for (int i = 0; i < n; i++) {
//            h[i]  = sc.nextInt();
//        }
//        for (int i = 0; i < n; i++) {
//            s[i]  = sc.nextInt();
//        }
//        long[] max = new long[x];
//        for (int i = 0; i <n; i++) {
//            for (int j = x-1-h[i]; j >=0 ; j--) {
//               int score = j+h[i];
//            if(score<max.length && max[j]!=0)   max[score] = Math.max(max[score],max[j]+s[i]);
//            }
//            if(h[i]-1<max.length)max[h[i]-1]=Math.max(max[h[i]-1],s[i]);
//        }
//        long ma = 0;
//        for (long i :max) {
//            ma = Math.max(i,ma);
//        }
//        System.out.println(ma);
//    }


//    public static void main(String[] args) {
//        Scanner sc =new Scanner(System.in);
//        int n = sc.nextInt();
//        int count =0;
//        while(n!=0){
//            int nc = n;
//            int max =0;
//            while(nc>0){
//                int d = nc%10;
//                nc/=10;
//                max = Math.max(max,d);
//            }
//            n-=max;
//            count++;
//        }
//        System.out.println(count);
//    }



    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        int n = sc.nextInt();
        int[] pp = new int[n];
        int m = sc.nextInt();
        for (int i = 0; i <n ; i++) {
            pp[i] = sc.nextInt();
        }
        long[][] dp = new long[n][m];
        long ans =0;

        if(pp[n-1]==0){
            for (int i = 0; i <m ; i++) {
                dp[n-1][i]=1;
            }
        }else dp[n-1][pp[n-1]-1]=1;
        for (int i = n-2; i >=0 ; i--) {
          if(pp[i]==0){
              for (int j = 0; j < m; j++) {
                  long cur =0;
                  for (int k = j-1; k <=j+1; k++) {
                      if(k>=0 && k<=m-1)cur= (cur+dp[i+1][k])%1000000007;
                  }
                  dp[i][j] = cur;
              }
          }
          else {
              long cur = 0;
              for (int k = pp[i] - 2; k <= pp[i]; k++) {
                  if (k >= 0 && k <= m - 1) cur= (cur+dp[i+1][k])%1000000007;
              }
              dp[i][pp[i] - 1] = cur;
          }
        }
        for (int i = 0; i < m; i++) {
           ans=(ans+dp[0][i])%1000000007;
        }
        System.out.println(ans);
    }
//    public static long m(int n , int i , int prev, int[] arr , int m ,long[][] dp){
//        if(i==n || arr[i]!=0){
//            if(i==n || Math.abs(prev-arr[i])<=1) return 1;
//            return 0;
//        }
//        long ans =0;
//        for(int bk = prev-1 ; bk<=prev+1 ; bk++){
//            if(bk>=1 && bk<=m){
//                if(dp[i][bk-1]!=-1)ans+=dp[i][bk-1];
//               else {
//                  dp[i][bk-1]=  (m(n, i + 1, bk, arr, m, dp))%1000000007;
//                  ans+=dp[i][bk-1];
//                }
//            }
//        }
//        return ans;
//    }































}
