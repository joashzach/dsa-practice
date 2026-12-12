/*
 * Problem: Subsets II
 * Topic: Recursion / Backtracking
 * Problem Link: https://leetcode.com/problems/subsets-ii
 */

/*
 * 1) Brute Force - Using Include / Exclude Recursion and HashSet.
 *
 *    Intuition: Generate all possible subsets using Include / Exclude
 *    recursion and store them in a HashSet to avoid duplicates.
 *
 *    Since lists with the same elements in the same order are
 *    considered equal, HashSet automatically removes duplicate
 *    subsets.
 *
 *    Algorithm:
 *    1. Initialize an empty HashSet and current list.
 *    2. Sort the input array.
 *    3. Start from index 0 with an empty current list.
 *    4. If index reaches the array length, add a copy of
 *       current to the HashSet and return.
 *    5. Include the current element and recursively explore
 *       the next index.
 *    6. Backtrack by removing the last added element.
 *    7. Exclude the current element and recursively explore
 *       the next index.
 *    8. Add all unique subsets from the HashSet to ans.
 *
 *    Time Complexity: O(n * 2^n) - Generate all subsets and
 *    perform HashSet operations.
 *    Space Complexity: O(n * 2^n) - HashSet storage, excluding
 *    the recursion stack.
 */

/*
 * 2) Optimal - Using Recursion and Backtracking.
 *
 *    Intuition: Generate all possible subsets while avoiding
 *    duplicate subsets.
 *
 *    Sort the array so that duplicate elements are placed
 *    next to each other.
 *
 *    During recursion, skip duplicate elements at the same
 *    recursion level to avoid generating duplicate subsets.
 *
 *    Algorithm:
 *    1. Initialize an empty ans list and current list.
 *    2. Sort the input array.
 *    3. Add a copy of current to ans at every recursive call.
 *    4. Iterate through the array starting from index.
 *    5. Skip the current element if it is a duplicate
 *       at the same recursion level.
 *    6. Add the current element to current.
 *    7. Recursively explore from the next index (i + 1).
 *    8. Backtrack by removing the last added element.
 *
 *    Time Complexity: O(n * 2^n) - Generating and storing subsets.
 *    Space Complexity: O(n) - Recursion stack and current list,
 *    excluding the answer list.
 */

import java.util.*;

public class P015_Subsets2 {

    // 1) Brute Force
    public static List<List<Integer>> subsetsWithDupBruteForce(int[] nums) {
        Set<List<Integer>> set = new HashSet<>();
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> current = new ArrayList<>();

        Arrays.sort(nums);

        generateBruteForce(nums, set, current, 0);

        ans.addAll(set);

        return ans;
    }

    private static void generateBruteForce(int[] nums, Set<List<Integer>> set,
        List<Integer> current, int index) {

        // Base case
        if (index == nums.length) {
            set.add(new ArrayList<>(current));
            return;
        }

        // Choice 1: Include the current element
        current.add(nums[index]);
        generateBruteForce(nums, set, current, index + 1);

        // Backtrack
        current.remove(current.size() - 1);

        // Choice 2: Exclude the current element
        generateBruteForce(nums, set, current, index + 1);
    }


    // 2) Optimal
    public static List<List<Integer>> subsetsWithDup(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> current = new ArrayList<>();

        Arrays.sort(nums);

        generate(nums, ans, current, 0);

        return ans;
    }

    private static void generate(int[] nums, List<List<Integer>> ans,
        List<Integer> current, int index) {

        // Add the current subset
        ans.add(new ArrayList<>(current));

        for (int i = index; i < nums.length; i++) {

            // Skip duplicates at the same recursion level
            if (i != index && nums[i] == nums[i - 1]) continue;

            // Choice: Include the current element
            current.add(nums[i]);

            generate(nums, ans, current, i + 1);

            // Backtrack
            current.remove(current.size() - 1);
        }
    }

}