/*
 * Problem: Prefix to Infix Conversion
 * Topic: Stack, Expression Conversion
 * Problem Link: https://takeuforward.org/practice/dsa/prefix-to-infix-conversion
 *
 * Steps:
 * 1. Traverse the prefix expression from right to left.
 * 2. If operand, push it onto the stack.
 * 3. If operator, pop two operands.
 * 4. First popped element (t1) forms the beginning of the expression.
 * 5. Second popped element (t2) forms the remaining/right part.
 * 6. Combine as (t1 + operator + t2).
 * 7. Push the combined expression back.
 *
 * Time Complexity: O(N)
 * Space Complexity: O(N)
 */

import java.util.Stack;

class P010_PrefixToInfix {

    public String prefixToInfix(String s) {
        Stack<String> st = new Stack<>();

        for (int i = s.length() - 1; i >= 0; i--) {
            char ch = s.charAt(i);

            if (Character.isLetterOrDigit(ch)) {
                st.push(String.valueOf(ch));
            } else {
                String t1 = st.pop();
                String t2 = st.pop();

                st.push("(" + t1 + ch + t2 + ")");
            }
        }

        return st.peek();
    }
}