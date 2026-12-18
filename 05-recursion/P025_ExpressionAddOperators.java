/*
 * Problem: Expression Add Operators
 * Topic: Backtracking, Recursion, Strings
 * Problem Link: https://leetcode.com/problems/expression-add-operators/
 */

/*
 * 1) Optimal - Using Backtracking.
 *
 *    Intuition: Generate all possible expressions by inserting
 *    '+', '-', and '*' between digits. Maintain the current
 *    result and previous operand to handle operator precedence.
 *
 *    Algorithm:
 *    1. Start recursion with index = 0, value = 0 and prev = 0.
 *    2. Generate all possible numbers from the current index.
 *    3. Avoid numbers with leading zeros.
 *    4. For the first number, add it directly to the expression.
 *    5. For subsequent numbers, explore '+', '-' and '*'.
 *    6. For multiplication, undo the previous operand and add
 *       the multiplied value to handle operator precedence.
 *    7. If all digits are processed and value == target,
 *       add the expression to the answer.
 *
 *    Time Complexity: O(4^n) approximately, where n is the
 *                     length of the input string.
 *    Space Complexity: O(n) auxiliary recursion space,
 *                      excluding the answer list.
 */

import java.util.ArrayList;
import java.util.List;

public class P025_ExpressionAddOperators {

    // 1) Optimal
    public static List<String> addOperators(String num, int target) {
        List<String> ans = new ArrayList<>();

        solve(num, target, 0, 0, 0, "", ans);

        return ans;
    }

    public static void solve(String num, int target, int index,
                             long value, long prev,
                             String expression, List<String> ans) {

        if (index == num.length()) {
            if (value == target) {
                ans.add(expression);
            }
            return;
        }

        for (int i = index; i < num.length(); i++) {

            if (i > index && num.charAt(index) == '0')
                break;

            String str = num.substring(index, i + 1);
            long curr = Long.parseLong(str);

            if (index == 0) {
                solve(num, target, i + 1, curr, curr, str, ans);
            }

            else {

                // Addition
                solve(num, target, i + 1,
                      value + curr, curr,
                      expression + "+" + str, ans);

                // Subtraction
                solve(num, target, i + 1,
                      value - curr, -curr,
                      expression + "-" + str, ans);

                // Multiplication
                solve(num, target, i + 1,
                      value - prev + (prev * curr), prev * curr,
                      expression + "*" + str, ans);
            }
        }
    }
}