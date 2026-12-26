
/*
 * Problem: Nearest Smaller Element
 * Topic: Arrays, Stack, Monotonic Stack
 * Link: https://www.interviewbit.com/problems/nearest-smaller-element/
 */

/*
 * 1) Brute Force
 *
 *    Intuition:
 *    For every element, traverse towards its left.
 *    Find the first element smaller than the current element.
 *
 *    Algorithm:
 *    1. Iterate through each element of the array.
 *    2. Traverse from i - 1 towards index 0.
 *    3. If a smaller element is found, store it in ans.
 *    4. If no smaller element exists, store -1.
 *
 *    Time Complexity: O(n^2)
 *    Space Complexity: O(n)
 *
 *
 * 2) Optimal - Using Monotonic Stack
 *
 *    Intuition:
 *    Traverse the array from left to right using a stack.
 *    Pop elements greater than or equal to the current element.
 *
 *    Algorithm:
 *    1. Create an answer array and an empty stack.
 *    2. Iterate through the array from left to right.
 *    3. Pop elements greater than or equal to A[i].
 *    4. If the stack is empty, add -1 to ans.
 *       Otherwise, add stack.peek().
 *    5. Push A[i] into the stack.
 *
 *    Time Complexity: O(n)
 *    Space Complexity: O(n)
 */

import java.util.*;

public class P017_NearestSmallerElement {

    // 1) Brute Force
    public static ArrayList<Integer> solveBrute(ArrayList<Integer> A) {
        ArrayList<Integer> ans = new ArrayList<>();

        for (int i = 0; i < A.size(); i++) {
            int smaller = -1;

            for (int j = i - 1; j >= 0; j--) {
                if (A.get(j) < A.get(i)) {
                    smaller = A.get(j);
                    break;
                }
            }

            ans.add(smaller);
        }

        return ans;
    }

    // 2) Optimal
    public static ArrayList<Integer> solveOptimal(ArrayList<Integer> A) {
        ArrayList<Integer> ans = new ArrayList<>();
        Deque<Integer> st = new ArrayDeque<>();

        for (int i = 0; i < A.size(); i++) {

            while (!st.isEmpty() && A.get(i) <= st.peek()) {
                st.pop();
            }

            if (st.isEmpty()) {
                ans.add(-1);
            } else {
                ans.add(st.peek());
            }

            st.push(A.get(i));
        }

        return ans;
    }
}
