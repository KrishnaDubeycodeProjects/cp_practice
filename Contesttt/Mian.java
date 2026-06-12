package Contesttt;
import java.math.BigDecimal;
import java.util.*;
import java.lang.*;
import java.io.*;

import static java.lang.Integer.parseInt;
import static java.lang.String.valueOf;
import static java.lang.System.*;

public class Mian {

    public static class Interface<A extends Number> {
        A[] arr;
        A var;

        public Interface(A[] arr, A var) {
            this.arr = arr;
            this.var = var;
        }
    }

    @SuppressWarnings("unchecked")
    private static <A extends Number> A max(A[] arr) {

        return (A) Arrays.stream(new Interface<A>(arr, arr[0]).arr).max((a1, a2) -> {
            BigDecimal f = new BigDecimal(valueOf(a1));
            BigDecimal f2 = new BigDecimal(valueOf(a2));
            return f.compareTo(f2);
        }).get();
    }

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

        public static int take() {
            input();
            return parseInt(stringTokenizer.nextToken());
        }

        public static Integer[] size(int n) {
            Integer[] arr = new Integer[n];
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
                bufferedWriter.flush();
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
                bufferedWriter.flush();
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

    public static void main(String[] args) {
        int t = InputReader.take();
        while(t-->0){
            int s= InputReader.take();
            Integer[] arr = InputReader.size(s);
            Arrays.sort(arr,(n1,n2)-> {
          return   Integer.compare((Integer) n2,(Integer)n1);
            });
            if(s == 2){
                OutputWriter.outStr(arr[0]+" "+arr[1]);
                continue;
            }
            boolean done= false;
        for(int i =0 ; i<s-2; i++){
            if(arr[i]%arr[i+1]!=arr[i+2]){
                done= true;
                OutputWriter.outInt(-1);
                break;
            }
        }
        if(!done) OutputWriter.outStr(arr[0]+" "+arr[1]);
        }
    }
}
