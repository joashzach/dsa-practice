/*
 * Problem: Letter Combinations of a Phone Number
 * Topic: Recursion / Backtracking
 * Problem Link: https://leetcode.com/problems/letter-combinations-of-a-phone-number/
 */

/*
 * 1) Optimal - Using Recursion and Backtracking.
 *
 *    Intuition: Each digit maps to multiple letters.
 *    For every digit, explore all possible letters mapped to it
 *    and recursively build all possible combinations.
 *
 *    Algorithm:
 *    1. Create a mapping of digits from 0 to 9 to their letters.
 *    2. Initialize an empty current string.
 *    3. Start recursion from index 0.
 *    4. If index reaches the length of digits, add current
 *       to ans and return.
 *    5. Get the letters mapped to the current digit.
 *    6. Iterate through each mapped letter:
 *       - Append the current letter to current.
 *       - Recursively explore the next digit.
 *       - Backtrack by removing the last character.
 *
 *    Time Complexity: O(4^n * n) - At most 4 choices per digit,
 *    and each combination takes O(n) to construct.
 *    Space Complexity: O(n) - Recursion stack and current string,
 *    excluding the answer list.
 */

import java.util.*;

public class P017_LetterCombinationsOfPhoneNumber {

    // 1) Optimal
    public static List<String> letterCombinations(String digits) {
        List<String> ans = new ArrayList<>();

        if (digits == null || digits.isEmpty()) {
            return ans;
        }

        String[] mapping = {
            "", "", "abc", "def", "ghi",
            "jkl", "mno", "pqrs", "tuv", "wxyz"
        };

        StringBuilder current = new StringBuilder();

        generate(digits, mapping, ans, current, 0);

        return ans;
    }

    private static void generate(String digits, String[] mapping,
        List<String> ans, StringBuilder current, int index) {

        // Base case
        if (index == digits.length()) {
            ans.add(current.toString());
            return;
        }

        // Get letters mapped to the current digit
        int digit = digits.charAt(index) - '0';
        String letters = mapping[digit];

        for (int i = 0; i < letters.length(); i++) {

            // Choice: Include the current letter
            current.append(letters.charAt(i));

            generate(digits, mapping, ans, current, index + 1);

            // Backtrack
            current.deleteCharAt(current.length() - 1);
        }
    }

}