/*
 * Problem: Count Primes
 * Topic: Mathematics - Sieve of Eratosthenes
 * Problem Link: https://leetcode.com/problems/count-primes/
 */

/*
 * 1) Brute Force - Checking Each Number.
 *
 *    Intuition: Check every number less than N and count
 *    the numbers that are prime.
 *
 *    Algorithm:
 *    1. Create a helper function to check whether a number is prime.
 *    2. Iterate from 2 to n - 1.
 *    3. If the number is prime, increment the count.
 *    4. Return the count.
 *
 *    Time Complexity: O(N * sqrt(N))
 *    Space Complexity: O(1)
 */


/*
 * 2) Optimal - Sieve of Eratosthenes.
 *
 *    Intuition: Mark multiples of prime numbers as non-prime.
 *    The remaining unmarked numbers are primes.
 *
 *    Algorithm:
 *    1. Create an array of size n + 1.
 *    2. Initialize all indices from 2 to n - 1 as 1.
 *    3. Iterate from 2 to sqrt(n).
 *    4. If prime[i] == 1, mark all multiples of i starting from i * i as 0.
 *    5. Count all indices from 2 to n - 1 having value 1.
 *    6. Return the count.
 *
 *    Time Complexity: O(N log(log N))
 *    Space Complexity: O(N)
 */


public class P016_CountPrimes {

    // 1) Brute Force
    public static boolean isPrime(int n) {

        if (n <= 1)
            return false;

        for (int i = 2; i * i <= n; i++) {
            if (n % i == 0)
                return false;
        }

        return true;
    }

    public static int countPrimesBruteForce(int n) {

        int cnt = 0;

        for (int i = 2; i < n; i++) {
            if (isPrime(i))
                cnt++;
        }

        return cnt;
    }


    // 2) Optimal - Sieve of Eratosthenes
    public static int countPrimes(int n) {

        int[] prime = new int[n + 1];

        for (int i = 2; i < n; i++)
            prime[i] = 1;

        for (int i = 2; i * i <= n; i++) {

            if (prime[i] == 1) {
                for (int j = i * i; j < n; j += i)
                    prime[j] = 0;
            }
        }

        int cnt = 0;

        for (int i = 2; i < n; i++) {
            if (prime[i] == 1)
                cnt++;
        }

        return cnt;
    }
}