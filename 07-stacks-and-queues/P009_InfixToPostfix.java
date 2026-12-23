/*
 * Problem: P008 - Infix to Postfix Conversion
 * Topic: Stack, Expression Conversion
 * Problem Link: https://takeuforward.org/plus/dsa/problems/infix-to-postfix
 *
 * Operator Precedence:
 * ^       -> 3
 * * , /   -> 2
 * + , -   -> 1
 *
 * Associativity:
 * ^ is right-associative.
 * +, -, *, / are left-associative.
 *
 * Special Case for ^:
 * When operators have equal priority, do not pop the
 * existing ^ if the current operator is also ^.
 * This preserves right associativity.
 *
 * Example:
 * Infix: 2^3^2
 * Postfix: 232^^
 * Meaning: 2^(3^2), NOT (2^3)^2.
 *
 * Time Complexity: O(N)
 * Space Complexity: O(N)
 */

import java.util.Stack;

class P009_InfixToPostfix {

    public int priority(char ch) {
        if (ch == '^') return 3;
        else if (ch == '*' || ch == '/') return 2;
        else if (ch == '+' || ch == '-') return 1;
        else return -1;
    }

    public String infixToPostfix(String s) {
        Stack<Character> st = new Stack<>();
        StringBuilder ans = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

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
                st.pop(); // for final '('
            }

            else {
                while (!st.isEmpty() && st.peek() != '(' &&
                       (priority(st.peek()) > priority(ch) ||
                       (priority(st.peek()) == priority(ch) && ch != '^'))) {
                    ans.append(st.pop());
                }
                st.push(ch);
            }
        }

        while (!st.isEmpty()) {
            ans.append(st.pop());
        }

        return ans.toString();
    }
}