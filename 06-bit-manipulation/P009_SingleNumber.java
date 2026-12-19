/*
 * Problem: Single Number
 * Topic: Bit Manipulation
 * Problem Link: https://leetcode.com/problems/single-number/
 */

/*
 * 1) Optimal - Using XOR.
 *
 *    Intuition: XOR of two identical numbers is 0, and XOR
 *    of any number with 0 gives the number itself.
 *    Since every number appears twice except one, XOR
 *    cancels out the duplicate numbers and leaves the
 *    single number.
 *
 *    Algorithm:
 *    1. Initialize XOR = 0.
 *    2. Traverse the array.
 *    3. Perform XOR between XOR and each array element.
 *    4. Return the final XOR value.
 *
 *    Time Complexity: O(N)
 *    Space Complexity: O(1)
 */

public class P009_SingleNumber {

    // 1) Optimal
    public static int singleNumber(int[] nums) {

        int XOR = 0;

        for (int num : nums)
            XOR = XOR ^ num;

        return XOR;
    }
}