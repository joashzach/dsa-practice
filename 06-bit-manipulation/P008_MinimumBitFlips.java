/*
 * Problem: Minimum Bit Flips to Convert Number
 * Topic: Bit Manipulation
 * Problem Link: https://leetcode.com/problems/minimum-bit-flips-to-convert-number/
 */

/*
 * 1) Optimal - Using XOR and Brian Kernighan's Algorithm.
 *
 *    Intuition: XOR gives 1 at positions where the bits of start
 *    and goal are different. Counting the set bits in the XOR
 *    result gives the minimum number of bit flips required.
 *
 *    Algorithm:
 *    1. Perform XOR between start and goal.
 *    2. Initialize a counter to 0.
 *    3. While the XOR result is not 0:
 *       a. Increment the counter.
 *       b. Remove the rightmost set bit using n = n & (n - 1).
 *    4. Return the counter.
 *
 *    Time Complexity: O(log N)
 *    Space Complexity: O(1)
 */

public class P008_MinimumBitFlips {

    // 1) Optimal
    public static int minBitFlips(int start, int goal) {

        int n = start ^ goal;

        int cnt = 0;

        while (n != 0) {
            cnt++;
            n = n & (n - 1);
        }

        return cnt;
    }
}