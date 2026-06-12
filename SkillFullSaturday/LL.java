package SkillFullSaturday;

public class LL {
    static class Node{
        int data;
        Node next;

        public Node() {
        }
        public Node(int data) {
            this.data = data;
        }
    }
    static Node n;
    static void insert(int[] arr){
        n=  new Node();
        Node temp = n;
        for (int i = 0; i <arr.length ; i++) {
            temp.next= new Node(arr[i]);
            temp = temp.next;
        }
        n = n.next;

    }

    public static int minOperations(String s) {
        if(s.length()==2){
            if(s.charAt(0)<=s.charAt(1))return 0;
            else return -1;
        }
        boolean sorted = false;
        char max = s.charAt(0);
        for(int i= 0 ; i<s.length() ; i++){
            if(max>s.charAt(i)){
                sorted = true;
                break;
            }
            max  = s.charAt(i);
        }
        if(!sorted)return 0;
        int max1 =s.charAt(0);
        int max2=s.charAt(1);
        for(int i= 0 ; i<s.length()-1; i++){
            if(max1<s.charAt(i))max1 = s.charAt(i);

        }
        for(int i= 1 ; i<s.length(); i++){
            if(max2>s.charAt(i))max2 = s.charAt(i);

        }
        int smallest =s.charAt(0);
        int large = s.charAt(0);

        for(int i= 0 ; i<s.length() ; i++){
            smallest = Math.min(smallest,s.charAt(i));
            large=  Math.max(large,s.charAt(i));
        }
        if((smallest+"").equals((int)s.charAt(0)+"") && (large+"").equals((int)s.charAt(s.length()-1)+""))return 3;
        if(s.charAt(0)>max2 && s.charAt(s.length()-1)<max1)return 2;
        else return 1;
    }
    public static boolean check(Node o){
        if(o==null)return true;
        boolean ol = check(o.next);
        boolean pl = o.data==n.data;
        n = n.next;
    return (ol )&& pl;
    }

    public static void main(String[] args) {
        System.out.println(minOperations("edc"));

    }
}