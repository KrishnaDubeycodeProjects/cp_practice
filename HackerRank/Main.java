package HackerRank;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int testcase  = sc.nextInt();
        for (int i = 0; i < testcase; i++) {
            int n = sc.nextInt();
            int[] train = new int[n];
            int[] bus = new int[n];
            for (int j = 0; j < n; j++) {
                train[j] = sc.nextInt();

            }
            for (int j = 0; j < n; j++) {
                bus[j] = sc.nextInt();

            }
            int sum = 0;
            for (int j = 0; j < n; j++) {
                sum+=Math.min(train[j],bus[j]);
            }
            System.out.println(sum);
        }
    }
}
