/*
 * Problem: Second Largest Element in an Array
 * Topic: Arrays
 * Problem Link: https://takeuforward.org/plus/dsa/problems/second-largest-element
 */

/*
 * 1) Brute Force - Sort and find the second-largest distinct element.
 *
 *    Intuition: Sorting places the largest element at the end.
 *
 *    Algorithm:
 *    1. Sort the array.
 *    2. Traverse backwards and find the first element smaller than largest.
 *
 *    Time Complexity: O(n log n)
 *    Space Complexity: Depends on sorting implementation.
 *
 * 2) Better - Find the largest and second-largest elements in two passes.
 *
 *    Intuition: Find the largest first, then the largest element smaller than it.
 *
 *    Algorithm:
 *    1. Find the largest element.
 *    2. Find the largest element smaller than largest.
 *
 *    Time Complexity: O(n)
 *    Space Complexity: O(1)
 *
 * 3) Optimal - Find both elements in a single traversal.
 *
 *    Intuition: When a new largest is found, the previous largest becomes second-largest.
 *
 *    Algorithm:
 *    1. Initialize largest and secLargest.
 *    2. Traverse the array and update both when needed.
 *
 *    Time Complexity: O(n)
 *    Space Complexity: O(1)
 */

import java.util.Arrays;

public class P002_SecondLargestElementInAnArray {

    // 1) Brute Force
    public static int solveBrute(int[] arr) {
        int n = arr.length;
        Arrays.sort(arr);

        int largest = arr[n - 1];

        for (int i = n - 2; i >= 0; i--) {
            if (arr[i] < largest) {
                return arr[i];
            }
        }

        return -1;
    }

    // 2) Better
    public static int solveBetter(int[] arr) {
        int n = arr.length;
        int largest = arr[0];
        int secLargest = Integer.MIN_VALUE;

        for (int i = 0; i < n; i++) {
            if (arr[i] > largest) {
                largest = arr[i];
            }
        }

        for (int i = 0; i < n; i++) {
            if (arr[i] < largest && arr[i] > secLargest) {
                secLargest = arr[i];
            }
        }

        return secLargest == Integer.MIN_VALUE ? -1 : secLargest;
    }

    // 3) Optimal
    public static int solveOptimal(int[] arr) {
        int n = arr.length;
        int largest = arr[0];
        int secLargest = Integer.MIN_VALUE;

        for (int i = 1; i < n; i++) {
            if (arr[i] > largest) {
                secLargest = largest;
                largest = arr[i];
            }
            else if (arr[i] != largest && arr[i] > secLargest) {
                secLargest = arr[i];
            }
        }

        return secLargest == Integer.MIN_VALUE ? -1 : secLargest;
    }
}
