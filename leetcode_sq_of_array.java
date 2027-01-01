package leetcode_problems_solutions;

import java.util.*;

public class leetcode_sq_of_array {
    static int[] squares(int[] a) {
        int res[] = new int[a.length];
        int i = 0, j = a.length - 1, k = res.length - 1;

        while (i <= j) {
            if (Math.abs(a[i]) < Math.abs(a[j])) {
                res[k--] = a[j] * a[j];
                j--;
            } else {
                res[k--] = a[i] * a[i];
                i++;
            }
        }

        return res;
    }

    public static void main(String[] args) {
        int arr[] = { -7, -1, 2, 3, 11 };

        System.out.println(Arrays.toString(squares(arr)));
    }
}
