
/*
 * Problem: Sliding Window Maximum
 * Topic: Arrays, Sliding Window, Monotonic Deque
 * Link: https://leetcode.com/problems/sliding-window-maximum/
 */

/*
 * 1) Brute Force
 *
 *    Intuition:
 *    Check every window of size k and find its maximum element.
 *
 *    Algorithm:
 *    1. Traverse all possible starting positions of the window.
 *    2. Find the maximum element within each window.
 *    3. Store the maximum in the answer array.
 *
 *    Time Complexity: O(n * k)
 *    Space Complexity: O(n - k + 1)
 *
 *
 * 2) Optimal - Using Deque
 *
 *    Intuition:
 *    Maintain a decreasing deque of indices.
 *    The front of the deque always contains the maximum element's index.
 *
 *    Algorithm:
 *    1. Remove indices that are outside the current window.
 *    2. Remove smaller elements from the back.
 *    3. Insert the current index at the back.
 *    4. Once a complete window is formed, add its maximum to the answer.
 *
 *    Time Complexity: O(n)
 *    Space Complexity: O(k)
 */

import java.util.*;

public class P026_SlidingWindowMaximum {

    // 1) Brute Force
    public static int[] solveBrute(int[] nums, int k) {
        int n = nums.length;
        int[] ans = new int[n - k + 1];

        for (int i = 0; i <= n - k; i++) {
            int maxEl = nums[i];

            for (int j = i; j < i + k; j++) {
                maxEl = Math.max(maxEl, nums[j]);
            }

            ans[i] = maxEl;
        }

        return ans;
    }

    // 2) Optimal - Using Deque
    public static int[] solveOptimal(int[] nums, int k) {
        int n = nums.length;
        int[] ans = new int[n - k + 1];

        Deque<Integer> dq = new ArrayDeque<>();
        int idx = 0;

        for (int i = 0; i < n; i++) {

            if (!dq.isEmpty() && dq.peekFirst() <= i - k) {
                dq.pollFirst();
            }

            while (!dq.isEmpty() && nums[dq.peekLast()] <= nums[i]) {
                dq.pollLast();
            }

            dq.offerLast(i);

            if (i >= k - 1) {
                ans[idx++] = nums[dq.peekFirst()];
            }
        }

        return ans;
    }
}