package Leetcode;

public class BitManipulation {
    public static void main(String[] args) {
        System.out.println(divide(-40,-2));
    }
//    public static int divide(int dividend, int divisor) {
//        int minus= -1;
//        long result=0;
//        if((dividend<0 && divisor <0)||( dividend>0 && divisor >0))minus*=-1;
//        if(dividend==Integer.MIN_VALUE && minus==1 )dividend+=1;
//        if(divisor==Integer.MIN_VALUE && minus==1)divisor+=1;
//      long  dividen=Math.abs(dividend);
//      long  diviso = Math.abs(divisor);
//        if(dividen<diviso)return (int)result;
//        while(dividen>=diviso){
//            int k=1;
//           long ans=diviso;
//            while(dividen>=ans<<1){
//                ans<<=1;
//                k<<=1;
//            }
//            dividen-=ans;
//            result +=k;
//        }
//        return (int)result*minus;
//    }

    static long divide(long dn,long div){
       dn=(dn<0)?-dn:dn;
       div = (div<0)?-div:div;
        long div_copy = div;
       long ans =0;

       while(dn!=0){
          long dn_cop = dn;
          long o =1;
           while(dn_cop>=div){
               o<<=1;
               div<<=1;
           }
           div>>=1;
           dn-= div;
        div= div_copy;
          ans +=o>>1;
       }
       return ans;
    }
}
