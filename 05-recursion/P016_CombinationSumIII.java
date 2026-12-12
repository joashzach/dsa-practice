/*
 * Problem: Combination Sum III
 * Topic: Recursion / Backtracking
 * Problem Link: https://leetcode.com/problems/combination-sum-iii/
 */

/*
 * 1) Optimal - Using Include / Exclude Recursion.
 *
 *    Intuition: For every number from 1 to 9, we have two choices:
 *    either include the current number in the combination or exclude it.
 *
 *    If we include a number, decrease k by 1 and subtract that
 *    number from the remaining target n.
 *
 *    If we exclude a number, move to the next number without
 *    changing k or n.
 *
 *    Algorithm:
 *    1. Start from number 1 with the given k and target n.
 *    2. If k becomes 0:
 *       - If n is also 0, add a copy of current to ans.
 *       - Return.
 *    3. If n becomes negative or num exceeds 9, return.
 *    4. Include the current number:
 *       - Add num to current.
 *       - Recursively explore with k - 1 and n - num.
 *    5. Backtrack by removing the last added element.
 *    6. Exclude the current number and recursively explore
 *       with the next number.
 *
 *    Time Complexity: O(2^9) - Each number has two choices.
 *    Space Complexity: O(9) - Recursion stack and current list,
 *    excluding the answer list.
 */

import java.util.*;

public class P016_CombinationSumIII {

    // 1) Optimal
    public static List<List<Integer>> combinationSum3(int k, int n) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> current = new ArrayList<>();

        generate(ans, current, k, n, 1);

        return ans;
    }

    private static void generate(List<List<Integer>> ans, List<Integer> current,
        int k, int n, int num) {

        // Base case: Exactly k numbers selected
        if (k == 0) {
            if (n == 0) {
                ans.add(new ArrayList<>(current));
            }
            return;
        }

        // Invalid cases
        if (n < 0 || num > 9) {
            return;
        }

        // Choice 1: Include the current number
        current.add(num);
        generate(ans, current, k - 1, n - num, num + 1);

        // Backtrack
        current.remove(current.size() - 1);

        // Choice 2: Exclude the current number
        generate(ans, current, k, n, num + 1);
    }

}