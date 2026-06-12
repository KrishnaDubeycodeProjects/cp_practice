package Codeforc.Contest5;

import java.util.*;

public class Manopati {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            int[][] arr = new int[2][n];
            for (int i = 0; i < 2; i++) {
                for (int j = 0; j < n; j++) {
                    arr[i][j] = sc.nextInt();
                }
            }
            int[] prefmax = new int[n];
            int[] prefmin = new int[n];
            int[] prefmax1 = new int[n];
            int[] prefmin1 = new int[n];
            prefmax[n - 1] = arr[1][n - 1];
            for (int i = 1; i < n; i++) {
                prefmax[n - i - 1] = Math.max(prefmax[n - i], arr[1][n - i - 1]);
            }
            prefmax1[0] = arr[0][0];
            for (int i = 1; i < n; i++) {
                prefmax1[i] = Math.max(prefmax1[i - 1], arr[0][i]);
            }
            prefmin[n - 1] = arr[1][n - 1];
            for (int i = 1; i < n; i++) {
                prefmin[n - i - 1] = Math.min(prefmin[n - i], arr[1][n - i - 1]);
            }

            prefmin1[0] = arr[0][0];
            for (int i = 1; i < n; i++) {
                prefmin1[i] = Math.min(prefmin1[i - 1], arr[0][i]);
            }


            for (int i = 0; i < n; i++) {
                prefmax[i] = Math.max(prefmax[i], prefmax1[i]);
                prefmin[i] = Math.min(prefmin[i], prefmin1[i]);
            }
            int m = 2 * n;
            int l = 1;
            int count = 0;
            for (int i = 0; i < n; i++) {
                if (prefmax[i] <= m && prefmin[i] >= l) {
                    m = prefmax[i];
                    l = prefmin[i];
                } else if (((prefmin[i] > l && prefmin[i] < m) && prefmax[i] != m) || (prefmax[i] > l && prefmax[i] < m && prefmin[i] != l)) {
                    if (prefmax[i] - prefmin[i] < m - l) {
                        m = prefmax[i];
                        l = prefmin[i];
                    }
                }
            }

            for (int i = 0; i < n; i++) {
                if ((prefmax[i] > l && prefmax[i] < m) || (prefmin[i] > l && prefmin[i] < m)) {
                    if(prefmax[i]>l && prefmax[i]<m)count+= prefmin[i];
                    else count+=prefmin[i]-l;
                };
            }
//            System.out.println(count + 1 + l-1*2*n-m));
        }
    }

}