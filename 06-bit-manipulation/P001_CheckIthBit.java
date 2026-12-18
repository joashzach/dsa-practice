/*
 * Problem: Check Whether the Ith Bit is Set or Not
 * Topic: Bit Manipulation, Left Shift, Right Shift
 * Problem Link: https://takeuforward.org/practice/dsa/check-if-the-i-th-bit-is-set-or-not
 */

/*
 * 1) Optimal - Using Left Shift.
 *
 *    Intuition: Create a mask with only the ith bit set.
 *
 *    Algorithm:
 *    1. Left shift 1 by i positions.
 *    2. Perform AND with n. If non-zero, return true.
 *    3. Else, return false.
 *
 *    Time Complexity: O(1)
 *    Space Complexity: O(1)
 *
 *
 * 2) Optimal - Using Right Shift.
 *
 *    Intuition: Shift the ith bit to the rightmost position.
 *
 *    Algorithm:
 *    1. Right shift n by i positions.
 *    2. Perform AND with 1 to check the bit.
 *    3. If result is 1, return true, else false.
 *
 *    Time Complexity: O(1)
 *    Space Complexity: O(1)
 */

public class P001_CheckIthBit {

    // 1) Using Left Shift
    public static boolean checkIthBitLeftShift(int n, int i) {
        if ((n & (1 << i)) != 0)
            return true;
        else
            return false;
    }

    // 2) Using Right Shift
    public static boolean checkIthBitRightShift(int n, int i) {
        if (((n >> i) & 1) == 1)
            return true;
        else
            return false;
    }
}