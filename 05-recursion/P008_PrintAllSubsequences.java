
/*
 * Problem: Print All Subsequences
 * Topic: Recursion
 * Problem Link: https://leetcode.com/problems/subsets/
 */

/*
 * Optimal - Using Include / Exclude Recursion and Backtracking.
 *
 * Intuition: For every element, we have two choices:
 * either include it in the subsequence or exclude it.
 *
 * Algorithm:
 * 1. Start from index 0 with an empty list.
 * 2. If index reaches the array length, add a copy of the
 *    current subsequence to the result.
 * 3. Include the current element and recursively explore.
 * 4. Backtrack by removing the last added element.
 * 5. Exclude the current element and recursively explore.
 *
 * Time Complexity: O(n * 2^n)
 * Space Complexity: O(n) - Auxiliary space for recursion stack
 * and current list, excluding output.
 * Output Space Complexity: O(n * 2^n)
 */

import java.util.*;

public class P008_PrintAllSubsequences {

    // Optimal - Include / Exclude
    public static List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> current = new ArrayList<>();

        generate(ans, current, nums, 0);

        return ans;
    }

    private static void generate(List<List<Integer>> ans, List<Integer> current, int[] nums, int index) {

        if (index == nums.length) {
            ans.add(new ArrayList<>(current));
            return;
        }

        // Choice 1: Include the current element
        current.add(nums[index]);
        generate(ans, current, nums, index + 1);

        // Backtrack
        current.remove(current.size() - 1);

        // Choice 2: Exclude the current element
        generate(ans, current, nums, index + 1);
    }
}
