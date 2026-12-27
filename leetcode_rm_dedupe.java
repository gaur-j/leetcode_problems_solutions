package leetcode_problems_solutions;

import java.util.*;

public class leetcode_rm_dedupe {
    static int dedupe(int[] a) {
        if (a.length == 0)
            return 0;

        int r = 1, w = 1;

        while (r < a.length) {
            if (a[w - 1] != a[r]) {
                a[w++] = a[r];
            }
            r++;
        }

        return w;
    }

    public static void main(String[] args) {
        int arr[] = { 1, 1, 2, 3, 3, 4, 4, 6 };

        System.out.println(dedupe(arr) + " " + Arrays.toString(arr));
    }
}
