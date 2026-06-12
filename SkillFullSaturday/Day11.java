package SkillFullSaturday;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class Day11 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);

        int n =sc.nextInt();
        int[] arr= new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] =sc.nextInt();
        }
        System.out.println((ans(arr,0,"")));
    }
    static List<String> ans(int[] ans, int i,String s){
        if(i == ans.length){
            List<String> obj = new ArrayList<>();
            obj.add(s);
            return obj;
        }

       if(ans[i] ==0 || ans[i] == 1) {
          return (ans(ans, i + 1, s));
       }

        char a = (char)('a'+3*(ans[i]-2));
        List<String> obj = new ArrayList<>();
       for(int j  =0 ; j<3; j++){
           obj.addAll(ans(ans,i+1,(s+a)));
           a++;
       }
       return obj;
    }
}
