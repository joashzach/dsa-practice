/*
 * Problem: Prefix to Postfix Conversion
 * Topic: Stack, Expression Conversion
 * Problem Link: https://takeuforward.org/practice/dsa/prefix-to-postfix-conversion
 *
 * Steps:
 * 1. Traverse the prefix expression from right to left.
 * 2. If operand, push it onto the stack.
 * 3. If operator, pop two operands.
 * 4. First popped (t2) forms the left operand.
 * 5. Second popped (t1) forms the right operand.
 * 6. Combine as t1 + t2 + operator.
 * 7. Push the combined expression back.
 *
 * Time Complexity: O(N)
 * Space Complexity: O(N)
 */

import java.util.Stack;

class P011_PrefixToPostfix {

    public String prefixToPostfix(String s) {
        Stack<String> st = new Stack<>();

        for (int i = s.length() - 1; i >= 0; i--) {
            char ch = s.charAt(i);

            if (Character.isLetterOrDigit(ch)) {
                st.push(String.valueOf(ch));
            } else {
                String t2 = st.pop();
                String t1 = st.pop();

                st.push(t1 + t2 + ch);
            }
        }

        return st.peek();
    }
}