/*
 * Problem: Infix to Prefix Conversion
 * Topic: Stack, Expression Conversion
 * Problem Link: https://takeuforward.org/practice/dsa/infix-to-prefix-conversion
 *
 * Steps:
 * 1. Reverse the infix expression.
 * 2. Swap '(' with ')' and ')' with '('.
 * 3. Convert the modified expression to postfix with controlled conditions.
 * 4. Reverse the postfix expression to get prefix.
 *
 * Important Difference from Infix to Postfix:
 *
 * Postfix:
 * (priority(st.peek()) == priority(ch) && ch != '^')
 *
 * Prefix:
 * (priority(st.peek()) == priority(ch) && ch == '^')
 *
 * Why?
 * Reversing the infix expression reverses associativity.
 * Therefore, the equal-priority condition for ^ is reversed.
 *
 * Example:
 * Infix:  A^B^C
 * Prefix: ^A^BC
 *
 * Time Complexity: O(N)
 * Space Complexity: O(N)
 */

import java.util.Stack;

class P014_InfixToPrefix {

    public int priority(char ch) {
        if (ch == '^') return 3;
        else if (ch == '*' || ch == '/') return 2;
        else if (ch == '+' || ch == '-') return 1;
        else return -1;
    }

    public String infixToPrefix(String s) {

        Stack<Character> st = new Stack<>();
        StringBuilder ans = new StringBuilder();

        // Step 1: Reverse the infix expression
        StringBuilder rev = new StringBuilder(s).reverse();

        // Step 2: Swap opening and closing brackets
        for (int i = 0; i < rev.length(); i++) {
            if (rev.charAt(i) == '(') {
                rev.setCharAt(i, ')');
            } else if (rev.charAt(i) == ')') {
                rev.setCharAt(i, '(');
            }
        }

        // Step 3: Convert modified expression to postfix
        for (int i = 0; i < rev.length(); i++) {

            char ch = rev.charAt(i);

            if (Character.isLetterOrDigit(ch)) {
                ans.append(ch);
            }

            else if (ch == '(') {
                st.push(ch);
            }

            else if (ch == ')') {
                while (!st.isEmpty() && st.peek() != '(') {
                    ans.append(st.pop());
                }
                st.pop();
            }

            else {
                while (!st.isEmpty() && st.peek() != '(' &&
                       (priority(st.peek()) > priority(ch) ||
                       (priority(st.peek()) == priority(ch) && ch == '^'))) {

                    ans.append(st.pop());
                }

                st.push(ch);
            }
        }

        // Pop remaining operators
        while (!st.isEmpty()) {
            ans.append(st.pop());
        }

        // Step 4: Reverse postfix to get prefix
        return ans.reverse().toString();
    }
}