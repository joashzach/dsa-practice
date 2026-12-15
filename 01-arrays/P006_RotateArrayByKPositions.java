/*
 * Problem: Rotate Array by K Positions
 * Topic: Arrays
 * Problem Link: https://leetcode.com/problems/rotate-array/
 */

/*
 * 1) Brute Force - Using Extra Array.
 *
 *    Intuition: Store elements at their correct rotated positions
 *    in a temporary array.
 *
 *    Algorithm:
 *    1. Calculate k = k % n.
 *    2. Create a temporary array of size n.
 *    3. Traverse the array and place each element at (i + k) % n.
 *    4. Copy the temporary array back into the original array.
 *
 *    Time Complexity: O(n)
 *    Space Complexity: O(n)
 *
 * 2) Optimal - Using Reversal Algorithm.
 *
 *    Intuition: Reverse the entire array and then reverse
 *    the two individual portions to achieve right rotation.
 *
 *    Algorithm:
 *    1. Calculate k = k % n.
 *    2. Reverse the entire array.
 *    3. Reverse the first k elements.
 *    4. Reverse the remaining n-k elements.
 *
 *    Time Complexity: O(n)
 *    Space Complexity: O(1)
 */

public class P006_RotateArrayByKPositions {

    // 1) Brute Force
    public static void solveBrute(int[] nums, int k) {
        int n = nums.length;

        if (n == 0) {
            return;
        }

        k = k % n;

        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[(i + k) % n] = nums[i];
        }

        for (int i = 0; i < n; i++) {
            nums[i] = arr[i];
        }
    }

    // 2) Optimal
    public static void solveOptimal(int[] nums, int k) {
        int n = nums.length;

        if (n == 0) {
            return;
        }

        k = k % n;

        reverse(nums, 0, n - 1);
        reverse(nums, 0, k - 1);
        reverse(nums, k, n - 1);
    }

    // Helper Method
    private static void reverse(int[] nums, int start, int end) {
        while (start < end) {
            int temp = nums[start];
            nums[start] = nums[end];
            nums[end] = temp;

            start++;
            end--;
        }
    }
}

