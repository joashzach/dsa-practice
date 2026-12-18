/*
 * Problem: Power of Two
 * Topic: Bit Manipulation
 * Problem Link: https://leetcode.com/problems/power-of-two/
 */

/*
 * 1) Optimal - Using Bit Manipulation.
 *
 *    Intuition: A power of 2 has exactly one set bit in its
 *    binary representation. Using n & (n - 1), we can remove
 *    the rightmost set bit.
 *
 *    Algorithm:
 *    1. Check whether n is greater than 0.
 *    2. Perform n & (n - 1).
 *    3. If the result is 0, n is a power of 2.
 *    4. Otherwise, it is not a power of 2.
 *
 *    Example:
 *    n = 8  -> 1000
 *    n-1=7  -> 0111
 *    AND    -> 0000
 *
 *    Note: n > 0 is required because 0 and negative numbers
 *    are not powers of 2.
 *
 *    Time Complexity: O(1)
 *    Space Complexity: O(1)
 */

public class P003_PowerOfTwo {

    // 1) Optimal
    public static boolean isPowerOfTwo(int n) {
        if (n > 0 && (n & (n - 1)) == 0)
            return true;
        else
            return false;
    }
}