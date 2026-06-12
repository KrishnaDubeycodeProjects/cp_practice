package Codecheff;
import java.util.*;
        import java.lang.*;

//c
//lass Main
//{
//        public static void main (String[] args) throws java.lang.Exception
//        {
//            // your code goes here
//            Scanner sc = new Scanner(System.in);
//            int test = sc.nextInt();
//            while(test>0){
//                int len = sc.nextInt();
//                int[] A =new int[len];
//                int[] B =new int[len];
//
//                for(int i =0 ;i<len; i++) A[i] = sc.nextInt();
//                for(int i =0 ;i<len; i++) B[i] = sc.nextInt();
//                for(int i =0 ;i<len; i++){
//                    if(A[i]<B[i]){
//                        int swap = B[i];
//                        B[i] = A[i];
//                        A[i] = swap;
//                    }
//                }
//                int n = count(A);
//                int m = count(B);
//                System.out.println(Math.max(n,m));
//                test--;
//            }
//        }
//        static int count(int[]A){
//            int i =0;
//            while(i<A.length){
//                if(A[i]!=i && A[i]<A.length){
//                    int swap = A[A[i]];
//                    A[A[i]] = A[i];
//                    A[i] = swap;
//                }
//                if(A[i]==i || A[A[i]]==A[i]|| A[i]>=A.length ){
//                    i++;
//                }
//            }
//            for(int in =0 ; in<A.length ; in++){
//                if(A[in]!=in){
//                    return in;
//                }
//            }
//            return -1;
//        }
//    }


class Main {
//    public static void main (String[] args) throws java.lang.Exception
//    {
//        // your code goes here
//        Scanner sc =new Scanner(System.in);
//        int test = sc.nextInt();
//        while(test>0){
//            int N= sc.nextInt();
//            int[]A = new int[N];
//            for (int i = 0; i < A.length; i++) {
//                A[i] = sc.nextInt();
//            }
//
//            int max = Integer.MAX_VALUE;
//
//
//            for(int i =0 ;i<N-1 ; i++){
//                int sum = A[i]+(A[i+1]/2);
//                if(sum<max)max =sum;
//            }
//            Arrays.sort(A);
//            for(int i =0 ;i<N-1 ; i++){
//                if(max>A[i]+A[i+1]){
//                    max = A[i]+A[i+1];
//                }
//            }
//            System.out.println(max);
//            test--;
//        }
//public static void main (String[] args) throws java.lang.Exception
//{
//    // your code goes here
//    Scanner sc =new Scanner(System.in);
//
//int test = sc.nextInt();
//
//    while(test>0){
//        int A1= sc.nextInt();
//        int B1= sc.nextInt();
//        int A2= sc.nextInt();
//        int B2= sc.nextInt();
//        int m = A1-A2;
//        int n= B1-B2;
//        m =(m<0)?-m:m;
//        n =(n<0)?-n:n;
//        if(m==n){
//            System.out.println("Yes");
//        }
//        else{
//            if(A1>A2 && B1>B2 || A1<A2 && B1<B2){
//                System.out.println("No");
//            }
//            else{
//                if(m*5==n) System.out.println("Yes");
//                else System.out.println("No");
//            }
//
//        }
//        test--;
//    }

//    public static void main(String[] args) throws java.lang.Exception {
//        // your code goes here
//        //N =4 A=0100 , 0100 S1={4} and s2={6}
//        // 1100 s1 = 4 and s2 = 2,6
//        // 1101 s1 = 0 and s2= 5,6,4
//        // 1111 s1 = 0 s2 = 4,5,6,7
//        // 0101 s1 = 0 and s2 = 4,6
//        // s1 kam hoga <=N and s2 badhega
//        //  toh hear s1 ko badhana hai and s2 ko kam
//        // karna therefore nahi hoga kuch
//        // N= 5 and A = 01011 S1 = 1,1 and S2 = 7,5,5
//        // 11010 s1 = 1,5 and s2= 5,6,5
//        //N = 1 s1 = 1,1 and s2 = 1
//        //N=2 s1 = 1,2 and s2= 2,3,6
//        // N=3 s1 = 3 and s2 = 3
//        // N=4 1 agar 3 pe 0 toh 2 and 3 kaam hojayega
//        // 3-1,2,3 5-4,5 7=7 can for work for all 9-8,9 11// -10,11
//        Scanner sc = new Scanner(System.in);
//        int test = sc.nextInt();
//        while (test-- > 0) {
//            int X = sc.nextInt();
//            String n = sc.next();
//            System.out.println(fun(n, X));
//
//        }
//
//    }

//    static int fun(String n, int X) {
//        if (n.length() == 1 || n.length() == 2) {
//            return 0;
//        }
//        if (Sqrt(n.length())) {
//            return -1;
//        }
//        // for 1
//        int i = 1;
//        int count = 0;
//        while (i < n.length()) {
//            if (n.charAt(i - 1) == '0') {
//                count++;
//            }
//            i *= 2;
//        }
//        i = 3;
//        while (i < n.length()+1) {
//            if (n.charAt(i - 1) == '1') {
//                count++;
//            }
//            i += 2;
//        }
//        if (i - 1 == n.length()) {
//            if (n.charAt(i - 2) == '1') {
//                count++;
//            }
//
//        }
//        return count;
//    }
//
//    static boolean Sqrt(int n) {
//        if (n == 2) {
//            return true;
//        }
//        return n % 2 == 0 && Sqrt(n / 2);
//    }
public static void main (String[] args) throws java.lang.Exception
{
    // your code goes here
    Scanner sc= new Scanner(System.in);
    int test = sc.nextInt();
    while(test-->0){
        int n = sc.nextInt();
        int[] A= new int[n];
        int[] B = new int[n];
        for(int i =0 ; i<n ; i++)A[i] = sc.nextInt();
        for(int i =0 ; i<n ; i++)B[i] = sc.nextInt();
        int ans1 = 0;
        int ans2=0;
        boolean[] first1 = new boolean[n+1];
        boolean[] first2 = new boolean[n+2];
        for(int i =0 ; i<n ; i++){
            first1[A[i]] = true;
        }
        for(int i =0 ; i<n ; i++){
            first2[B[i]] = true;
        }
        for(int i =0 ;i<first1.length ; i++){
            if(!first1[i]){
                ans1 = i;
                break;
            }
        }
        int[] count1 = new int[n+1];
        int[] count2 = new int[n+2];
        for(int i=0 ; i<n ; i++){
            count1[A[i]]++;
            count2[B[i]]++;
        }

        for(int i =0 ;i<first1.length ; i++){
            if(!first2[i]){
                ans2 =i;
                break;
            }
        }
        if(ans1==ans2){

            for(int i =0 ; i<n ; i++){
                if(A[i]!=B[i] &&( count1[A[i]]==1  && count2[B[i]]==1))
                {  ans1 = Math.min(ans1,Math.max(A[i],B[i]));}
            }
            System.out.println(ans1);

        }

        else{
            boolean f = ans1 > ans2;
            for(int i=0 ; i<n ; i++){
                count1[A[i]]++;
                count2[B[i]]++;
            }
            for(int i=0 ; i<n ; i++){
                if(A[i]!=B[i] && B[i]<ans2 && A[i]>ans1 && A[i]!=ans2 && B[i]!=ans1 && count2[B[i]]==1  && !f ){
                    ans2=B[i];
                }
                if(A[i]!=B[i] && B[i]<ans2 && A[i]>ans1 && A[i]!=ans2 && B[i]!=ans1 && count1[A[i]]==1  && f ){
                    ans1=A[i];
                }
            }
            if(f){
                System.out.println(ans1);
            }

            else{
                System.out.println(ans2);
            }


        }

    }

}
}





