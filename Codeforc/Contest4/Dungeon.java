package Codeforc.Contest4;


import java.util.*;

public class Dungeon {

    static class Pair{
        int num1;
        int num2;

        public Pair(int num2, int num1) {
            this.num2 = num2;
            this.num1 = num1;
        }
    }
    public static void main(String[] args) {


Scanner sc= new Scanner(System.in);
int w = sc.nextInt();
while(w-->0){
    List<Pair> n = new ArrayList<>();
    int  s = sc.nextInt();
    int p = sc.nextInt();
    int[] a= new int[s];
    int[] b = new int[p];
    int[] c = new int[p];
    int max= Integer.MIN_VALUE;
    for (int i = 0; i < s; i++) {
        a[i] = sc.nextInt();
       max = Integer.max(max,a[i]);
    }
    for (int i = 0; i <p ; i++) {
        b[i] = sc.nextInt();
    }
    for (int i = 0; i <p ; i++) {
        c[i] = sc.nextInt();
    }

    for (int i = 0; i < p; i++) {
        n.add(new Pair(c[i],b[i]));
    }
    n.sort(Comparator.comparing(po -> po.num1));

    int[] bo = new int[p];
    int[] co = new int[p];
    for (int i = 0; i <p ; i++) {
        co[i] = n.get(i).num1;
        bo[i]=n.get(i).num2;
    }
    n.clear();
    ArrayList<Integer> o = new ArrayList<>();

    for (int i = 0; i < a.length; i++) {
        o.add(a[i]);
    }
    for (int i = p-1; i >=0; i--) {
        if(bo[i]>max && max>=co[i]){
            max = bo[i];
            o.add(max);
        }
    }
    int index= co.length-1;
    for (int i = 0; i < p; i++) {
        if(max>=co[i]){
            index= i;
        }
    }
    Stack<Integer> obj = new Stack<>();
    for (int i = 0; i <=index ; i++) {
        if(bo[i]==0){
            obj.push(co[i]);
        }
    }
    Collections.sort(o);
    if(!obj.isEmpty()) {
        for (int i = o.size()- 1; i >= 0; i--) {
            if (o.get(i) >= obj.peek()) {
                obj.pop();
            }
            if (obj.isEmpty()) {
                break;
            }
        }
    }
    int l = obj.size();
    System.out.println(index+1-l);
}
    }
}

