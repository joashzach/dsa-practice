/*
 * Problem: Postfix to Infix Conversion
 * Topic: Stack, Expression Conversion
 * Problem Link: https://www.hackerrank.com/contests/ds-day-10/challenges/ques-14-d10/problem
 *
 * Steps:
 * 1. Traverse from left to right.
 * 2. If operand, push it onto the stack.
 * 3. If operator, pop two operands.
 * 4. Combine as (t1 + operator + t2).
 * 5. Push the combined expression back.
 *
 * Time Complexity: O(N)
 * Space Complexity: O(N)
 */

import java.util.Stack;

class P013_PostfixToInfix {

    public String postfixToInfix(String s) {
        Stack<String> st = new Stack<>();

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (Character.isLetterOrDigit(ch)) {
                st.push(String.valueOf(ch));
            } else {
                String t2 = st.pop();
                String t1 = st.pop();

                st.push("(" + t1 + ch + t2 + ")");
            }
        }

        return st.peek();
    }
}