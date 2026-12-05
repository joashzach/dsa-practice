/*
 * Problem: Largest Element in an Array
 * Topic: Arrays
 * Problem Link: https://takeuforward.org/plus/dsa/problems/largest-element
 */

/*
 * 1) Brute Force - Sort the array and return the last element.
 *
 *    Intuition:
 *    Sorting places the largest element at the end.
 *
 *    Algorithm:
 *    1. Sort the array in ascending order.
 *    2. Return the last element.
 *
 *    Time Complexity: O(n log n) (typical)
 *    Space Complexity: Implementation-dependent.
 *
 * 2) Optimal - Find the maximum in a single traversal.
 *
 *    Intuition:
 *    A single traversal is sufficient to find the maximum.
 *
 *    Algorithm:
 *    1. Initialize max with the first element.
 *    2. Traverse the remaining elements and update max when needed.
 *    3. Return max.
 *
 *    Time Complexity: O(n)
 *    Space Complexity: O(1)
 */

import java.util.Arrays;

public class P001_LargestElementInAnArray {

    // 1) Brute Force
    public static int solveBrute(int[] arr) {
        Arrays.sort(arr);
        return arr[arr.length - 1];
    }

    // 2) Optimal
    public static int solveOptimal(int[] arr) {
        int max = arr[0];

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }

        return max;
    }
}