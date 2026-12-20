/*
 * Problem: Pow(x, n)
 * Topic: Maths, Binary Exponentiation
 * Problem Link: https://leetcode.com/problems/powx-n/
 */

/*
 * 1) Brute Force
 *
 *    Intuition:
 *    Multiply x by itself n times.
 *    For negative exponents, take the reciprocal.
 *
 *    Time Complexity: O(|n|)
 *    Space Complexity: O(1)
 *
 *
 * 2) Optimal - Binary Exponentiation
 *
 *    Intuition:
 *    Reduce the exponent by half whenever it is even.
 *    If it is odd, multiply the answer by x and decrement it.
 *
 *    Time Complexity: O(log |n|)
 *    Space Complexity: O(1)
 */

class P018_PowXN {

    // 1) Brute Force
    public static double solveBrute(double x, int n) {
        long m = n;
        double ans = 1;

        if (m < 0) {
            m = -m;
        }

        for (long i = 0; i < m; i++) {
            ans = ans * x;
        }

        if (n < 0) {
            ans = 1.0 / ans;
        }

        return ans;
    }

    // 2) Optimal - Binary Exponentiation
    public static double solveOptimal(double x, int n) {
        long m = n;
        double ans = 1;

        if (m < 0) {
            m = -m;
        }

        while (m > 0) {
            if (m % 2 == 1) {
                ans = ans * x;
                m = m - 1;
            } else {
                m = m / 2;
                x = x * x;
            }
        }

        if (n < 0) {
            ans = 1.0 / ans;
        }

        return ans;
    }
}