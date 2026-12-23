/*
 * Problem: Postfix to Prefix Conversion
 * Topic: Stack, Expression Conversion
 * Problem Link: https://takeuforward.org/practice/dsa/postfix-to-prefix-conversion
 *
 * Steps:
 * 1. Traverse the postfix expression from left to right.
 * 2. If operand, push it onto the stack.
 * 3. If operator, pop two operands.
 * 4. First popped (t2) is the right operand.
 * 5. Second popped (t1) is the left operand.
 * 6. Combine as operator + t1 + t2.
 * 7. Push the combined expression back.
 *
 * Time Complexity: O(N)
 * Space Complexity: O(N)
 */

import java.util.Stack;

class P012_PostfixToPrefix {

    public String postToPre(String postfix) {
        Stack<String> st = new Stack<>();

        for (int i = 0; i < postfix.length(); i++) {
            char ch = postfix.charAt(i);

            if (Character.isLetterOrDigit(ch)) {
                st.push(String.valueOf(ch));
            } else {
                String t2 = st.pop();
                String t1 = st.pop();

                st.push(ch + t1 + t2);
            }
        }

        return st.peek();
    }
}