/*
 * Problem: Prime Factors of Queries
 * Topic: Maths, Number Theory, Sieve
 * Problem Link: https://takeuforward.org/practice/dsa/prime-factorisation-of-a-number
 */

/*
 * 1) Brute Force
 *
 *    Intuition:
 *    Find prime factors by checking divisors from 2 to sqrt(n).
 *    Repeatedly divide n by each factor to maintain duplicates.
 *
 *    Algorithm:
 *    1. Iterate from 2 while i * i <= n.
 *    2. If n is divisible by i, add i to the result.
 *    3. Divide n repeatedly by i.
 *    4. If n > 1, add the remaining number.
 *
 *    Time Complexity: O(sqrt(n)) per query.
 *    Space Complexity: O(1), excluding result.
 *
 *
 * 2) Optimal - Smallest Prime Factor (SPF)
 *
 *    Intuition:
 *    Precompute the smallest prime factor of every number
 *    up to the maximum query using a modified Sieve.
 *
 *    Algorithm:
 *    1. Find the maximum number among queries.
 *    2. Build the SPF array using Sieve.
 *    3. For each query, repeatedly extract its SPF.
 *    4. Divide the number by its SPF until it becomes 1.
 *
 *    Time Complexity: O(M log log M + Q log M)
 *                     where M = maximum query,
 *                     Q = number of queries.
 *    Space Complexity: O(M).
 */

import java.util.ArrayList;
import java.util.List;

class P017_PrimeFactorsOfQueries {

    // 1) Brute Force
    public List<List<Integer>> solveBrute(int[] queries) {
        List<List<Integer>> ans = new ArrayList<>();

        for (int num : queries) {
            List<Integer> curr = new ArrayList<>();

            for (int i = 2; i <= num / i; i++) {
                while (num % i == 0) {
                    curr.add(i);
                    num /= i;
                }
            }

            if (num > 1) {
                curr.add(num);
            }

            ans.add(curr);
        }

        return ans;
    }


    // 2) Optimal - Smallest Prime Factor (SPF)
    public List<List<Integer>> solveOptimal(int[] queries) {

        int max = 0;

        for (int num : queries) {
            max = Math.max(max, num);
        }

        int[] spf = new int[max + 1];

        // Initialize SPF
        for (int i = 2; i <= max; i++) {
            spf[i] = i;
        }

        // Build SPF using Sieve
        for (int i = 2; i <= max / i; i++) {

            if (spf[i] == i) {

                for (int j = i * i; j <= max; j += i) {

                    if (spf[j] == j) {
                        spf[j] = i;
                    }
                }
            }
        }

        // Extract prime factors for each query
        List<List<Integer>> ans = new ArrayList<>();

        for (int num : queries) {
            List<Integer> curr = new ArrayList<>();

            while (num > 1) {
                curr.add(spf[num]);
                num /= spf[num];
            }

            ans.add(curr);
        }

        return ans;
    }
}