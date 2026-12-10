/*
 * Problem: Sort a Stack
 * Topic: Stack
 * Problem Link: https://www.geeksforgeeks.org/problems/sort-a-stack/1
 */

/*
 * 1) Brute Force - Using an Array.
 *
 *    Intuition: Store stack elements in an array, sort them,
 *    and push them back into the stack.
 *
 *    Algorithm:
 *    1. Pop all elements into an array.
 *    2. Sort the array in ascending order.
 *    3. Push elements back into the stack.
 *
 *    Time Complexity: O(n log n)
 *    Space Complexity: O(n)
 *
 * 2) Optimal - Using Recursion.
 *
 *    Intuition: Recursively sort the remaining stack and
 *    place each removed element in its correct position.
 *
 *    Algorithm:
 *    1. Remove the top element from the stack until stack is empty.
 *    2. Recursively sort the remaining elements.
 *    3. Insert the removed element into its correct position:
 *       - If the stack is empty or its top is smaller than
 *         or equal to the element, push it.
 *       - Otherwise, temporarily remove the top element,
 *         insert recursively, and restore the removed element.
 *
 *    Time Complexity: O(n^2)
 *    Space Complexity: O(n) - Recursion stack
 */

import java.util.*;

public class P004_SortAStack {

    // 1) Brute Force
    public static void solveBrute(Stack<Integer> st) {
        int n = st.size();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = st.pop();
        }

        Arrays.sort(arr);

        for (int i = 0; i < n; i++) {
            st.push(arr[i]);
        }
    }

    // 2) Optimal
    public static void solveOptimal(Stack<Integer> st) {
        if (st.isEmpty()) return;

        int el = st.pop();
        solveOptimal(st);
        insertSorted(st, el);
    }

    private static void insertSorted(Stack<Integer> st, int el) {
        if (st.isEmpty() || st.peek() <= el) {
            st.push(el);
        } else {
            int temp = st.pop();
            insertSorted(st, el);
            st.push(temp);
        }
    }
}