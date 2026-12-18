/*
 * Problem: Count Set Bits
 * Topic: Bit Manipulation
 * Problem Link: https://takeuforward.org/practice/dsa/count-the-number-of-set-bits
 */

/*
 * 1) Brute - Using Modulo and Division.
 *
 *    Intuition: Repeatedly divide n by 2 and count the
 *    occurrences of remainder 1.
 *
 *    Algorithm:
 *    1. Check n % 2 and increment count if it is 1.
 *    2. Divide n by 2 and repeat until n becomes 0.
 *
 *    Time Complexity: O(log n)
 *    Space Complexity: O(1)
 *
 *
 * 2) Better - Using Binary Operations.
 *
 *    Intuition: Right shift n to process each bit from
 *    right to left.
 *
 *    Algorithm:
 *    1. Perform n & 1 to check if odd or even (produces 1 if odd, 0 if even)
 *    2. cnt gets added by 1 if odd, else 0 if even.
 *    3. Right shift n by 1 to divide by 2.
 *
 *    Time Complexity: O(log n)
 *    Space Complexity: O(1)
 *
 *
 * 3) Optimal - Using Brian Kernighan's Algorithm.
 *
 *    Intuition: n & (n - 1) removes the rightmost set bit.
 *
 *    Algorithm:
 *    1. While n is not 0, perform n & (n - 1).
 *    2. Increment count for every set bit removed.
 *
 *    Time Complexity: O(k), where k is the number of set bits.
 *    Space Complexity: O(1)
 */

public class P004_CountSetBits {

    // 1) Brute - Using Modulo and Division
    public static int countSetBitsBrute(int n) {
        int cnt = 0;

        while (n > 0) {
            if (n % 2 == 1)
                cnt++;

            n = n / 2;
        }

        return cnt;
    }

    // 2) Better - Using Binary Operations
    public static int countSetBitsBetter(int n) {
        int cnt = 0;

        while (n > 0) {
            cnt += n & 1;
            n = n >> 1;
        }

        return cnt;
    }

    // 3) Optimal - Using Brian Kernighan's Algorithm
    public static int countSetBitsOptimal(int n) {
        int cnt = 0;

        while (n != 0) {
            n = n & (n - 1);
            cnt++;
        }

        return cnt;
    }
}