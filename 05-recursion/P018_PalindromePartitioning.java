/*
 * Problem: Palindrome Partitioning
 * Topic: Recursion / Backtracking
 * Problem Link: https://leetcode.com/problems/palindrome-partitioning/
 */

/*
 * 1) Brute Force - Generate All Possible Substrings.
 *
 *    Intuition: Generate all possible substrings and check whether
 *    each substring is a palindrome. Use valid palindromes to
 *    generate all possible partitions.
 *
 *    Algorithm:
 *    1. Generate all possible substrings.
 *    2. Check whether each substring is a palindrome.
 *    3. Generate all possible partitions using valid palindromes.
 *    4. Store all valid partitions in ans.
 *
 *    Time Complexity: O(n * 2^n) - Generating all possible
 *    partitions with palindrome checking.
 *    Space Complexity: O(n) - Recursion stack and current list,
 *    excluding the answer list.
 */

/*
 * 2) Optimal - Using Recursion and Backtracking.
 *
 *    Intuition: Starting from the current index, try every possible
 *    substring and check whether it is a palindrome.
 *
 *    If the substring is a palindrome, add it to current and
 *    recursively explore the remaining part of the string.
 *
 *    Algorithm:
 *    1. Start recursion from index 0.
 *    2. If index reaches the string length, add a copy of current to ans.
 *    3. Iterate through all possible ending indices.
 *    4. If the substring is a palindrome:
 *       - Add it to current.
 *       - Recursively explore from index i + 1.
 *       - Backtrack by removing the last substring.
 *
 *    Time Complexity: O(n * 2^n) - There are O(2^n) possible
 *    partitions, and palindrome checking takes O(n) per partition.
 *    Space Complexity: O(n) - Recursion stack and current list,
 *    excluding the answer list.
 */

import java.util.*;

public class P018_PalindromePartitioning {

    // 2) Optimal
    public static List<List<String>> partition(String s) {
        List<List<String>> ans = new ArrayList<>();
        List<String> current = new ArrayList<>();

        generate(ans, current, 0, s);

        return ans;
    }

    private static void generate(List<List<String>> ans,
        List<String> current, int ind, String s) {

        // Base case
        if (ind == s.length()) {
            ans.add(new ArrayList<>(current));
            return;
        }

        for (int i = ind; i < s.length(); i++) {

            // Check whether the current substring is a palindrome
            if (isPalindrome(s, ind, i)) {

                // Choice: Include the palindrome substring
                current.add(s.substring(ind, i + 1));

                generate(ans, current, i + 1, s);

                // Backtrack
                current.remove(current.size() - 1);
            }
        }
    }

    private static boolean isPalindrome(String s, int start, int end) {
        while (start < end) {
            if (s.charAt(start) != s.charAt(end)) {
                return false;
            }

            start++;
            end--;
        }

        return true;
    }

}