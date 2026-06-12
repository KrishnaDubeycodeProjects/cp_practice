package Codeforc.Contest7;

import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long t = sc.nextInt();
        System.out.flush();
        while (t-- > 0) {
          int[ ]color  = new int[3];
            for (int i = 0; i < 3; i++) {
                color[i] =sc.nextInt();
            }
           StringBuilder p = new StringBuilder();
           int x= 0;
           int y= 0;
            for (int i = 0; i <3 ; i++) {
                if(color[i]>color[x]){
                    y=x;
                    x= i;
                }else if(color[i]>color[y]) {
                    y=i;
                }
            }
           while(true){

             int val =  (color[x]<color[y])?y:x;
             if(color[x]==color[y]){
                 if( (p.length()>1)&& getNum(p.charAt(p.length()-2))==x)val =x;
                 else val = y;
             }
      //restriction
               if(color[val]==0 ||(!p.isEmpty() && getNum(p.charAt(p.length()-1))==val) || (p.length()>2)&& getNum(p.charAt(p.length()-3))==val){
                   val =getOther(x,y,val);
                   if(color[val]==0 || (!p.isEmpty() &&getNum(p.charAt(p.length()-1))==val) || ((p.length()>2)&& getNum(p.charAt(p.length()-3))==val)) {
                       val = getOther(x, y, -1);
                       if((color[val]==0 || (!p.isEmpty() && getNum(p.charAt(p.length()-1))==val) ||((p.length()>2)&& getNum(p.charAt(p.length()-3))==val)))
                       {
                           System.out.println(p);
                           break;
                       }else{
                           p.append(getChar(val));
                           color[val]--;
                           x= (val+1)%3;
                           y= (val+2)%3;
                       }
                   }
                   else{
                       p.append(getChar(val));
                       color[val]--;
                      x= (val+1)%3;
                       y= (val+2)%3;
                   }
               }else{
                   p.append(getChar(val));
                   color[val]--;
                   x= (val+1)%3;
                   y= (val+2)%3;
               }
            }
        }
    }
    static int getOther(int x, int y , int val){
       if(val ==-1){
           return 3-(x+y);
       }
        if(val == x)return y;
        return x;
    }
    static int getNum(char val){
        if(val =='R')return 0;
        if(val =='G')return 1;
        return 2;

    }
    static String getChar(int val){
        if(val ==0)return "R";
        if(val ==1)return "G";
        return "B";
    }
}
