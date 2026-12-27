
/*
 * Problem: Sum of Subarray Minimums
 * Topic: Arrays, Stack, Monotonic Stack
 * Link: https://leetcode.com/problems/sum-of-subarray-minimums/
 */

/*
 * 1) Brute Force
 *
 *    Intuition:
 *    Generate every possible subarray and maintain its minimum.
 *    Add the minimum of each subarray to the sum.
 *
 *    Algorithm:
 *    1. Fix the starting index.
 *    2. Extend the subarray using the inner loop.
 *    3. Update the minimum element.
 *    4. Add the minimum to the sum using modulo.
 *
 *    Time Complexity: O(n^2)
 *    Space Complexity: O(1)
 *
 *    Note: Gives TLE for large test cases.
 *
 *
 * 2) Optimal - Using Monotonic Stack
 *
 *    Intuition:
 *    Find how many subarrays consider each element as their minimum.
 *    Add each element's total contribution to the answer.
 *
 *    Algorithm:
 *    1. Find Previous Smaller Element (PSE).
 *    2. Find Next Smaller Element (NSE).
 *    3. Calculate left and right contribution counts.
 *    4. Add arr[i] * left * right to the sum.
 *
 *    Time Complexity: O(n)
 *    Space Complexity: O(n)
 */

import java.util.*;

public class P020_SumOfSubarrayMinimums {

    // 1) Brute Force
    public static int solveBrute(int[] arr) {
        long sum = 0;
        int mod = 1_000_000_007;

        for (int i = 0; i < arr.length; i++) {
            int min = Integer.MAX_VALUE;

            for (int j = i; j < arr.length; j++) {
                min = Math.min(min, arr[j]);
                sum = (sum + min) % mod;
            }
        }

        return (int) sum;
    }

    // 2) Optimal - Using Monotonic Stack

    // Find Previous Smaller Element (PSE)
    public static int[] findPSE(int[] arr) {
        int n = arr.length;
        int[] pse = new int[n];
        Stack<Integer> st = new Stack<>();

        for (int i = 0; i < n; i++) {
            while (!st.isEmpty() && arr[st.peek()] > arr[i]) {
                st.pop();
            }

            pse[i] = st.isEmpty() ? -1 : st.peek();
            st.push(i);
        }

        return pse;
    }

    // Find Next Smaller Element (NSE)
    public static int[] findNSE(int[] arr) {
        int n = arr.length;
        int[] nse = new int[n];
        Stack<Integer> st = new Stack<>();

        for (int i = n - 1; i >= 0; i--) {
            while (!st.isEmpty() && arr[st.peek()] >= arr[i]) {
                st.pop();
            }

            nse[i] = st.isEmpty() ? n : st.peek();
            st.push(i);
        }

        return nse;
    }

    public static int solveOptimal(int[] arr) {
        int n = arr.length;
        int mod = 1_000_000_007;

        int[] pse = findPSE(arr);
        int[] nse = findNSE(arr);

        long sum = 0;

        for (int i = 0; i < n; i++) {
            long left = i - pse[i];
            long right = nse[i] - i;

            sum = (sum + (long) arr[i] * left * right) % mod;
        }

        return (int) sum;
    }
}
