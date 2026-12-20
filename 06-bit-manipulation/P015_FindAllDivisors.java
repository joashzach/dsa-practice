/*
 * Problem: Find All Divisors of a Number
 * Topic: Maths, Arrays
 */

/*
 * 1) Brute Force
 *
 *    Intuition:
 *    Check every number from 1 to n.
 *    If a number divides n completely, it is a divisor.
 *
 *    Algorithm:
 *    1. Iterate from 1 to n.
 *    2. Check if n % i == 0.
 *    3. If true, add i to the result.
 *
 *    Time Complexity: O(n)
 *    Space Complexity: O(n)
 *
 *
 * 2) Optimal - Using Square Root
 *
 *    Intuition:
 *    Divisors occur in pairs. If i divides n,
 *    then n / i is also a divisor.
 *
 *    Algorithm:
 *    1. Iterate from 1 while i * i <= n.
 *    2. If n % i == 0, add i.
 *    3. If i and n / i are different, add n / i.
 *    4. Sort the collected divisors.
 *
 *    Time Complexity: O(sqrt(n) + d log d)
 *                     where d is the number of divisors.
 *    Space Complexity: O(d)
 */

import java.util.Arrays;

public class P015_FindAllDivisors {

    // 1) Brute Force
    public static int[] solveBrute(int n) {
        int[] temp = new int[n];
        int ind = 0;

        for (int i = 1; i <= n; i++) {
            if (n % i == 0) {
                temp[ind++] = i;
            }
        }

        return Arrays.copyOf(temp, ind);
    }

    // 2) Optimal
    public static int[] solveOptimal(int n) {
        int[] temp = new int[n];
        int ind = 0;

        for (int i = 1; i * i <= n; i++) {
            if (n % i == 0) {
                temp[ind++] = i;

                if (n / i != i) {
                    temp[ind++] = n / i;
                }
            }
        }

        Arrays.sort(temp, 0, ind);

        return Arrays.copyOf(temp, ind);
    }
}