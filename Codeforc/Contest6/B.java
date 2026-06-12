package Codeforc.Contest6;

import java.util.Scanner;

public class B {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long t = sc.nextInt();
        while (t-- > 0) {
            String s =sc.next();
            if(s.length()==1) System.out.println(1);
           else if(infinite(s)) System.out.println(-1);
           else{
               int ans=0;
                for (int i = 0; i < s.length(); i++) {
                    if(s.charAt(i)!='>'){
                        ans++;
                    }
                    else{
                        break;
                    }
                }
                int in = s.lastIndexOf("<");
                System.out.println(Math.max(s.length()-1-in,ans));
            }
        }
    }
    static boolean infinite(String s){
        if(s.contains("**")) return true;
       else if(s.contains("*")){
            for (int i = 0; i < s.length()-1; i++) {
                if(s.charAt(i)=='*' && s.charAt(i+1)=='<') {
                 return true;
                }
            }
           for (int i = 1; i < s.length(); i++) {
               if(s.charAt(i)=='*' && s.charAt(i-1)=='>'){
                 return true;
               }
           }
       }
            for (int i = 1; i < s.length(); i++) {
                if(s.charAt(i-1)=='>' && s.charAt(i)=='<'){
                   return true;
                }
            }

        return false;
    }
}
