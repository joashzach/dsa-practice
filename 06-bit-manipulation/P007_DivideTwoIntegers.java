/*
 * Problem: Divide Two Integers
 * Topic: Bit Manipulation
 * Problem Link: https://leetcode.com/problems/divide-two-integers/
 */

/*
 * 1) Optimal - Using Bit Manipulation (Repeated Doubling).
 *
 *    Intuition: Instead of subtracting the divisor one by one,
 *    repeatedly double the divisor using left shifts to find
 *    the largest multiple that can be subtracted from the dividend.
 *
 *    Algorithm:
 *    1. Handle the divisor = 0 edge case.
 *    2. Determine the sign of the result.
 *    3. Convert dividend and divisor to positive long values
 *       to avoid integer overflow.
 *    4. While the dividend is greater than or equal to the divisor:
 *       a. Find the largest power-of-two multiple of the divisor
 *          that does not exceed the remaining dividend.
 *       b. Add that power of two to the answer.
 *       c. Subtract the corresponding multiple from the dividend.
 *    5. Handle the integer overflow case.
 *    6. Apply the sign and return the result.
 *
 *    Time Complexity: O(log^2 N)
 *    Space Complexity: O(1)
 */

public class P007_DivideTwoIntegers {

    // 1) Optimal
    public static int divide(int dividend, int divisor) {

        if (divisor == 0)
            return Integer.MAX_VALUE;

        if (dividend == divisor)
            return 1;

        boolean sign = true;

        if (dividend <= 0 && divisor > 0)
            sign = false;

        if (dividend > 0 && divisor <= 0)
            sign = false;

        long n = Math.abs((long) dividend);
        long d = Math.abs((long) divisor);
        long ans = 0;

        while (n >= d) {
            int cnt = 0;

            while (n >= (d << (cnt + 1)))
                cnt++;

            ans += 1L << cnt;

            n = n - (d << cnt);
        }

        if (ans == (1L << 31) && sign)
            return Integer.MAX_VALUE;

        if (ans == (1L << 31) && !sign)
            return Integer.MIN_VALUE;

        return (int) (sign ? ans : -ans);
    }
}