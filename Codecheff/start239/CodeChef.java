//package Codecheff.start239;import java.util.*;import java.lang.*;
//import java.io.*;
//
//
//import java.io.*;
//import java.util.StringTokenizer;
//
//import static java.lang.Integer.parseInt;
//import static java.lang.System.in;
//import static java.lang.System.out;
//
//class CodeChef {
//
//    static class InputReader implements AutoCloseable {
//        private static final BufferedReader obj = new BufferedReader(new InputStreamReader(in));
//        public static StringTokenizer stringTokenizer;
//
//        public static void input() {
//            if (stringTokenizer == null || !stringTokenizer.hasMoreElements()) {
//                try {
//                    stringTokenizer = new StringTokenizer(obj.readLine());
//                } catch (IOException e) {
//                    throw new RuntimeException(e);
//                }
//            }
//        }
//
//        public static int take() {
//            input();
//            return parseInt(stringTokenizer.nextToken());
//        }
//
//        public static int[] size(int n) {
//            int[] arr = new int[n];
//            input();
//            for (int i = 0; i < n; i++) {
//                arr[i] = parseInt(stringTokenizer.nextToken());
//            }
//            return arr;
//        }
//
//        public void close() throws Exception {
//            obj.close();
//        }
//    }
//
//    static class OutputWriter implements AutoCloseable {
//        private static final BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(out));
//
//        public static void outStr(String s) {
//            try {
//                bufferedWriter.write(s);
//                bufferedWriter.flush();
//                bufferedWriter.newLine();
//            } catch (IOException e) {
//                throw new RuntimeException(e);
//            }
//
//        }
//
//        public static void outInt(int s) {
//            try {
//                bufferedWriter.write(s + "");
//                bufferedWriter.flush();
//                bufferedWriter.newLine();
//            } catch (IOException e) {
//                throw new RuntimeException(e);
//            }
//
//        }
//
//        public static void outStr(int s) {
//            try {
//                bufferedWriter.write(s + "");
//                bufferedWriter.flush();
//                bufferedWriter.newLine();
//            } catch (IOException e) {
//                throw new RuntimeException(e);
//            }
//
//        }
//
//        public static void outArray(int[] arr) {
//            try {
//                for (int i : arr) {
//                    bufferedWriter.write(i + " ");
//                }
//                bufferedWriter.flush();
//                bufferedWriter.newLine();
//            } catch (IOException e) {
//                throw new RuntimeException(e);
//            }
//        }
//
//        public void close() {
//            try {
//                bufferedWriter.close();
//            } catch (IOException e) {
//                throw new RuntimeException(e);
//            }
//        }
//    }
//
//    public static void main(String[] args) {
//        int t = InputReader.take();
//        while(t-->0){
//            int n= InputReader.take();
//            int c = InputReader.take();
//            int k = InputReader.take();
//            int[] a=new int[n];
//
//            for(int i =0 ; i<n ;i++){
//                a[i] = InputReader.take();
//            }
//
//            long cal =0;
//            if(a[i]>a[i+1]){
//                cal+=(a[i]-a[i+1])*c;
//            }
//            if(a[i]<a[i+1]){
//                while((take+take(take))<=a[i+1] &&( take&(take-1))!=0){
//                    take+=take(take);
//                }
//                if(take<a[i+1]){
//                    while((take+take)<=a[i+1])take<<=1;
//                }
//            for(int i =0 ; i<n-1; i++)
//            {
//                int take =a[i];
//                    if(take<a[i+1]){
//                        cal+= (long) Math.min((a[i + 1] - take) *k,(take+take(take)-a[i+1])*c);
//
//                    }
//                }
//            }
//            System.out.println(cal);
//        }
//    }
//
//    static  int take(int in){
//        int f =in;
//        int mac= 0;
//        int log = (int)(Math.log(f)/Math.log(2))+1;
//        while(log>=0){
//            if((f%(1<<(log)))==0){mac = Math.max(mac,1<<(log));}
//            log--;
//        }
//
//        return mac;
//    }
//}
