/*
 * Problem: Reverse a Stack
 * Topic: Stack
 * Problem Link: https://takeuforward.org/practice/dsa/reverse-a-stack
 */

/*
 * 1) Brute Force - Using an Array.
 *
 *    Intuition: Store stack elements in an array and push
 *    them back in reverse order.
 *
 *    Algorithm:
 *    1. Pop all elements into an array.
 *    2. Push them back into the stack in the same array order.
 *
 *    Time Complexity: O(n)
 *    Space Complexity: O(n)
 *
 * 2) Optimal - Using Recursion.
 *
 *    Intuition: Use two recursive functions to reverse the stack.
 *    One removes elements recursively, while the other inserts
 *    each removed element at the bottom.
 *
 *    Algorithm:
 *    1. Recursively pop all elements using reverseStack().
 *    2. Once the stack is empty, recursion starts returning.
 *    3. Use insertElement() to recursively reach the bottom
 *       and insert each removed element there.
 *    4. Restore the remaining elements after each insertion.
 *
 *    Time Complexity: O(n^2)
 *    Space Complexity: O(n) - Recursion stack
 */

import java.util.Stack;

public class P005_ReverseAStack {

    // 1) Brute Force
    public static void solveBrute(Stack<Integer> st) {
        int n = st.size();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = st.pop();
        }

        for (int i = 0; i < n; i++) {
            st.push(arr[i]);
        }
    }

    // 2) Optimal
    public static void reverseStack(Stack<Integer> st) {
        if (st.isEmpty()) return;

        int el = st.pop();
        reverseStack(st);
        insertElement(st, el);
    }

    private static void insertElement(Stack<Integer> st, int el) {
        if (st.isEmpty()) {
            st.push(el);
        } else {
            int temp = st.pop();
            insertElement(st, el);
            st.push(temp);
        }
    }
}