package Leetcode.Contest5;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        int[][] p = {
                {81,-287},{-154,259},{-3,-120},{-120,-183},{248,-369},
                {189,208},{-123,357},{-382,320},{-109,-260},{288,372},{40,-199},
                {388,198},{288,-199},{350,-283},{292,-285},{334,-54},{310,-117},
                {-319,231},{266,-149},{33,-153}
        };

        System.out.println(maxActivated(p));
    }
    public static int maxActivated(int[][] points) {
        int[] replace = new int[points.length+1];
        int fin = 1;
        Map<Integer,Integer>objx = new HashMap<>();
        Map<Integer,Integer>objy = new HashMap<>();
        Map<Integer,Integer> o = new HashMap<>();

        for (int[]i :points) {
            int x = i[0];
            int y  = i[1];
            int xo = objx.getOrDefault(x,0);
            int yo = objy.getOrDefault(y,0);
            if(xo==0 && yo==0){
               objx.put(x,fin);
               objy.put(y,fin);
                o.put(fin,1);
               fin++;
            }
            else if(xo==0){
                if(replace[yo]==0) {
                    xo = yo;
                }else {
                    xo = replace[yo];
                }
                    yo = xo;
                    o.put(yo, o.get(yo) + 1);
                    objx.put(x, xo);
                    objy.put(y,yo);
                }
            else if(yo ==0) {
                if(replace[xo]==0) {
                   yo =xo;
                }else {
                    yo = replace[xo];
                }
                xo = yo;
                o.put(xo, o.get(xo) + 1);
                objx.put(x, xo);
                objy.put(y,yo);
            }
            else {
                int in = replace[xo];
                while(replace[in]!=0) {
                    xo = in;
                    in = replace[in];
                }
                int yn = replace[yo];
                while(yn!=0) {
                    yo = yn;
                    yn = replace[yn];
                }
                o.put(in,o.get(xo)+o.get(yo)+1);
                o.remove(yo);
                replace[yo] = xo;
                objx.put(x,xo);
                objy.put(y,xo);
            }

            }
        int max1 =0;
        int max2 = 0;
        for (int i :o.keySet()) {
            if(o.get(i)>max1) {
                max2 = max1;
                max1 = o.get(i);
            }else if(o.get(i)>max2) {
                max2 = o.get(i);
            }
        }
        return max1+max2+1;

        }
    }

