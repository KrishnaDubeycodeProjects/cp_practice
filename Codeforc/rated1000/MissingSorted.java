package Codeforc.rated1000;

import java.util.Scanner;

public class MissingSorted {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int l = sc.nextInt();
        while(l-->0){
            int size = sc.nextInt();
            int[] arr= new int[size];
            boolean[] see = new boolean[size];
            for (int i = 0; i < size; i++) {
                arr[i] = sc.nextInt();
              if(arr[i]!=0)  see[arr[i]-1]=true;
            }
            int count =0;
            for (boolean i : see) {
                if(!i)count++;
            }
            int start = -1;
            for (int i = 0; i < size; i++) {
                if(arr[i]!=i+1 && arr[i]!=0){
                    start=i;
                    break;
                }
                else if(arr[i]==0){
                    if(see[i] || count > 1) {
                        start = i;
                        break;
                    }
                }
            }
            int end = -1;
            for (int i = size-1; i >=0; i--) {
                if(arr[i]!=i+1 && arr[i]!=0){
                    end=i;
                    break;
                }
                else if(arr[i]==0){
                    if(see[i] || count > 1) {
                        end = i;
                        break;
                    }
                }
            }
            System.out.println((start!=-1)?end-start+1 : 0);

        }
    }
}
