package Leetcode.Contest;

public class DeliveryDrone {
    public static void main(String[] args) {
        System.out.println(minimumTime(new int[]{906691060,413654000},new int[]{24838,29173}));
    }
    public static long minimumTime(int[] d, int[] r) {
        long min = d[0]+d[1];
        long max = 1;
        while(!ok(max,d,r)){
            max<<=1;
        }
        while(min<max){
            long mid = (max-min)/2+min;
            if(ok(mid,d,r)){
               max = mid;
            }
            else {
               min = mid+1;
            }
        }
        long a = min;
        if(d[0]>a-a/r[0]){
            while(d[0]>a-a/r[0])a++;
        }
        if(d[1]>a-a/r[1]){
            while(d[1]>a-a/r[1])a++;
        }
        return a;

    }
    static boolean ok(long max,int[] d, int[] r){
       int st = r[0]*r[1]/lcm(r[0],r[1]);
       return (max-max/st)>=d[0]+d[1];
    }

    static int lcm(int a, int b){
        int min = Math.max(a,b);
        for(int i = min ; i>1 ; i--){
            if(a%i==0 && b%i==0)return i;
        }
        return 1;
    }

    }
