package Codeforc;
import java.util.*;

public class MyLinkedList {


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            int k = sc.nextInt();
            long x = sc.nextInt();
            List<Integer> o = new ArrayList<>();
            for (int i = 0; i < n; i++) {
                o.add(sc.nextInt());
            }
            while (k-- > 0) {
                Collections.sort(o);
                int dis = o.getFirst();
                int var = dis;
                int varc = 0;
                for (int i = 1; i < o.size(); i++) {
                    int ff = o.get(i);
                    if (dis < ff - var-1) {
                        int op = var;
                        varc = ff - (ff - var) / 2;
                        dis = ff - op-1;
                    }
                    var = ff;
                }
                int l = o.getLast();
                if (dis < x - l) {
                    varc = (int)x;
                    dis = (int) x - l;
                }

                System.out.print(varc + " ");
                o.add(varc);


            }
            System.out.println();
        }

    }

}
