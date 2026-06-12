package HackerRank;

import java.util.Arrays;

public class see {
    public static void main(String[] args) {
        int[] arr = {0,9};
        int i =0;
        int count ;
        int max=0;
        if(arr.length==1){ System.out.println(max);
        return;}
        while(i<arr.length){
            count =1;
            for (int j = i+1; j <arr.length; j++) {
                if(arr[i]>arr[j]){
                    break;
                }
                else{
                    count++;
                }
            }

            for (int j = i-1; j >=0; j--) {
                if(arr[i]>arr[j]){
                    break;
                }
                else{
                    count++;
                }
            }
            if(count!=0)max=Math.max(max,arr[i]*(count));
            i++;
        }
        System.out.println(max);
    }
}
