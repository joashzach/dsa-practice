
/*
 * Problem: Remove K Digits
 * Topic: String, Greedy, Monotonic Stack
 * Link: https://leetcode.com/problems/remove-k-digits/
 */

/*
 * 1) Optimal - Using Monotonic Stack
 *
 *    Intuition:
 *    Remove larger digits before smaller digits to form the smallest number.
 *    Maintain an increasing sequence of digits using a stack.
 *
 *    Algorithm:
 *    1. Traverse the digits from left to right.
 *    2. Pop larger digits while k > 0.
 *    3. Push the current digit.
 *    4. Remove remaining k digits from the stack.
 *    5. Build the answer, remove trailing zeros, and reverse it.
 *
 *    Time Complexity: O(n)
 *    Space Complexity: O(n)
 */

import java.util.*;

public class P023_RemoveKDigits {

    public static String solveOptimal(String num, int k) {
        Stack<Character> st = new Stack<>();

        for (int i = 0; i < num.length(); i++) {
            char digit = num.charAt(i);

            while (!st.isEmpty() && k > 0 && st.peek() > digit) {
                st.pop();
                k--;
            }

            st.push(digit);
        }

        while (k > 0) {
            st.pop();
            k--;
        }

        if (st.isEmpty()) return "0";

        StringBuilder ans = new StringBuilder();

        while (!st.isEmpty()) {
            ans.append(st.pop());
        }

        while (ans.length() > 0 && ans.charAt(ans.length() - 1) == '0') {
            ans.deleteCharAt(ans.length() - 1);
        }

        ans.reverse();

        return ans.length() == 0 ? "0" : ans.toString();
    }
}
