/*
 * Problem: Check Whether a Number is Odd or Even
 * Topic: Bit Manipulation
 * Problem Link: https://takeuforward.org/practice/dsa/check-if-a-number-is-odd-or-not
 */

/*
 * 1) Optimal - Using Bit Manipulation.
 *
 *    Intuition: Odd numbers have their rightmost bit (last bit)
 *    set to 1, whereas even numbers have it set to 0.
 *
 *    Algorithm:
 *    1. Perform n & 1 to check the last bit.
 *    2. If the result is 1, the number is odd.
 *    3. Otherwise, the number is even.
 *
 *    Time Complexity: O(1)
 *    Space Complexity: O(1)
 */

public class P002_CheckOddOrEven {

    // 1) Optimal
    public static boolean isOdd(int n) {
        if ((n & 1) == 1)
            return true;
        else
            return false;
    }
}