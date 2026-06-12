

package Codeforc;
import java.util.*;
import java.lang.*;
import java.io.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0){
            long a=sc.nextLong();
            int n=sc.nextInt();
            long[] d=new long[n];
            for(int i=0;i<n;i++){
                d[i]=sc.nextLong();
            }
            long x=a;
            int dig=1;
            while(x>9){
                x=x/10l;
                dig++;
            }
            long[] arr1=new long[(int)Math.pow(2,(dig-1))];
            long[] arr2=new long[(int)Math.pow(2,(dig))];
            long[] arr3=new long[(int)Math.pow(2,(dig+1))];
            if(dig==1){
                long[] arr=new long[6];
                arr[0]=d[0];
                arr[1]=d[1];
                arr[2]=d[0]*10+d[0];
                arr[3]=d[0]*10+d[1];
                arr[4]=d[1]*10+d[0];
                arr[5]=d[1]*10+d[1];
                long ans=10000;
                for(int i=0;i<arr.length;i++){
                    ans=Math.min(Math.abs(a-arr[i]),ans);
                }
                System.out.println(ans);
            }
            else{
                for(int i=0;i<arr1.length;i++){
                    StringBuilder s=new StringBuilder();
                    for(int j=0;j<dig-1;j++){
                        if((i & (1<<j))== (1<<j)){
                            s.append(d[0]);
                        }
                        else{
                            s.append(d[1]);
                        }
                    }
                    arr1[i]=Long.parseLong(s.toString());
                }
                for(int i=0;i<arr2.length;i++){
                    StringBuilder s=new StringBuilder();
                    for(int j=0;j<dig;j++){
                        if((i & (1<<j))== (1<<j)){
                            s.append(d[0]);
                        }
                        else{
                            s.append(d[1]);
                        }
                    }
                    arr2[i]=Long.parseLong(s.toString());
                }
                for(int i=0;i<arr3.length;i++){
                    StringBuilder s=new StringBuilder();
                    for(int j=0;j<dig+1;j++){
                        if((i & (1<<j))== (1<<j)){
                            s.append(d[0]);
                        }
                        else{
                            s.append(d[1]);
                        }
                    }
                    arr3[i]=Long.parseLong(s.toString());
                }
                long min=Integer.MAX_VALUE;
                for(int i=0;i<arr1.length;i++){
                    min=Math.min(Math.abs(a-arr1[i]),min);
                }
                for(int i=0;i<arr2.length;i++){
                    min=Math.min(Math.abs(a-arr2[i]),min);
                }
                for(int i=0;i<arr3.length;i++){
                    min=Math.min(Math.abs(a-arr3[i]),min);
                }
                System.out.println(min);
            }
        }
    }
}