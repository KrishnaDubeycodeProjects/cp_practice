package Codecheff.start225;
import java.util.*;
import java.io.*;

class Prime {
    static boolean[] isPrime;
    static final int MAX_SUM = 10005;

    static void sieve() {
        isPrime = new boolean[MAX_SUM];
        Arrays.fill(isPrime, true);
        isPrime[0] = false;
        isPrime[1] = false;
        for (int p = 2; p * p < MAX_SUM; p++) {
            if (isPrime[p]) {
                for (int i = p * p; i < MAX_SUM; i += p)
                    isPrime[i] = false;
            }
        }
    }

    public static void main(String[] args) throws java.lang.Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter out = new PrintWriter(System.out);

        sieve();

        StringTokenizer st = new StringTokenizer(br.readLine());
        int T = Integer.parseInt(st.nextToken());

        while (T-- > 0) {
            st = new StringTokenizer(br.readLine());
            int N = Integer.parseInt(st.nextToken());

            int[] A = new int[N];
            ArrayList<Integer> pos1 = new ArrayList<>();
            int n1 = 0;
            int n2 = 0;

            st = new StringTokenizer(br.readLine());
            for (int i = 0; i < N; i++) {
                A[i] = Integer.parseInt(st.nextToken());
                if (A[i] == 1) {
                    pos1.add(i);
                    n1++;
                } else {
                    n2++;
                }
            }

            int[][] dpPrimes = new int[n1 + 1][n2 + 1];
            long[][] dpCost = new long[n1 + 1][n2 + 1];

            for (int i = 0; i <= n1; i++) {
                Arrays.fill(dpPrimes[i], -1);
                Arrays.fill(dpCost[i], Long.MAX_VALUE);
            }

            dpPrimes[0][0] = 0;
            dpCost[0][0] = 0;

            for (int i = 0; i <= n1; i++) {
                for (int j = 0; j <= n2; j++) {
                    if (dpPrimes[i][j] == -1) continue;

                    int currentSum = i * 1 + j * 2;
                    int currentPos = i + j;
                    int currentP = dpPrimes[i][j];
                    long currentC = dpCost[i][j];

                    if (i < n1) {
                        int nextSum = currentSum + 1;
                        int primeGain = isPrime[nextSum] ? 1 : 0;

                        long moveCost = Math.abs(pos1.get(i) - currentPos);

                        int nextP = currentP + primeGain;
                        long nextC = currentC + moveCost;

                        if (nextP > dpPrimes[i + 1][j]) {
                            dpPrimes[i + 1][j] = nextP;
                            dpCost[i + 1][j] = nextC;
                        } else if (nextP == dpPrimes[i + 1][j]) {
                            dpCost[i + 1][j] = Math.min(dpCost[i + 1][j], nextC);
                        }
                    }

                    if (j < n2) {
                        int nextSum = currentSum + 2;
                        int primeGain = isPrime[nextSum] ? 1 : 0;

                        int nextP = currentP + primeGain;
                        long nextC = currentC;

                        if (nextP > dpPrimes[i][j + 1]) {
                            dpPrimes[i][j + 1] = nextP;
                            dpCost[i][j + 1] = nextC;
                        } else if (nextP == dpPrimes[i][j + 1]) {
                            dpCost[i][j + 1] = Math.min(dpCost[i][j + 1], nextC);
                        }
                    }
                }
            }

            out.println(dpCost[n1][n2]);
        }
        out.flush();
    }
}