
/*
 * Problem: Maximal Rectangle
 * Topic: Arrays, Dynamic Programming, Monotonic Stack
 * Link: https://leetcode.com/problems/maximal-rectangle/
 */

/*
 * 1) Brute Force:
 *    Not included.
 *
 * 2) Optimal - Using Prefix Sum and Monotonic Stack
 *
 *    Intuition:
 *    Convert each row into histogram heights using prefix accumulation.
 *    Find the largest rectangle in each histogram and track the maximum.
 *
 *    Algorithm:
 *    1. Calculate consecutive ones above each cell.
 *    2. Treat every row as a histogram.
 *    3. Find the largest histogram rectangle for each row.
 *    4. Return the maximum area.
 *
 *    Time Complexity: O(n * m)
 *    Space Complexity: O(n * m)
 */

import java.util.*;

public class P025_MaximalRectangle {

    public static int largestHistogram(int[] heights) {
        int n = heights.length;
        int maxArea = 0;
        Stack<Integer> st = new Stack<>();

        for (int i = 0; i < n; i++) {
            while (!st.isEmpty() && heights[st.peek()] >= heights[i]) {
                int el = st.pop();
                int nse = i;
                int pse = st.isEmpty() ? -1 : st.peek();

                maxArea = Math.max(maxArea,
                    heights[el] * (nse - pse - 1));
            }

            st.push(i);
        }

        while (!st.isEmpty()) {
            int el = st.pop();
            int nse = n;
            int pse = st.isEmpty() ? -1 : st.peek();

            maxArea = Math.max(maxArea,
                heights[el] * (nse - pse - 1));
        }

        return maxArea;
    }

    public static int solveOptimal(char[][] matrix) {
        int n = matrix.length;
        int m = matrix[0].length;
        int maxArea = 0;

        int[][] pSum = new int[n][m];

        // Calculate matrix using Prefix Sum
        for (int j = 0; j < m; j++) {
            int sum = 0;

            for (int i = 0; i < n; i++) {
                if (matrix[i][j] == '0') {
                    sum = 0;
                } else {
                    sum++;
                }

                pSum[i][j] = sum;
            }
        }

        for (int i = 0; i < n; i++) {
            maxArea = Math.max(maxArea, largestHistogram(pSum[i]));
        }

        return maxArea;
    }
}
