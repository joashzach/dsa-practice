/*
 * Problem: XOR of Numbers in a Given Range
 * Topic: Bit Manipulation
 * Problem Link: https://takeuforward.org/practice/dsa/xor-of-numbers-in-a-given-range
 */

/*
 * 1) Optimal - Using XOR Properties.
 *
 *    Intuition: XOR from 1 to N follows a repeating pattern
 *    based on N % 4. We can calculate the XOR of any range
 *    by using prefix XOR.
 *
 *    Algorithm:
 *    1. Create a function to calculate XOR from 1 to N.
 *    2. If num % 4 == 1, return 1.
 *    3. If num % 4 == 2, return num + 1.
 *    4. If num % 4 == 3, return 0.
 *    5. Otherwise, return num.
 *    6. Calculate XOR from l to r using:
 *       func(l - 1) ^ func(r).
 *    7. Return the result.
 *
 *    Time Complexity: O(1)
 *    Space Complexity: O(1)
 */

public class P011_XORInGivenRange {

    // 1) Optimal
    public static int func(int num) {

        if (num % 4 == 1) return 1;
        if (num % 4 == 2) return num + 1;
        if (num % 4 == 3) return 0;
        else return num;
    }

    public static int findRangeXOR(int l, int r) {

        return func(l - 1) ^ func(r);
    }
}