/*
 * Problem: Word Break
 * Topic: Recursion / Backtracking
 * Problem Link: https://leetcode.com/problems/word-break/
 */

/*
 * 1) Brute Force - Using Recursion and Backtracking.
 *
 *    Intuition: Try every possible substring starting from the
 *    current index. If a substring exists in the dictionary,
 *    recursively check whether the remaining string can be segmented.
 *
 *    Algorithm:
 *    1. Start recursion from index 0.
 *    2. If index reaches the string length, return true.
 *    3. Generate all possible substrings starting from index.
 *    4. If a substring exists in the dictionary, recursively
 *       check the remaining string from index i + 1.
 *    5. If any recursive call returns true, return true.
 *    6. If no partition works, return false.
 *
 *    Time Complexity: Exponential - O(2^n).
 *    Space Complexity: O(n) - Recursion stack.
 *
 *    Note: This approach results in TLE due to repeated
 *    calculations of the same subproblems.
 */

/*
 * 2) Better - Using Recursion and Memoization.
 *
 *    Memoization: Store previously calculated results so that
 *    the same subproblem does not need to be solved again.
 *
 *    Algorithm:
 *    1. Initialize a Boolean array memo of size n.
 *    2. Start recursion from index 0.
 *    3. If index reaches the string length, return true.
 *    4. If memo[ind] is not null, return the stored result.
 *    5. Generate all possible substrings starting from index.
 *    6. If a substring exists in the dictionary, recursively
 *       check the remaining string from index i + 1.
 *    7. If any recursive call returns true, store true in memo[ind]
 *       and return true.
 *    8. If no partition works, store false in memo[ind]
 *       and return false.
 *
 *    Time Complexity: O(n^3) - O(n^2) substring checks,
 *    with O(n) cost for substring creation.
 *    Space Complexity: O(n) - Memoization array and recursion stack.
 * 
 *    Note: Optimal involves Dynamic Porgramming
 */

import java.util.*;

public class P022_WordBreak {

    // 1) Brute Force
    public static boolean wordBreakBruteForce(String s, List<String> wordDict) {
        return checkBruteForce(s, wordDict, 0);
    }

    private static boolean checkBruteForce(String s, List<String> wordDict,
        int ind) {

        // Base case
        if (ind == s.length()) {
            return true;
        }

        for (int i = ind; i < s.length(); i++) {

            // Check whether the current substring exists in the dictionary
            if (wordDict.contains(s.substring(ind, i + 1))) {

                // Recursively check the remaining string
                if (checkBruteForce(s, wordDict, i + 1)) {
                    return true;
                }
            }
        }

        return false;
    }

    // 2) Better - Recursion + Memoization
    public static boolean wordBreak(String s, List<String> wordDict) {
        Boolean[] memo = new Boolean[s.length()];

        return check(s, wordDict, 0, memo);
    }

    private static boolean check(String s, List<String> wordDict,
        int ind, Boolean[] memo) {

        // Base case
        if (ind == s.length()) {
            return true;
        }

        // Check if the result is already calculated
        if (memo[ind] != null) {
            return memo[ind];
        }

        for (int i = ind; i < s.length(); i++) {

            // Check whether the current substring exists in the dictionary
            if (wordDict.contains(s.substring(ind, i + 1))) {

                // Recursively check the remaining string
                if (check(s, wordDict, i + 1, memo)) {
                    memo[ind] = true;
                    return true;
                }
            }
        }

        memo[ind] = false;
        return false;
    }
}