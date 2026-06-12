package Codeforc.Contest4;

import java.util.ArrayList;
import java.util.Scanner;
import java.util.Stack;

public class KM {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int t =sc.nextInt();
        while(t-->0){
            int a = sc.nextInt();
            int k=sc.nextInt();
          String s= sc.next();
          String p = sc.next();
            Stack<String> obj = new Stack<>();
            obj.push(s);
            if(s.equals(p)){
                System.out.println(0);
                break;
            }
            while(!obj.isEmpty()) {
                if (k == 0 || obj.peek().equals(p)) break;
                String o = obj.peek();
                StringBuilder oj = new StringBuilder(a);
                for (int i = 0; i < o.length(); i++) {
                    if (i > 0 && (o.charAt(i) == p.charAt(i) || o.charAt(i - 1) == p.charAt(i))) {
                        oj.append(p.charAt(i));
                    } else {
                        oj.append(o.charAt(i));
                    }

                }
                obj.push(oj.toString());
            }
            ArrayList<String> ob = new ArrayList<>(obj.size()-1);
            for (int i = 0; i < obj.size()-1; i++) {
                ob.add(obj.pop());
            }
            if(!ob.contains(p)) System.out.println(-1);
            else{
                System.out.println(ob.size());
                for (int i = ob.size()-1; i >=0; i--) {
                    System.out.println(ob.get(i));
                }
            }
        }
    }
}
