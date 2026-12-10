
/*
 * Problem: Count Good Numbers
 * Topic: Recursion
 * Problem Link: https://leetcode.com/problems/count-good-numbers/
 *
 * Description:
 * Count the number of good digit strings of length n.
 * Even indices have 5 choices, while odd indices have 4 choices.
 * Return the answer modulo 10^9 + 7.
 */

/*
 * 1) Brute Force - Repeated Multiplication.
 *
 *    Use the same formula, but calculate both powers using
 *    simple loops instead of Binary Exponentiation.
 *
 *    Time Complexity: O(n)
 *    Space Complexity: O(1)
 *
 * 2) Optimal - Recursive Binary Exponentiation.
 *
 *    Intuition: Calculate half the power and square the result
 *    to reduce the number of multiplications.
 *
 *    Algorithm:
 *    1. Count the even and odd positions.
 *    2. Calculate 5^even and 4^odd recursively.
 *    3. Square the result at each recursive step.
 *    4. If the exponent is odd, multiply once more by the base.
 *    5. Multiply both powers and take modulo.
 *
 *    Time Complexity: O(log n)
 *    Space Complexity: O(log n) due to recursion stack.
 */

public class P003_CountGoodNumbers {
    // Declare MOD as a class-level constant so both methods can access it
    private static final long MOD = 1000000007;

    // 2) Optimal - Recursive Binary Exponentiation
    public static int countGoodNumbers(long n) {
        long odd = n / 2;
        long even = (n + 1) / 2;

        long first = pow(5, even);
        long second = pow(4, odd);

        return (int)((first * second) % MOD);
    }

    private static long pow(long x, long n) {
        if (n == 0) {
            return 1;
        }

        long half = pow(x, n / 2);

        if (n % 2 == 0) {
            return (half * half) % MOD;
        }

        return (half * half * x) % MOD;
    }
}
