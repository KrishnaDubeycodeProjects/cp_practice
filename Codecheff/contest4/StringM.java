package Codecheff.contest4;

import java.util.Scanner;

public class StringM {
    public static void main (String[] args) throws java.lang.Exception
    {
        // your code goes here
        Scanner sc =new Scanner(System.in);
        int t = sc.nextInt();
        while(t-->0){
            int n = sc.nextInt();
            int k = sc.nextInt();
            String s= sc.next();
            long kkk = (long) n *k-1;
            if(s.contains("I".repeat(n))){
                System.out.println(kkk);
            }
            else {
                int p1 = 0;
                long oc = 0;
                int p2 = 0;

                // Normally equal character
                while (p2 < s.length()) {
                    if (p1 == p2) p2++;
                    else if (s.charAt(p1) == 'I') p1++;
                    else if (s.charAt(p2) == 'I') p2++;
                    else if (s.charAt(p1) == s.charAt(p2)) {
                        oc++;
                        p1 = p2;
                    } else {
                        p1 = p2;
                    }
                }

                // Occurrency of I

                for (int i = 0; i < s.length(); i++) {
                    if (s.charAt(i) == 'I') oc++;
                }


                // First and last values checking for loops
                int fi = firstVal(s, 0, true);
                int li = firstVal(s, s.length() - 1, false);
                if ((fi == -1 && li == -1) || (s.charAt(fi) == s.charAt(li))) {
                    System.out.println(((oc) * k + k - 1));
                } else System.out.println(oc * k);

            }
        }

    }
   static int firstVal(String s , int se , boolean up){
        if(s.charAt(se) !='I')return se;
       if(up) {
           for (int i = 0; i < s.length(); i++) {
               if (s.charAt(i) != 'I') {
                   return i;
               }
           }

       }
       else{
           for (int i = s.length()-1; i >=0 ; i--) {
               if(s.charAt(i)!='I'){
                   return i;
               }
           }
       } return -1;
   }

}
