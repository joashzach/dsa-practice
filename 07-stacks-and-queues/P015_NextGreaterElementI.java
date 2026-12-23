
/*
 * Problem: Next Greater Element I
 * Topic: Arrays, Stack, Monotonic Stack
 * Link: https://leetcode.com/problems/next-greater-element-i/
 */

/*
 * 1) Brute Force
 *
 *    Intuition:
 *    For every nums1 element, find its position in nums2.
 *    Search towards the right for the first greater element.
 *
 *    Algorithm:
 *    1. Iterate through each element of nums1.
 *    2. Find its index in nums2.
 *    3. Traverse the elements to its right.
 *    4. If a greater element is found, store it in ans.
 *    5. If no greater element exists, store -1.
 *
 *    Time Complexity: O(n * m)
 *    Space Complexity: O(n)
 *
 *
 * 2) Optimal - Using Monotonic Stack
 *
 *    Intuition:
 *    Traverse nums2 from right to left using a stack.
 *    The stack helps find the next greater element in O(1) amortized time.
 *
 *    Algorithm:
 *    1. Create an nge array for nums2.
 *    2. Traverse nums2 from right to left.
 *    3. Pop elements smaller than or equal to nums2[i].
 *    4. If the stack is empty, nge[i] = -1.
 *       Otherwise, nge[i] = stack.peek().
 *    5. Push nums2[i] into the stack.
 *    6. For every element in nums1, find its index
 *       in nums2 and assign the corresponding nge value.
 *
 *    Time Complexity: O(n + m)
 *    Space Complexity: O(m + n)
 */

import java.util.Stack;

public class P015_NextGreaterElementI {

    // 1) Brute Force
    public static int[] solveBrute(int[] nums1, int[] nums2) {
        int[] ans = new int[nums1.length];

        for (int i = 0; i < nums1.length; i++) {
            int j = 0;
            ans[i] = -1;

            while (nums1[i] != nums2[j]) {
                j++;
            }

            for (int k = j + 1; k < nums2.length; k++) {
                if (nums2[k] > nums2[j]) {
                    ans[i] = nums2[k];
                    break;
                }
            }
        }

        return ans;
    }

    // 2) Optimal
    public static int[] solveOptimal(int[] nums1, int[] nums2) {
        int[] nge = new int[nums2.length];
        int[] ans = new int[nums1.length];
        Stack<Integer> st = new Stack<>();

        for (int i = nums2.length - 1; i >= 0; i--) {

            while (!st.isEmpty() && nums2[i] >= st.peek()) {
                st.pop();
            }

            nge[i] = st.isEmpty() ? -1 : st.peek();

            st.push(nums2[i]);
        }

        for (int i = 0; i < nums1.length; i++) {
            int j = 0;

            while (nums1[i] != nums2[j]) {
                j++;
            }

            ans[i] = nge[j];
        }

        return ans;
    }
}
