package Codeforc.edu.contest190;
import java.util.*;
import java.lang.*;
import java.io.*;
import static java.lang.System.*;
import static java.lang.Integer.parseInt;

public class Main {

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

        public static String takstr() {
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

        public static void outInt(long s) {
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
        int t= InputReader.take();
        while(t-->0){
            String s= InputReader.takstr();
            int o= 0;
            int tw =0;
            int f= 0;
            int ans=0;
            int th =0;
            int max=0;
            int fin =0;
            boolean once= false;
            if(s.isEmpty()) out.println(0);
            else {
                for (int i =s.length()-1 ;i>=0; i--) {
                    if (s.charAt(i) == '1') {
                        o++;
                        if(ans!=0){
                            max++;
                        }
                    }
                    else if (s.charAt(i) == '2') {
                        tw++;
                        if(max!=0){
                            fin+=Math.min(max,ans);
                            if(max<=ans){
                                ans=0;

                            }
                            max=0;
                        }
                        ans++;
                    } else if (s.charAt(i) == '3') {
                        th++;

                        if(ans!=0)max++;
                    } else if(s.charAt(i)=='4')f++;
                }
            if(max!=0 && ans!=0) {
                fin += Math.min(ans, max);
            }
            out.println(fin + f);
            }
        }
    }
}
