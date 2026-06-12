package  Codecheff;
import java.lang.*;
import java.util.Scanner;

class CodeCheff {
    public static void main(String[] args) {


    Scanner sc = new Scanner(System.in);
    int T = sc.nextInt();
        while(T-->0)
    {
        int R = sc.nextInt();
       String s = sc.next();
       int[] A =new int[R];
        for (int i = 1; i <s.length() ; i++) {
         if(s.charAt(i)=='1')A[i-1]=i-1;
        }
        boolean fal = true;
        for (int i = 0; i < A.length; i++) {
            if(A[i]!=0) fal = false;
        }
        if(fal){
            A[R-2] = 2;
        }
        for (int i = 0; i < R; i++) {
            System.out.print(A[i]+" ");
        }
        System.out.println();
    }
}
    }


