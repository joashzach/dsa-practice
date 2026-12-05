/*
 * Problem: Check if Array Is Sorted and Rotated
 * Topic: Arrays
 * Problem Link: https://leetcode.com/problems/check-if-array-is-sorted-and-rotated/
 */

/*
 * 1) Brute Force - Check Every Possible Rotation.
 *
 *    Intuition: Try every possible rotation and check whether the array becomes sorted.
 *
 *    Algorithm:
 *    1. Try all possible rotations from 0 to n-1.
 *    2. Compare adjacent elements using modulo to simulate each rotation.
 *    3. If any rotation is sorted, return true.
 *
 *    Time Complexity: O(n^2)
 *    Space Complexity: O(1)
 *
 * 2) Optimal - Count Decreasing Points in One Traversal.
 *
 *    Intuition: A sorted and rotated array can have at most one point where an element is greater than its next element.
 *
 *    Examples:
 *
 *    Valid Array:              Invalid Array:
 *    nums = [3, 4, 5, 1, 2]    nums = [2, 1, 3, 4]
 *
 *    3 > 4 -> false            2 > 1 -> true
 *    4 > 5 -> false            1 > 3 -> false
 *    5 > 1 -> true             3 > 4 -> false
 *    1 > 2 -> false            4 > 2 -> true
 *    2 > 3 -> false
 *
 *    Count = 1                  Count = 2
 *    Return true                Return false
 *
 *    Algorithm:
 *    1. Traverse the array and compare each element with its next element.
 *    2. Count the decreasing points using circular comparison.
 *    3. If count exceeds 1, return false; otherwise, return true.
 *
 *    Time Complexity: O(n)
 *    Space Complexity: O(1)
 */

public class P003_CheckIfArrayIsSortedAndRotated {

    // 1) Brute Force
    public static boolean solveBrute(int[] nums) {
        int n = nums.length;

        for (int x = 0; x < n; x++) {
            boolean sorted = true;

            for (int i = 0; i < n - 1; i++) {
                if (nums[(i + x) % n] > nums[(i + 1 + x) % n]) {
                    sorted = false;
                    break;
                }
            }

            if (sorted) {
                return true;
            }
        }

        return false;
    }

    // 2) Optimal
    public static boolean solveOptimal(int[] nums) {
        int n = nums.length;
        int count = 0;

        for (int i = 0; i < n; i++) {
            if (nums[i] > nums[(i + 1) % n]) {
                count++;
            }
        }

        return count <= 1;
    }
}
