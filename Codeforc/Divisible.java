package Codeforc;

import javax.print.DocFlavor;
import java.io.*;
import java.util.*;
import java.lang.*;

import static java.lang.Integer.compare;
import static java.lang.Integer.parseInt;
import static java.lang.System.in;
import static java.lang.System.out;

public class Divisible {

    static class InputReader implements AutoCloseable {
        private static final BufferedReader obj = new BufferedReader(new InputStreamReader(in));
        public static StringTokenizer stringTokenizer;

        public static void input() {
            if (stringTokenizer == null || !stringTokenizer.hasMoreElements()) {
                try {
                    stringTokenizer = new StringTokenizer(obj.readLine());
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
        }
        public static String str() {
            input();
            return stringTokenizer.nextToken();
        }
        public static int take() {
            input();
            return parseInt(stringTokenizer.nextToken());
        }

        public static int[] size(int n) {
            int[] arr = new int[n];
            input();
            for (int i = 0; i < n; i++) {
                arr[i] = parseInt(stringTokenizer.nextToken());
            }
            return arr;
        }

        public void close() throws Exception {
            obj.close();
        }
    }

    static class OutputWriter implements AutoCloseable {
        private static final BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(out));

        public static void outStr(String s) {
            try {
                bufferedWriter.write(s);
                bufferedWriter.flush();
                bufferedWriter.newLine();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }

        }

        public static void outInt(int s) {
            try {
                bufferedWriter.write(s + "");
                bufferedWriter.flush();
                bufferedWriter.newLine();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }

        }

        public static void outStr(int s) {
            try {
                bufferedWriter.write(s + "");

                bufferedWriter.newLine();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }

        }

        public static void outArray(int[] arr) {
            try {
                for (int i : arr) {
                    bufferedWriter.write(i + " ");
                }
                bufferedWriter.newLine();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }

        public void close() {
            try {
                bufferedWriter.close();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }

    public static void main(String[] args) throws IOException {
        int t = InputReader.take();
        while (t-- > 0) {
            String pas = InputReader.str();
            int te = InputReader.take();
            int y = InputReader.take();
            int z = InputReader.take();
            if(pas.length()==1){
                out.println((compare((y+""),(z+""),pas)));
            }
             else   out.println(C(compare((Math.max(y, z) + "").repeat(pas.length()-1), (Math.min(y, z) + "").repeat(pas.length() + 1),pas).toString(), m(pas, y, z)));

        }
    }
    static String prefz(String s){
        StringBuilder o = new StringBuilder();
        boolean z= false;
        for (int i = 0; i < s.length(); i++) {
            if(s.charAt(i)=='0' && z){
                o.append(0);
            }else if(s.charAt(i)!='0'){
                o.append(s.charAt(i));
                z= true;
            }
        }
        return o.isEmpty()?"0":o.toString();
    }
    static String C(String a, String b){
        a=prefz(a);
       b= prefz(b);
        if(a.length()!=b.length())return (a.length()>b.length())?b:a;
        for (int i = 0; i < a.length(); i++) {
            if((a.charAt(i)-b.charAt(i))>0)return b;
            else if((a.charAt(i)-b.charAt(i))<0)return a;
        }
        return a;
    }
    static Long compare(String a , String b,String pas){
        Long aa = Long.parseLong(a);
        Long aab= Long.parseLong(b);
        Long apas = Long.parseLong(pas);
        return Math.min(Math.abs(apas-aa),Math.abs(apas-aab));
    }
    static String m(String pas,int y, int z){
        StringBuilder s = new StringBuilder();
        for (int i = 0; i < pas.length(); i++) {
            int ff = Integer.parseInt(pas.charAt(i)+"");
            int diff = Math.min(Math.abs(ff-y),Math.abs(ff-z))==Math.abs(ff-y)?Math.abs(ff-y):Math.abs(ff-z);
            s.append(diff);
        }
        return s.toString();
    }
}
