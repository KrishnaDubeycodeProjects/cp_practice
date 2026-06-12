package CSES;
import java.util.*;
import java.lang.*;
class Codecheff
{
    public static void main (String[] args) throws java.lang.Exception
    {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-->0){
            int n = sc.nextInt();
            int[] A = new int[n];
            for(int i=0 ; i<n ; i++){
                A[i] = sc.nextInt();
            }
            Arrays.sort(A);
            int min = Integer.MAX_VALUE;
            int ans = A[n-1]-A[0];
            for(int i = 0 ; i<n-1; i++){
                int p =A[i];
                int diff = A[n-1]-p;
                while(Math.abs(p-A[n-1])<=diff  && Math.abs(min(A,false)-min(A,true))<=ans ){
                    diff = Math.abs(p-A[n-1]);
                    ans = Math.min(ans,min(A,false)-min(A,true));
                    A[i]*=2;
                }
                A[i]/=2;
            }
            Arrays.sort(A);
            System.out.println(A[n-1]-A[0]);

        }

    }
    public static int min(int[]arr,boolean t){
        if(t)
        {int min = Integer.MAX_VALUE;
            for(int i:arr)min=  Math.min(i,min);
            return min;
        }else{
            int min = Integer.MIN_VALUE;
            for(int i:arr)min=  Math.max(i,min);
        return min;
        }
    }
}
