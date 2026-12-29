
/*
 * Problem: Sum of Subarray Ranges
 * Topic: Arrays, Nested Loops, Monotonic Stack
 * Link: https://leetcode.com/problems/sum-of-subarray-ranges/
 */

/*
 * 1) Brute Force
 *
 *    Intuition:
 *    Generate every possible subarray and track its minimum and maximum.
 *    Add the difference between them to the answer.
 *
 *    Algorithm:
 *    1. Fix the starting index of the subarray.
 *    2. Extend the subarray one element at a time.
 *    3. Update the minimum and maximum.
 *    4. Add max - min to the answer.
 *
 *    Time Complexity: O(n^2)
 *    Space Complexity: O(1)
 *
 *
 * 2) Optimal - Using Monotonic Stack
 *
 *    Intuition:
 *    Calculate the contribution of each element as a maximum and minimum.
 *    Subtract the sum of minimums from the sum of maximums.
 *
 *    Algorithm:
 *    1. Find Previous Greater and Next Greater elements.
 *    2. Calculate each element's contribution to subarray maximums.
 *    3. Find Previous Smaller and Next Smaller elements.
 *    4. Calculate each element's contribution to subarray minimums.
 *    5. Return maxSum - minSum.
 *
 *    Time Complexity: O(n)
 *    Space Complexity: O(n)
 */

import java.util.*;

public class P022_SumOfSubarrayRanges {

    // 1) Brute Force
    public static long solveBrute(int[] nums) {
        int n = nums.length;
        long sum = 0;

        for (int i = 0; i < n; i++) {
            int min = nums[i];
            int max = nums[i];

            for (int j = i; j < n; j++) {
                min = Math.min(min, nums[j]);
                max = Math.max(max, nums[j]);

                sum += max - min;
            }
        }

        return sum;
    }

    // 2) Optimal - Using Monotonic Stack
    public static long maxSum(int[] nums) {
        int n = nums.length;

        int[] pge = new int[n];
        Stack<Integer> st1 = new Stack<>();

        for (int i = 0; i < n; i++) {
            while (!st1.isEmpty() && nums[st1.peek()] < nums[i]) {
                st1.pop();
            }

            pge[i] = st1.isEmpty() ? -1 : st1.peek();
            st1.push(i);
        }

        int[] nge = new int[n];
        Stack<Integer> st2 = new Stack<>();

        for (int i = n - 1; i >= 0; i--) {
            while (!st2.isEmpty() && nums[st2.peek()] <= nums[i]) {
                st2.pop();
            }

            nge[i] = st2.isEmpty() ? n : st2.peek();
            st2.push(i);
        }

        long sum = 0;

        for (int i = 0; i < n; i++) {
            long left = i - pge[i];
            long right = nge[i] - i;

            sum += (long) nums[i] * left * right;
        }

        return sum;
    }

    public static long minSum(int[] nums) {
        int n = nums.length;

        int[] pse = new int[n];
        Stack<Integer> st1 = new Stack<>();

        for (int i = 0; i < n; i++) {
            while (!st1.isEmpty() && nums[st1.peek()] > nums[i]) {
                st1.pop();
            }

            pse[i] = st1.isEmpty() ? -1 : st1.peek();
            st1.push(i);
        }

        int[] nse = new int[n];
        Stack<Integer> st2 = new Stack<>();

        for (int i = n - 1; i >= 0; i--) {
            while (!st2.isEmpty() && nums[st2.peek()] >= nums[i]) {
                st2.pop();
            }

            nse[i] = st2.isEmpty() ? n : st2.peek();
            st2.push(i);
        }

        long sum = 0;

        for (int i = 0; i < n; i++) {
            long left = i - pse[i];
            long right = nse[i] - i;

            sum += (long) nums[i] * left * right;
        }

        return sum;
    }

    public static long solveOptimal(int[] nums) {
        return maxSum(nums) - minSum(nums);
    }
}
