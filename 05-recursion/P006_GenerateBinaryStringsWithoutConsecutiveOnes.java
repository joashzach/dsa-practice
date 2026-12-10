/*
 * Problem: Generate Binary Strings Without Consecutive 1s
 * Topic: Recursion
 * Problem Link: https://takeuforward.org/practice/dsa/generate-binary-strings-without-consecutive-1s
 */

/*
 * 1) Brute Force - Generate and Filter.
 *
 *    Intuition: Generate all possible binary strings and
 *    keep only those without consecutive 1s.
 *
 *    Algorithm:
 *    1. Generate all binary strings of length n.
 *    2. Check each string for consecutive 1s.
 *    3. Store only valid strings.
 *
 *    Time Complexity: O(n * 2^n)
 *    Space Complexity: O(n * 2^n) - Output and generated strings
 *
 * 2) Optimal - Using Recursion and Backtracking.
 *
 *    Intuition: Build strings one character at a time while
 *    avoiding consecutive 1s.
 *
 *    Algorithm:
 *    1. If the current string reaches length n, add it to the result.
 *    2. Append 0 and recursively explore the next position. 
 *    3. Remove the last character to backtrack.
 *       (Eg: 000, then remove -> 00 then append 1 -> 001)
 *    4. If the previous character is not 1, append 1 and
 *       recursively explore the next position.
 *    5. Remove the last character to backtrack.
 *
 *    Time Complexity: O(n * F(n)), where F(n) is the number
 *    of valid binary strings.
 *    Space Complexity: O(n) - Recursion stack and StringBuilder,
 *    excluding the output.
 */

import java.util.*;

public class P006_GenerateBinaryStringsWithoutConsecutiveOnes {

    // 1) Optimal
    public static List<String> generateBinaryStrings(int n) {
        List<String> ans = new ArrayList<>();
        generate(0, n, false, new StringBuilder(), ans);
        return ans;
    }

    private static void generate(int index, int n, boolean prev,
                                 StringBuilder sb, List<String> ans) {
        if (index == n) {
            ans.add(sb.toString());
            return;
        }

        // Choose 0
        sb.append('0');
        generate(index + 1, n, false, sb, ans);
        sb.deleteCharAt(sb.length() - 1);

        // Choose 1 only if the previous character is not 1
        if (!prev) {
            sb.append('1');
            generate(index + 1, n, true, sb, ans);
            sb.deleteCharAt(sb.length() - 1);
        }
    }
}