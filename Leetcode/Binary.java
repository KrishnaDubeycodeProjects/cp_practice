package Leetcode;

import java.util.*;

public class Binary {
    public static void main(String[] args) {
        Set<Integer> obj = new HashSet<>();
        Map<Integer , Integer > o = new HashMap<>();
        o.put(3,4);
        o.put(3,5);
        System.out.println(o.get(3));
        List<Integer>p = new ArrayList<>();
        p.add(3);
        p.add(3);
        System.out.println(p);
//       List<Integer> o =  obj.getOrDefault(4,null);
//       if(o == null)o = new ArrayList<>();
//       o.add(4);
//      o= o.reversed();
//       obj.put(4,o);
//        List<Integer> op =  obj.getOrDefault(4,null);
//        System.out.println(obj.get(4)+" "+op);
    }

}
