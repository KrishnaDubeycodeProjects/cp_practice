package Codecheff;

import java.util.ArrayList;

public class Merge2Sorted {
    public static void main(String[] args) {
      int[] arr ={2,4,40};
      int[] brr ={1,2,3,5,6,7,8,9,10};
      int a = 0;
        int ai;
        int start =0;
        int end = brr.length-1;
        int ans =-1;
        int ansi = (arr.length+brr.length)/2;
        int var = -1;
        while(true){
         ai=  BinarySearch(a,arr,brr,start,end);
         if(ai==-1){
             ans++;
             if(ans==ansi){
                 if((arr.length+brr.length)%2==0) System.out.println(var+arr[a]/2.0);
                 else System.out.println(arr[a]*1.0);
                 break;
             }
             var = arr[a];
             a++;
         }
         else{
             int cu = ans;
             ans += ai-start+1;
             if(ans>=ansi){
                int ap = ans-cu;
                 if((arr.length+brr.length)%2==0 && ap>1) System.out.println((brr[start+ap-1]+brr[start+ap-2])/2.0);
                 else if((arr.length+brr.length)%2==0) System.out.println((var+brr[start+ap-1])/2.0);
                else System.out.println((brr[start+ap])*1.0);
                 break;
             }
             var = brr[ai-start];
             ans++;
             if(ans>=ansi){
                 if((arr.length+brr.length)%2==0) System.out.println((arr[a]+var)/2.0);
                else System.out.println(arr[a]*1.0);
                 break;
             }
             var=arr[a];
             start = ai+1;
             a++;
         }

        }
    }
   static int BinarySearch(int a,int[] arr, int[] brr,int start,int end){
        int ans=-1;
        while(start<=end){
            int mid = start+(end-start)/2;
            if(arr[a]<brr[mid]){
              end=mid-1;
            }
            else {start=mid+1;
                ans=mid;}
        }
        return ans;
    }

}
