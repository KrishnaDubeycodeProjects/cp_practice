package CSES;
import java.util.*;
import java.lang.*;
class C
{
    public static void main (String[] args) throws java.lang.Exception
    {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-->0){
            int n = sc.nextInt();
            int[] A = new int[n];
            Set<Integer> ooo = new HashSet<>();
            for(int i=0 ; i<n ; i++){
                A[i] = sc.nextInt();
                ooo.add(A[i]);
            }
            TreeMap<Integer,Integer> map = new TreeMap<>();
            for(int i:ooo)map.put(i,0);
            int ans = Integer.MAX_VALUE;
            int count =0;
            while(ans>=map.lastKey()-map.firstKey() || count<10){
              if(ans<map.lastKey()-map.firstKey()) {
                  count++;
              }else{
                  ans = map.lastKey()-map.firstKey();
              }
                if(map.size()==1)break;

                int get = map.firstKey();
                map.remove(get);
                map.put(get*2,0);
            }
            System.out.println(ans);
        }
    }
}
