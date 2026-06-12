package CSES;

import java.util.*;

public class MoneySums {
//    public static void main(String[] args) {
//        Scanner sc =new Scanner(System.in);
//        int t =sc.nextInt();
//        int[] tc =new int[t];
//        for (int i = 0; i <t ; i++) {
//            tc[i] =sc.nextInt();
//        }
//        HashSet<Integer> o = new HashSet<>();
//        LinkedList<Integer> ii = new LinkedList<>();
//        ii.add(0);
//        for (int i = 0; i <t ; i++) {
//            int si = ii.size();
//            for (int j= 0 ;j<si; j++) {
//                int ans= ii.getFirst()+tc[i];
//                if(!o.contains(ans)){
//                    o.add(ans);
//                    ii.addLast(ans);
//                }
//                ii.addLast(ii.removeFirst());
//            }
//        }
//        Collections.sort(ii);
//        ii.removeFirst();
//        System.out.println(ii.size());
//
//        for (int i :ii) {
//            System.out.print(i+" ");
//        }
//        System.out.println();
//    }
public static void main(String[] args) {
    Scanner sc =new Scanner(System.in);
    int t =sc.nextInt();
    int[] tc =new int[t];

    for (int i = 0; i <t ; i++) {
        tc[i] =sc.nextInt();
    }
    boolean[] o =new boolean[100000+1];
    for (int i = 0; i <t ; i++) {
        for (int j = 100000;j>=0;j--) {

            if(o[j])o[tc[i]+j]=true;
        }
        o[tc[i]]=true;
    }

    int ans =0;
    for (int i = 0; i <=100000; i++) {
        if(o[i])ans++;
    }
    System.out.println(ans);
    for (int i = 0; i <=100000; i++) {
        if(o[i]) System.out.print(i+" ");
    }

    System.out.println();
}
}
