
/*
 * Problem: Combination Sum
 * Topic: Recursion / Backtracking
 * Problem Link: https://leetcode.com/problems/combination-sum/
 */

/*
 * 1) Optimal - Using Pick / Not Pick Recursion.
 *
 *    Intuition: For every element, we have two choices:
 *    either pick the current element or skip it.
 *
 *    If we pick an element, we stay at the same index because
 *    we can use the same element multiple times.
 *
 *    If we skip an element, we move to the next index.
 *
 *    Algorithm:
 *    1. Start from index 0 with the given target.
 *    2. If index reaches the array length, check whether
 *       target == 0.
 *       - If target == 0, add a copy of current to ans.
 *       - Otherwise, return.
 *    3. Pick the current element if it is <= target.
 *    4. Subtract the current element from target and recursively
 *       explore the same index.
 *    5. Backtrack by removing the picked element from current.
 *    6. Skip the current element and recursively explore
 *       the next index.
 *
 *    Time Complexity: Exponential (depends on candidates and target).
 *    Space Complexity: O(target / min(candidates)) - Recursion
 *    stack and current list, excluding the answer list.
 */

import java.util.*;

public class P012_CombinationSum {

    // 1) Optimal
    public static List<List<Integer>> combinationSum(int[] candidates, int target) {

        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> current = new ArrayList<>();

        generate(candidates, target, 0, ans, current);

        return ans;
    }

    private static void generate(int[] candidates, int target,
        int index, List<List<Integer>> ans, List<Integer> current) {

        // Base case
        if (index == candidates.length) {
            if (target == 0) {
                ans.add(new ArrayList<>(current));
            }
            return;
        }

        // Choice 1: Pick the current element
        if (target >= candidates[index]) {
            current.add(candidates[index]);

            generate(candidates, target - candidates[index],
                     index, ans, current);

            // Backtrack
            current.remove(current.size() - 1);
        }

        // Choice 2: Not Pick the current element
        generate(candidates, target, index + 1, ans, current);
    }
}
