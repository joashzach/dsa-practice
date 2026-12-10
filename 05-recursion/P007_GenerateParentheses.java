/*
 * Problem: Generate Parentheses
 * Topic: Recursion
 * Problem Link: https://leetcode.com/problems/generate-parentheses/
 */

/*
 * 1) Brute Force - Generate and Filter.
 *
 *    Intuition: Generate all possible combinations of n opening
 *    and n closing parentheses, then keep only valid combinations.
 *
 *    Algorithm:
 *    1. Generate all possible strings of length 2 * n.
 *    2. Check each string for balanced parentheses.
 *    3. Store only valid combinations.
 *
 *    Time Complexity: O(n * 2^(2n))
 *    Space Complexity: O(n) - Auxiliary space, excluding output
 *
 * 2) Optimal - Using Recursion and Backtracking.
 *
 *    Intuition: Build valid combinations by adding opening and
 *    closing parentheses only when their conditions are satisfied.
 *
 *    Algorithm:
 *    1. If both open and close reach n, add the string to the result.
 *    2. If open < n, add '(' and recursively explore.
 *    3. Backtrack by removing the last character.
 *    4. If close < open, add ')' and recursively explore.
 *    5. Backtrack by removing the last character.
 *
 *    Time Complexity: O(n * C(n)), where C(n) is the nth Catalan number.
 *    Space Complexity: O(n) - Recursion stack and StringBuilder,
 *    excluding output.
 */

import java.util.*;

public class P007_GenerateParentheses {

    // 1) Optimal
    public static List<String> generateParenthesis(int n) {
        List<String> ans = new ArrayList<>();
        StringBuilder sb = new StringBuilder();

        generate(0, 0, n, sb, ans);

        return ans;
    }

    private static void generate(int open, int close, int n,
                                 StringBuilder sb, List<String> ans) {
        if (open == n && close == n) {
            ans.add(sb.toString());
            return;
        }

        // Choose (
        if (open < n) {
            sb.append('(');
            generate(open + 1, close, n, sb, ans);
            sb.deleteCharAt(sb.length() - 1);
        }

        // Choose )
        if (close < open) {
            sb.append(')');
            generate(open, close + 1, n, sb, ans);
            sb.deleteCharAt(sb.length() - 1);
        }
    }
}