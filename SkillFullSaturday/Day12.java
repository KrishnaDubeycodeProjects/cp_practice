package SkillFullSaturday;

public class Day12 {
    public static void main(String[] args) {
        System.out.println(rec(8,13,6,10));
        System.out.println(rec(10,30,14,40));
    }
    public static  int rec(int a, int b, int x, int y){
        boolean f = false;
        int count =0;
        while(a>x && a>y && b>x && b>y){
            count+=2;
            a/=2;
            b/=2;
        }
        if(small(a,b,x,y))return count;


        if(a<=b) {
            b/=2;
            count++;
            if(small(a,b,x,y))return count;
            int sm = Math.min(x,y);
            while(a>sm){
                a/=2;
                count++;
            }
            int sma = Math.max(x,y);
            while(b>sma){
                b/=2;
                count++;
            }
            return count;
        }

        else{
            a/=2;
            count++;
            if(small(a,b,x,y))return count;
            int sm = Math.min(x,y);
            while(b>sm){
                b/=2;
                count++;
            }
            int sma = Math.max(x,y);
            while(a>sma){
                a/=2;
                count++;
            }
            return count;
        }
    }

    public static boolean small(int a, int b, int x, int y){
        return (a <= y && b <= x) || (a<=x && b<=y);
    }

}
