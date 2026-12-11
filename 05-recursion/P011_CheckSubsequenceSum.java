
/*
 * Problem: Check if There Exists a Subsequence With Sum K
 * Topic: Recursion
 * Problem Link: https://takeuforward.org/plus/dsa/problems/check-if-there-exists-a-subsequence-with-sum-k
 */

/*
 * 1) Optimal - Using Include / Exclude Recursion.
 *
 *    Intuition: For every element, we have two choices:
 *    either include it in the subsequence or exclude it.
 *    Check whether at least one subsequence has sum equal to K.
 *
 *    Algorithm:
 *    1. Start from index 0 with sum = 0.
 *    2. If index reaches the array length, check whether sum == k.
 *       - If sum == k, return true.
 *       - Otherwise, return false.
 *    3. Include the current element and recursively explore
 *       the next index.
 *    4. If the include branch returns true, return true immediately.
 *    5. Backtrack by removing the current element from the sum.
 *    6. Exclude the current element and recursively explore
 *       the next index.
 *    7. Return the result of the exclude branch.
 *
 *    Time Complexity: O(2^n)
 *    Space Complexity: O(n) - Recursion stack.
 */

public class P011_CheckSubsequenceSum {

    // 1) Optimal
    public static boolean checkSubsequenceSum(int[] nums, int k) {
        return checkSum(nums, k, 0, 0);
    }

    private static boolean checkSum(int[] nums, int k, int index, int sum) {

        // Base case
        if (index == nums.length) {
            return sum == k;
        }

        // Choice 1: Include the current element
        sum += nums[index];
        boolean include = checkSum(nums, k, index + 1, sum);

        if (include) return true;

        // Backtrack
        sum -= nums[index];

        // Choice 2: Exclude the current element
        boolean exclude = checkSum(nums, k, index + 1, sum);

        return exclude;
    }

}
