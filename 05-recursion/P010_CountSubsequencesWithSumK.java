
/*
 * Problem: Count All Subsequences With Sum K
 * Topic: Recursion
 * Problem Link: https://takeuforward.org/practice/dsa/count-all-subsequences-with-sum-k
 */

/*
 * 1) Optimal - Using Include / Exclude Recursion.
 *
 *    Intuition: For every element, we have two choices:
 *    either include it in the subsequence or exclude it.
 *    Count the subsequences whose sum equals the target K.
 *
 *    Algorithm:
 *    1. Start from index 0 with sum = 0.
 *    2. If index reaches the array length:
 *       - If sum == k, return 1.
 *       - Otherwise, return 0.
 *    3. Include the current element and recursively explore
 *       the next index.
 *    4. Backtrack by removing the current element from the sum.
 *    5. Exclude the current element and recursively explore
 *       the next index.
 *    6. Return the sum of both recursive results.
 *
 *    Time Complexity: O(2^n)
 *    Space Complexity: O(n) - Recursion stack.
 */

public class P010_CountSubsequencesWithSumK {

    // 1) Optimal
    public static int countSubsequenceWithTargetSum(int[] nums, int k) {
        int total = count(nums, k, 0, 0);

        return total;
    }

    private static int count(int[] nums, int k, int index, int sum) {

        // Base case
        if (index == nums.length) {
            if (sum == k) {
                return 1;
            }
            return 0;
        }

        // Choice 1: Include the current element
        sum += nums[index];
        int include = count(nums, k, index + 1, sum);

        // Backtrack
        sum -= nums[index];

        // Choice 2: Exclude the current element
        int exclude = count(nums, k, index + 1, sum);

        return include + exclude;
    }

}
