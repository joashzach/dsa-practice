/*
 * Problem: P008 - Implement Min Stack
 * Topic: Stack, Design
 * Problem Link: https://leetcode.com/problems/min-stack/
 */

/*
 * Concept:
 * A Min Stack supports push, pop, top, and getMin operations
 * in constant time.
 *
 *
 * 1) Brute Force - Pair Approach.
 *
 *    Intuition: Store each element along with the minimum
 *    element present in the stack up to that position.
 *
 *    Algorithm:
 *    1. Store [value, minimum] in each stack entry.
 *    2. During push(), calculate the minimum so far.
 *    3. During top(), return the actual value.
 *    4. During getMin(), return the stored minimum.
 *
 *    Time Complexity: O(1) for all operations.
 *    Space Complexity: O(N)
 *
 *
 * 2) Optimal - Mathematical Encoding (Striver).
 *
 *    Intuition: Use a single stack and a separate min variable.
 *    Encode values whenever a new minimum is inserted.
 *
 *    Algorithm:
 *    1. If the new value >= min, push it directly.
 *    2. Otherwise, push 2 * val - min and update min = val.
 *    3. During top(), if top < min, return min.
 *    4. During pop(), if top < min, restore the previous minimum:
 *       previousMin = 2 * min - encoded.
 *
 *    Time Complexity: O(1) for all operations.
 *    Space Complexity: O(N)
 *
 *    Note: Use long to avoid integer overflow.
 */

import java.util.Stack;


// 1) Brute Force - Pair Approach

class P008_MinStackBrute {

    Stack<int[]> st = new Stack<>();

    public P008_MinStackBrute() {

    }

    public void push(int val) {

        if (st.isEmpty()) {
            st.push(new int[]{val, val});
        } 
        else {
            int min = Math.min(val, st.peek()[1]);
            st.push(new int[]{val, min});
        }
    }

    public void pop() {
        st.pop();
    }

    public int top() {
        return st.peek()[0];
    }

    public int getMin() {
        return st.peek()[1];
    }
}


// 2) Optimal - Mathematical Encoding (Striver)

class P008_MinStackOptimal {

    Stack<Long> st = new Stack<>();
    long min;

    public P008_MinStackOptimal() {

    }

    public void push(int val) {

        long value = val;

        if (st.isEmpty()) {
            st.push(value);
            min = value;
        } 
        else if (value >= min) {
            st.push(value);
        } 
        else {
            st.push(2 * value - min);
            min = value;
        }
    }

    public void pop() {

        if (st.isEmpty()) return;

        long x = st.pop();

        if (x < min) {
            min = 2 * min - x;
        }
    }

    public int top() {

        long x = st.peek();

        if (x < min) {
            return (int) min;
        }

        return (int) x;
    }

    public int getMin() {
        return (int) min;
    }
}