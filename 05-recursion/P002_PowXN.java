/*
 * Problem: Pow(x, n)
 * Topic: Recursion
 * Problem Link: https://leetcode.com/problems/powx-n/
 *
 * Description:
 * Calculate x raised to the power n (x^n), where n can be positive,
 * negative, or zero.
 */

/*
 * 1) Brute Force - Repeated Multiplication.
 *
 *    Intuition: Multiply x by itself n times.
 *
 *    Algorithm:
 *    1. Convert n to a positive long value.
 *    2. Multiply x repeatedly.
 *    3. If n is negative, return the reciprocal.
 *
 *    Time Complexity: O(|n|)
 *    Space Complexity: O(1)
 *
 * 2) Optimal - Recursive Binary Exponentiation.
 *
 *    Intuition: Instead of multiplying x n times, calculate the
 *    power for half of n and multiply the result by itself.
 *
 *    Algorithm:
 *    1. If n is 0, return 1. Base Case
 *    2. Recursively calculate the power for n / 2. Even if n is odd
 *       Eg: If n is 5, it will send 2 as power.
 *    3. Multiply the result by itself. (if n is even)
 *    4. If n is odd, multiply the result by itself and x once.
 *       (if n=5, it sends 2, so for 5 -> 2*2*x)
 *    5. If the original n was negative, return 1 / result.
 *
 *    Time Complexity: O(log |n|)
 *    Space Complexity: O(log |n|)
 */

public class P002_PowXN {

    // 1) Brute Force
    public static double solveBrute(double x, int n) {
        long power = n;
        double ans = 1.0;

        if (power < 0) {
            power = -power;
        }

        for (long i = 0; i < power; i++) {
            ans *= x;
        }

        if (n < 0) {
            ans = 1.0 / ans;
        }

        return ans;
    }

    // 2) Optimal - Recursive Binary Exponentiation
    public static double solveOptimal(double x, int n) {
        long power = n;

        if (power < 0) {
            power = -power;
        }

        double ans = calculatePower(x, power);

        if (n < 0) {
            ans = 1.0 / ans;
        }

        return ans;
    }

    private static double calculatePower(double x, long n) {
        if (n == 0) {
            return 1.0;
        }

        double half = calculatePower(x, n / 2);

        if (n % 2 == 0) {
            return half * half;
        }

        return half * half * x;
    }
}
