package Codecheff;
import java.util.*;
import java.lang.*;
class Codechef
{
    public static void main (String[] args) throws java.lang.Exception
    {
        // your code goes here
        Scanner sc= new Scanner(System.in);
        int t = sc.nextInt();
        while(t-->0){
            int c= sc.nextInt();
            String s = sc.next();
            if(kl(s))System.out.println("YES");
            else System.out.println("NO");
        }
    }
    static boolean kl(String s){
        for(int i =1 ; i<s.length() ; i++){
            if(s.charAt(i)=='1' && s.charAt(i-1)=='1'){
                return jj(s);
            }
        }
        return true;
    }
    static boolean jj(String s){
        int fl = 0;
        int tot =0;
        for(int i = 0 ; i<s.length() ; i++){
            if(s.charAt(i)=='0'){
                if(i==0 || i==s.length()-1)fl++;
                tot++;
            }
        }
        if(s.length()-tot==0)return true;
        else if(s.length()-tot!=0 && tot-fl!=0)return true;
        else return false;
    }
}
