package Codecheff;

import java.util.Scanner;

public class New {
    public static void main (String[] args) throws java.lang.Exception
    {
        // your code goes here
        Scanner sc= new Scanner(System.in);
        int test = sc.nextInt();
        while(test-->0){
            int  N = sc.nextInt();
            int[] A= new int[N];
            for(int i=0 ; i<N ; i++)
            {A[i] = sc.nextInt();}

            if(N>3){
                boolean seeo2 =false;
                boolean seee2 = false;
                boolean seeo1 =false;
                boolean seee1 = false;
                boolean ans = false;
                for(int i=0 ; i<N ; i++){

                    if(A[i]==2){
                        if((i&1)==0){
                            seee2=true;
                        }
                        else {
                            seeo2=true;
                        }
                    }
                    else{
                        if((i&1)==0){
                            seee1=true;
                        }
                        else {
                            seeo1=true;
                        }
                    }
                }
                if((seee2 && !seee1) ||( seeo2 && !seeo1)) System.out.println("YES");
                else System.out.println("NO");
            }

        }
    }
}
