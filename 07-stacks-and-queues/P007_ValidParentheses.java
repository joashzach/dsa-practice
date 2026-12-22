/*
 * Problem: P007 - Valid Parentheses
 * Topic: Stack, String
 * Problem Link: https://leetcode.com/problems/valid-parentheses/
 */

/*
 * Concept:
 * A string is valid if every opening bracket has a matching
 * closing bracket in the correct order.
 *
 * 1) Optimal - Using Stack.
 *
 *    Intuition: Use a stack to match opening and closing brackets.
 *
 *    Algorithm:
 *    1. Push every opening bracket onto the stack.
 *    2. For a closing bracket, check whether the stack is empty.
 *    3. Pop the top element and check if it matches.
 *    4. Return false if brackets do not match.
 *    5. Finally, check whether the stack is empty.
 *
 *    Time Complexity: O(N)
 *    Space Complexity: O(N)
 */

import java.util.Stack;

class P007_ValidParentheses {

    public boolean isValid(String s) {

        Stack<Character> st = new Stack<>();

        for (int i = 0; i < s.length(); i++) {

            char ch = s.charAt(i);

            if (ch == '(' || ch == '{' || ch == '[')
                st.push(ch);

            else {
                if (st.isEmpty()) return false;

                char top = st.pop();

                if (ch == ')' && top != '(') return false;
                if (ch == '}' && top != '{') return false;
                if (ch == ']' && top != '[') return false;
            }
        }

        return st.isEmpty();
    }
}