/*
 * Problem: Subset Sum 1
 * Topic: Recursion / Backtracking
 * Problem Link: https://takeuforward.org/practice/dsa/subsets-i
 */

/*
 * 1) Optimal - Using Include / Exclude Recursion.
 *
 *    Intuition: For every element, we have two choices:
 *    either include the current element in the subset or exclude it.
 *
 *    If we include an element, add it to the current sum and
 *    recursively explore the next index.
 *
 *    If we exclude an element, keep the sum unchanged and
 *    recursively explore the next index.
 *
 *    Algorithm:
 *    1. Start from index 0 with sum = 0.
 *    2. If index reaches the array length, add the current
 *       sum to ans and return.
 *    3. Include the current element by adding it to sum.
 *    4. Recursively explore the next index.
 *    5. Backtrack by removing the current element from sum.
 *    6. Exclude the current element and recursively explore
 *       the next index.
 *
 *    Time Complexity: O(2^n) - Every element has two choices.
 *    Space Complexity: O(n) - Recursion stack, excluding the answer list.
 */

import java.util.*;

public class P014_SubsetSum1 {

    // 1) Optimal
    public static List<Integer> subsetSums(int[] nums) {
        List<Integer> ans = new ArrayList<>();

        generate(nums, ans, 0, 0);

        return ans;
    }

    private static void generate(int[] nums, List<Integer> ans,
        int index, int sum) {

        // Base case
        if (index == nums.length) {
            ans.add(sum);
            return;
        }

        // Choice 1: Include the current element
        sum += nums[index];
        generate(nums, ans, index + 1, sum);

        // Backtrack
        sum -= nums[index];

        // Choice 2: Exclude the current element
        generate(nums, ans, index + 1, sum);
    }

}