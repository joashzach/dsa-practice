
/*
 * Problem: Next Greater Element II
 * Topic: Arrays, Stack, Monotonic Stack
 * Link: https://leetcode.com/problems/next-greater-element-ii/
 */

/*
 * 1) Brute Force
 *
 *    Intuition:
 *    For every element, traverse the circular array to its right.
 *    Find the first greater element or return -1 if none exists.
 *
 *    Algorithm:
 *    1. Iterate through each index i.
 *    2. Initialize j = (i + 1) % n.
 *    3. Traverse the array circularly until j == i.
 *    4. If nums[j] > nums[i], store nums[j] and break.
 *    5. If no greater element is found, store -1.
 *
 *    Time Complexity: O(n^2)
 *    Space Complexity: O(n)
 *
 *
 * 2) Optimal - Using Monotonic Stack
 *
 *    Intuition:
 *    Traverse the circular array twice from right to left.
 *    Use a monotonic decreasing stack to find the next greater element.
 *
 *    Algorithm:
 *    1. Create an answer array and an empty stack.
 *    2. Traverse from 2*n - 1 down to 0.
 *    3. Use i % n to simulate circular traversal.
 *    4. Pop elements smaller than or equal to nums[i % n].
 *    5. For indices i < n, store the stack top or -1.
 *    6. Push nums[i % n] into the stack.
 *
 *    Time Complexity: O(n)
 *    Space Complexity: O(n)
 */

import java.util.Stack;

public class P016_NextGreaterElementII {

    // 1) Brute Force
    public static int[] solveBrute(int[] nums) {
        int n = nums.length;
        int[] ans = new int[n];

        for (int i = 0; i < n; i++) {
            int j = (i + 1) % n;
            ans[i] = -1;

            while (j != i) {
                if (nums[j] > nums[i]) {
                    ans[i] = nums[j];
                    break;
                }

                j = (j + 1) % n;
            }
        }

        return ans;
    }

    // 2) Optimal
    public static int[] solveOptimal(int[] nums) {
        int n = nums.length;
        int[] ans = new int[n];
        Stack<Integer> st = new Stack<>();

        for (int i = 2 * n - 1; i >= 0; i--) {

            while (!st.isEmpty() && st.peek() <= nums[i % n]) {
                st.pop();
            }

            if (i < n) {
                ans[i] = st.isEmpty() ? -1 : st.peek();
            }

            st.push(nums[i % n]);
        }

        return ans;
    }
}
