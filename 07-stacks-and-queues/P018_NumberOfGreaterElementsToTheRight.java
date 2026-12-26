
/*
 * Problem: Number of Greater Elements to the Right
 * Topic: Arrays, Stack, Fenwick Tree (BIT)
 * Link: https://takeuforward.org/practice/dsa/number-of-greater-elements-to-the-right
 */

/*
 * 1) Brute Force - Using Stack
 *
 *    Intuition:
 *    For every query, push all elements to its right into a stack.
 *    Pop and count elements strictly greater than the current element.
 *
 *    Algorithm:
 *    1. Iterate through each query index.
 *    2. Push all elements to its right into a stack.
 *    3. Pop elements and compare them with arr[ind].
 *    4. Increment count whenever an element is greater.
 *    5. Add the count to the answer.
 *
 *    Time Complexity: O(n * q)
 *    Space Complexity: O(n)
 *
 *
 * 2) Optimal:
 *    Uses Fenwick Tree (Binary Indexed Tree / BIT).
 */

import java.util.*;

public class P018_NumberOfGreaterElementsToTheRight {

    // 1) Brute Force - Using Stack
    public static List<Integer> solveBrute(int[] arr, int[] indices) {
        List<Integer> ans = new ArrayList<>();

        for (int i = 0; i < indices.length; i++) {
            Stack<Integer> st = new Stack<>();
            int ind = indices[i];

            for (int j = arr.length - 1; j > ind; j--) {
                st.push(arr[j]);
            }

            int count = 0;

            while (!st.isEmpty()) {
                if (st.pop() > arr[ind]) {
                    count++;
                }
            }

            ans.add(count);
        }

        return ans;
    }
}
