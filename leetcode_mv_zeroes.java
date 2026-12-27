package leetcode_problems_solutions;

import java.util.Arrays;

public class leetcode_mv_zeroes {
    static int compact(int[] arr) {
        int r = 0, w = 0;

        while (r < arr.length) {
            if (arr[r] != 0) {
                arr[w++] = arr[r];
            }
            r++;
        }

        int zero = arr.length - w;

        while (w < arr.length) {
            arr[w++] = 0;
        }

        return zero;
    }

    public static void main(String[] args) {
        int arr[] = { 0, 0, 0, 12 };

        System.out.println("total zeroes: " + compact(arr) + " " + Arrays.toString(arr));
    }

}
