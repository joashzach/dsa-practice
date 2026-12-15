/*
 * Problem: Rotate Array by One
 * Topic: Arrays
 * Problem Link: https://www.geeksforgeeks.org/problems/left-rotate-an-array-by-one/
 */

/*
 * 1) Optimal - Using Temporary Variable.
 *
 *    Intuition: Store the first element temporarily and shift
 *    all remaining elements one position to the left.
 *
 *    Algorithm:
 *    1. Store nums[0] in a temporary variable.
 *    2. Traverse the array from index 0 to n-2.
 *    3. Shift each element one position to the left.
 *    4. Place the stored element at the last index.
 *
 *    Time Complexity: O(n)
 *    Space Complexity: O(1)
 */

public class P005_RotateArrayByOne {

    // 1) Optimal
    public static void solveOptimal(int[] nums) {
        int n = nums.length;

        if (n == 0) {
            return;
        }

        int temp = nums[0];

        for (int i = 0; i < n - 1; i++) {
            nums[i] = nums[i + 1];
        }

        nums[n - 1] = temp;
    }
}