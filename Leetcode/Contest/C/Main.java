package Leetcode.Contest.C;

public class Main {
    public static void main(String[] args) {
        Main obj = new Main();
        System.out.println(obj.countDistinct(1005));
    }
//    public long countDistinct(long n) {
//        Long nn = n;
//        String ll = nn.toString();
//        Long sum =0L;
//        String nnn = "";
//        for(int i = 0 ; i<ll.length(); i++){
//            if(ll.substring(i).length()>3)   sum+=count(ll.substring(i));
//            else if(ll.substring(i).length()==3){
//                nnn =ll.substring(i);
//            }
//        }
//        if(!nnn.equals("")){
//            sum+=count33(Long.parseLong(nnn));
//        }
//        return n-sum-n/10;
//    }
//    long count(String n){
//        String ll = "9".repeat(n.length()-2);
//        Long l =  Long.parseLong(ll);
//        return l;
//    }
//    long count33(Long nl) {
//        String np = nl.toString();
//        long f = nl / (long)Math.pow(10,np.length()-1);
//        String fn = f + "09";
//        Long st = Long.parseLong(fn);
//        Long subs = nl - st;
//
//        if (subs >= 0) return f * 9;
//        else return f * 9 + (subs);
//
//    }
        public long countDistinct(long n) {
            String s = Long.toString(n);
            // store the input midway in the function as requested
            int len = s.length();
            long[] pow9 = new long[len + 1];
            pow9[0] = 1L;
            for (int i = 1; i <= len; i++) pow9[i] = pow9[i - 1] * 9L;

            long res = 0L;
            // count all numbers with length < len (all digits 1..9)
            for (int l = 1; l < len; l++) res += pow9[l];

            // count numbers of same length <= n with no zero digits
            for (int i = 0; i < len; i++) {
                int d = s.charAt(i) - '0';
                if (d == 0) return res; // can't match further, any number with this prefix would have a zero
                // choices of digit at this position that are < d and in 1..9 => (d-1)
                res += (long)(d - 1) * pow9[len - i - 1];
                // if d in 1..9 we continue with tight constraint
            }
            // if we completed loop, n itself has no zero digits -> include it
            return res + 1L;
        }
    }

