package HackerRank;
// Online Java Compiler
// Use this editor to write, compile and run your Java code online
import java.io.*;
import java.util.*;

public class Solution {
    /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Solution. */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int testcase  = sc.nextInt();
        for (int i = 0; i < testcase; i++) {
            int m = sc.nextInt();
            int n = sc.nextInt();
            int target = sc.nextInt();
            int[] train = new int[m];
            int[] bus = new int[n];

            for (int j = 0; j < m; j++) {
                train[j] = sc.nextInt();
            }
            for (int j = 0; j < n; j++) {
                bus[j] = sc.nextInt();
            }
            int To=0;
            int Bo = 0;
            for (int j = 0; j < m; j++) {
                To= (train[j]%2!=0)?To+1:To;
            }
            for (int j = 0; j < n; j++) {
                Bo= (bus[j]%2==0)?Bo:Bo+1;
            }
            Arrays.sort(bus);
            Arrays.sort(train);
            int[] Bodd = new int[Bo];
            int j2 =0;
            int[] Todd = new int[To];
            int i2=0;
            int[] Teven = new int[m-To];
            int i1= 0;
            int[] Beven = new int[n-Bo];
            int j1 =0;
            for (int j = 0; j < m; j++) {
                if(train[j]%2==0){
                    Teven[i1] = train[j];
                    i1++;
                }
                else{
                    Todd[i2] = train[j];
                    i2++;
                }
            }
            for (int j = 0; j < n; j++) {
                if(bus[j]%2==0){
                    Beven[j1] = bus[j];
                    j1++;
                }
                else{
                    Bodd[j2] =bus[j];
                    j2++;
                }
            }
            int pointT1=0;
            int pointB2=n-Bo-1;
            int pointT2=m-To-1;
            int pointB1=0;
            boolean first = true;
            while(pointT1<To && pointB2>=0){
                if(Todd[pointT1]+Beven[pointB2]==target){
                    first = false;
                    System.out.println(Todd[pointT1]+" "+Beven[pointB2]);
                    pointT1++;
                }
                else if(Todd[pointT1]+Beven[pointB2]>target){
                    pointB2--;
                }
                else{
                    pointT1++;
                }
            }
            while(pointT2>=0 && pointB1<Bo){
                if(Todd[pointT2]+Beven[pointB1]==target){
                    first = false;
                    System.out.println(Todd[pointT1]+" "+Beven[pointB2]);
                    pointT2++;
                }
                else if(Bodd[pointB1]+Teven[pointT2]>target){
                    pointT2--;
                }
                else{
                    pointB1++;
                }
            }
            if(first){
                System.out.println("-1 -1");
            }

        }

    }
}