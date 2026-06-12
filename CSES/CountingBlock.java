package CSES;
import java.util.*;
import java.util.*;
public class CountingBlock {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
           int one= s.nextInt();
           int two = s.nextInt();

           int[][] dp = new int[Math.max(one,two)][Math.max(one,two)];
        for (int i = 0; i < Math.max(one,two); i++) {
            Arrays.fill(dp[i],-1);
        }
        System.out.println(calc(one, two, dp));

    }

    public static int calc(int one, int two,int[][] dp){
        int min = Math.min(one,two);
        int max= Math.max(one,two);
        int calc =Integer.MAX_VALUE;
        if(dp[max-1][min-1]!=-1)return dp[max-1][min-1];
        if(max== min)return dp[max-1][min-1]= 0;
        for(int i =1 ; i<max;i++){
            calc=Math.min(calc,calc(min,max-i,dp)+calc(min,i,dp));
        }
        for (int i = 1; i < min; i++) {
            calc=Math.min(calc,calc(max,min-i,dp)+calc(max,i,dp));
        }
        return dp[max-1][min-1]=calc+1;
    }


    public static int minDistance(String word1, String word2) {
        /*
        Now for 1D approach array iterative approach in this u have to :
                2D approach :- samajh raha hai
                1D approach mein you have to be some careful in which
        */
        int[][] dp = new int[word1.length()+1][word2.length()+1];
        for(int i =0 ; i<word1.length()+1;i++){
            Arrays.fill(dp[i],-1);
        }
        return min(word1,word2,0,0,dp);
    }
    public static int min(String word1,String word2, int i , int j,int[][] dp){
        if(i == word1.length() && j == word2.length())return 0;
        if(i==word1.length())return dp[i][j]=word2.length()-j;
        if(j==word2.length())return dp[i][j]=word1.length()-i;

        int count =Integer.MAX_VALUE;
        if(dp[i][j]!=-1)return dp[i][j];
        count=Math.min(count,1+min(word1,word2,i+1,j,dp));

        count=Math.min(count,1+min(word1,word2,i,j+1,dp));
        if(word1.charAt(i)!=word2.charAt(j)){
            count=Math.min(count,1+min(word1,word2,i+1,j+1,dp));
        }else count=Math.min(count,min(word1,word2,i+1,j+1,dp));

        return dp[i][j]=count;
    }



}

