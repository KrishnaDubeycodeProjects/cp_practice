package Codeforc.Contest6;

import java.lang.reflect.Array;
import java.util.HashSet;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        System.out.println(trap(new int[]{0,1,0,2,1,0,1,3,2,1,2,1}));
    }
    public static int trap(int[] arr) {
        Stack<Integer> obj = new Stack<>();
        Stack<Integer> p = new Stack<>();
        for(int i=0 ; i<arr.length ; i++){
            obj.push(i);
            if(p.isEmpty())p.push(arr[i]);
            else {
                p.push(Math.max(p.peek(),arr[i]));
            }
        }
        int ans= 0;
        p.pop();
        while(!obj.isEmpty()){
            int ele= obj.pop();
            while(!obj.isEmpty()){
                if(ele!=0 && arr[obj.peek()]<arr[ele]){
                    ans+=(arr[ele]-arr[obj.peek()]);
                }
                if(arr[obj.peek()]>=arr[ele] || (arr[obj.peek()]==p.peek())){
                    p.pop();
                    break;
                }
                p.pop();
                obj.pop();
            }
            if(obj.isEmpty())break;
            if(arr[ele]>arr[obj.peek()]){
                ans-=(arr[ele]-arr[obj.peek()])*(ele-obj.peek());
            }
        }
        return ans;
    }
    }

