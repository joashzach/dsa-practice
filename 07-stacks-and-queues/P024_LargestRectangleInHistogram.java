
/*
 * Problem: Largest Rectangle in Histogram
 * Topic: Arrays, Monotonic Stack
 * Link: https://leetcode.com/problems/largest-rectangle-in-histogram/
 */

/*
 * 1) Brute Force - Using NSE and PSE
 *
 *    Intuition:
 *    For every bar, find the nearest smaller element on both sides.
 *    Use these boundaries to calculate the maximum rectangle area.
 *
 *    Algorithm:
 *    1. Find PSE by traversing left to right.
 *    2. Find NSE by traversing right to left.
 *    3. Calculate the width using NSE - PSE - 1.
 *    4. Update the maximum area.
 *
 *    Time Complexity: O(n^2)
 *    Space Complexity: O(n)
 *
 *
 * 2) Optimal - Using Monotonic Stack
 *
 *    Intuition:
 *    We calculate pse like normal but only when el at st.peek() > than current el, we pop 
 *    st.peek() and calc area for el at st.peek() by using current ind as nse and pse is 
 *    -1 if stack is empty or st.peek() [usual pse]
 *
 *    Algorithm:
 *    1. Traverse the histogram from left to right.
 *    2. Pop bars greater than or equal to the current bar.
 *    3. Calculate their rectangle areas using the current index as NSE.
 *    4. Process remaining stack elements using n as NSE.
 *    5. Return the maximum area.
 *
 *    Time Complexity: O(n)
 *    Space Complexity: O(n)
 */

import java.util.*;

public class P024_LargestRectangleInHistogram {

    // 1) Brute Force - Using NSE and PSE
    public static int solveBrute(int[] heights) {
        int n = heights.length;

        int[] pse = new int[n];
        int[] nse = new int[n];
        
        // PSE
        for (int i = 0; i < n; i++) {
            int j = i - 1;

            while (j >= 0 && heights[j] >= heights[i]) {
                j--;
            }

            pse[i] = j;
        }

        // NSE  
        for (int i = 0; i < n; i++) {
            int j = i + 1;

            while (j < n && heights[j] >= heights[i]) {
                j++;
            }

            nse[i] = j;
        }

        int maxArea = 0;

        for (int i = 0; i < n; i++) {
            maxArea = Math.max(maxArea,
                heights[i] * (nse[i] - pse[i] - 1));
        }

        return maxArea;
    }

    // 2) Optimal - Using Monotonic Stack
    public static int solveOptimal(int[] heights) {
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
}
