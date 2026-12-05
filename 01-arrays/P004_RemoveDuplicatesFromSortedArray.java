
/*
 * Problem: Remove Duplicates from Sorted Array
 * Topic: Arrays, Two Pointers
 * Problem Link: https://leetcode.com/problems/remove-duplicates-from-sorted-array/
 */

/*
 * 1) Brute Force - Using LinkedHashSet.
 *
 *    Intuition: A LinkedHashSet stores only unique elements
 *    while maintaining insertion order.
 *
 *    Algorithm:
 *    1. Add all array elements to a LinkedHashSet.
 *    2. Copy unique elements back into the array.
 *
 *    Time Complexity: O(n) average
 *    Space Complexity: O(n)
 *
 * 2) Optimal - Using Two Pointers.
 *
 *    Intuition: Since the array is sorted, duplicate elements
 *    are adjacent. We can find unique elements in one traversal.
 *
 *    Algorithm:
 *    1. Initialize i = 0 and j = 1.
 *    2. Traverse the array using j.
 *    3. If nums[i] != nums[j]:
 *       - Increment i.
 *       - Place nums[j] at nums[i].
 *    4. Increment j in every iteration.
 *    5. Return i + 1.
 *
 *    Time Complexity: O(n)
 *    Space Complexity: O(1)
 */

import java.util.LinkedHashSet;
import java.util.Set;

public class P004_RemoveDuplicatesFromSortedArray {

    // 1) Brute Force
    public static int solveBrute(int[] nums) {
        Set<Integer> set = new LinkedHashSet<>();

        for (int num : nums) {
            set.add(num);
        }

        int k = 0;

        for (int num : set) {
            nums[k] = num;
            k++;
        }

        return k;
    }

    // 2) Optimal
    public static int solveOptimal(int[] nums) {
        int n = nums.length;

        if (n == 0) {
            return 0;
        }

        int i = 0;
        int j = 1;

        while (j < n) {
            if (nums[i] != nums[j]) {
                i++;
                nums[i] = nums[j];
            }

            j++;
        }

        return i + 1;
    }
}
