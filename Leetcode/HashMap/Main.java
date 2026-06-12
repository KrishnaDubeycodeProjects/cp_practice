package Leetcode.HashMap;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        Main obj = new Main();
        System.out.println(obj.longestBalanced("abcabcbabcabcbacbabcabbcbcbbc"));
    }
    public int longestBalanced(String s) {

        /*
        for one aaaa, bbbb ,ccc
        for two abab, bcbcbcc , aacacacc
        for three abcbcabc
        */

        int count = one(s);
        count = Math.max(count , Math.max(two(s,'a','b'),Math.max(two(s,'a','c'),two(s,'c','b'))));
        count = Math.max(count , three(s));
        return count;

    }


    int one(String s){
        int counta= 0;
        int countb= 0;
        int countc =0;
        int max= 0;
        for(int i =0 ; i<s.length() ;i++){
            if(s.charAt(i)=='a'){counta++;countb=0;countc=0;}
            else  if(s.charAt(i)=='b'){countb++;counta=0;countc= 0;}
            else {countc++;counta=0;
                countb=0;}
            max= Math.max(max,Math.max(counta,Math.max(countb,countc)));
        }
        return max;
    }


    int two(String s ,char a, char b){
        List<Integer> ca = new ArrayList<>();
        List<Integer> cb = new ArrayList<>();
        int ans =0;
        int start =0;
        for(int i =0 ; i<s.length() ; i++){

            if(s.charAt(i)!=a && s.charAt(i)!=b){
                ca= new ArrayList<>();
                cb = new ArrayList<>();
                start =i;
            }
            else{
                if(s.charAt(i)==a){
                    if(cb.isEmpty()){
                        ca.addFirst(i);
                    }else{
                        int l = cb.removeFirst();
                        ans =Math.max(ans,i-l+1);
                        int m = Math.max(ca.isEmpty()?0:ca.getFirst()+1,cb.isEmpty()?0:cb.getFirst()+1);
                        if(m == 0)m = i-start+1;
                        else m = i-m+1;
                        ans =Math.max(ans,m);
                    }
                }else{
                    if(ca.isEmpty()){
                        cb.addFirst(i);
                    }else{
                        int l = ca.removeFirst();
                        ans =Math.max(ans,i-l+1);
                        int m = Math.max(ca.isEmpty()?0:ca.getFirst()+1,cb.isEmpty()?0:cb.getFirst()+1);
                        if(m == 0)m = i-start+1;
                        else m = i-m+1;
                        ans =Math.max(ans,m);
                    }
                }
            }

        }
        return ans;
    }


    int three(String s){

        List<Integer> a = new ArrayList<>();
        List<Integer> b = new ArrayList<>();
        List<Integer> c = new ArrayList<>();
        Map<Integer,Map<Integer,Map<Integer,Integer>>> obj = new HashMap<>();
        int ans =0;
        for(int i =0 ; i<s.length() ;i++){
            if(s.charAt(i)=='a'){a.addFirst(i);}
            else if(s.charAt(i)=='b'){b.addFirst(i);}
            else{c.addFirst(i);}
            int min = Math.min(a.size(),Math.min(b.size(),c.size()));

            if(min>0) {
                int get = Math.min(a.get(min-1),Math.min(b.get(min-1),c.get(min-1)));

                if((i-get+1)%3==0){
                  int  m = i-get+1;
                    for(int j =0; j<min; j++){
                        a.removeFirst();
                        b.removeFirst();
                        c.removeFirst();
                      
                    }
                    int val = obj.getOrDefault(a.size(),new HashMap<>()).getOrDefault(b.size(),new HashMap<>()).getOrDefault(c.size(),0);
                    Map<Integer, Map<Integer,Integer>> o = obj.getOrDefault(a.size(),new HashMap<>());
                    Map<Integer,Integer> bo = o.getOrDefault(b.size(),new HashMap<>());
                    bo.put(c.size(),bo.getOrDefault(c.size(),0)+val+m);
                    o.put(a.size(),bo);

                    ans = Math.max(ans,m+val);
                    obj.put(a.size(),o);
                }

            }

        }
        return ans;
    }
}
