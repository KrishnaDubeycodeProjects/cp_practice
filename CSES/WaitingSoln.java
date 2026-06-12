package CSES;

public class WaitingSoln {
    static int lock =0;
    static boolean[] wait = new boolean[3];
    static int[] w = new int[3];
    public static void main(String[] args) {
        // waiting
    }
    public static void f(int i){
      wait[i]= true;
     w[i] = Math.max(w[0],Math.max(w[1],w[2]))+1;
        while(wait[i] && swap()!=0);
        //critical section
        System.out.println("I m in critical section");

        int k = i;
        int max = Integer.MAX_VALUE;
        w[i]=0;
        for (int j = (i+1)%3; j !=i ; j=(j+1)%3) {
           if(wait[j] && w[j]<max ||( w[j]==max && k>j)){
               max = w[j];
               k = j;
           }
        }
        if(k==i)lock = 0;
        else wait[k] = false;

    }
   static int swap(){
        int prev =lock;
        if(lock==0){
            lock = 1;
        }
        return prev;
    }
}
