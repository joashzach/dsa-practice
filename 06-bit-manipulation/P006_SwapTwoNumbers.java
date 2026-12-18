/*
 * Problem: Swap Two Numbers
 * Topic: Bit Manipulation
 * Problem Link: https://takeuforward.org/practice/dsa/swap-two-numbers
 */

/*
 * 1) Brute Force - Using Temporary Variable.
 *
 *    Intuition: Use a temporary variable to store one number
 *    while swapping the two numbers.
 *
 *    Algorithm:
 *    1. Store a in a temporary variable.
 *    2. Assign b to a.
 *    3. Assign temp to b.
 *    4. Return the swapped values.
 *
 *    Time Complexity: O(1)
 *    Space Complexity: O(1)
 */

/*
 * 2) Optimal - Using XOR.
 *
 *    Intuition: XOR allows us to swap two numbers without
 *    using a temporary variable.
 *
 *    Algorithm:
 *    1. Perform a = a ^ b.
 *
 *    2. Perform b = a ^ b.
 *       Expansion:
 *       b = (a ^ b) ^ b
 *       b = a ^ (b ^ b)
 *       b = a ^ 0
 *       b = a
 *
 *    3. Perform a = a ^ b.
 *       Expansion:
 *       a = (a ^ b) ^ a
 *       a = (a ^ a) ^ b
 *       a = 0 ^ b
 *       a = b
 *
 *    4. Return the swapped values.
 *
 *    Time Complexity: O(1)
 *    Space Complexity: O(1)
 */

public class P006_SwapTwoNumbers {

    // 1) Brute Force
    public static int[] swapBrute(int a, int b) {

        int temp = a;
        a = b;
        b = temp;

        return new int[]{a, b};
    }

    // 2) Optimal
    public static int[] swapOptimal(int a, int b) {

        a = a ^ b;
        b = a ^ b;
        a = a ^ b;

        return new int[]{a, b};
    }
}