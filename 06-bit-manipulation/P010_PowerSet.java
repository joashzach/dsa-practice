/*
 * Problem: Power Set
 * Topic: Bit Manipulation
 * Problem Link: https://leetcode.com/problems/subsets/
 */

/*
 * 1) Optimal - Using Bit Manipulation.
 *
 *    Intuition: An array with N elements has 2^N possible subsets.
 *    Each number from 0 to 2^N - 1 represents a unique subset
 *    through its binary representation.
 *
 *    Algorithm:
 *    1. Calculate the total number of subsets: 2^N.
 *    2. Run a loop from 0 to subsets - 1.
 *    3. For each number i, check every bit from 0 to N - 1.
 *    4. If the j-th bit is set, include nums[j] in the subset.
 *    5. Add the generated subset to the answer.
 *    6. Return the answer.
 *
 *    Time Complexity: O(N * 2^N)
 *    Space Complexity: O(N * 2^N)
 */

import java.util.*;

public class P010_PowerSet {

    // 1) Optimal
    public static List<List<Integer>> subsets(int[] nums) {

        List<List<Integer>> ans = new ArrayList<>();
        int n = nums.length;
        int subsets = 1 << n;

        for (int i = 0; i < subsets; i++) {

            List<Integer> list = new ArrayList<>();

            for (int j = 0; j < n; j++) {
                if ((i & (1 << j)) != 0)
                    list.add(nums[j]);
            }

            ans.add(list);
        }

        return ans;
    }
}