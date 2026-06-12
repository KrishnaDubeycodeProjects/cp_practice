package SkillFullSaturday;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Queue;

public class Day8 {
    public static void main(String[] args) {

        int[] arr = {12,-1,-7,8,-15,30,16,28};
        Queue<Integer> obj = new ArrayDeque<>();
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < 0) obj.offer(i);
        }
        int k = 3;
        int[] a = new int[arr.length - k + 1];
        int index = 0;
        for (int i = 0; i < arr.length - k + 1; i++) {
            if (!obj.isEmpty() && obj.peek()<i) {
                obj.poll();
            }
            if (!obj.isEmpty() && obj.peek() <= i + k - 1) {
                a[index] = arr[obj.peek()];
                index++;
            } else {
                index++;
            }

        }
        System.out.println(Arrays.toString(a));

    }
}
