package leetcode_problems_solutions;

public class leetcode_most_water {
    static int maxArea(int[] h) {
        int maxArea = 0, i = 0, j = h.length - 1;

        while (j > i) {
            if (h[j] > h[i]) {
                maxArea = Math.max(maxArea, area(h, i, j));
                i++;
            } else {
                maxArea = Math.max(maxArea, area(h, i, j));
                j--;
            }
        }
        return maxArea;
    }

    static int area(int[] h, int i, int j) {
        int area = Math.min(h[i], h[j]) * (j - i);
        return area;
    }

    public static void main(String[] args) {
        int[] h = { 2, 1 };

        System.out.println(maxArea(h));
    }
}
