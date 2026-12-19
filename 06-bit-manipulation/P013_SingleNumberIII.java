/*
 * Problem: Single Number III
 * Topic: Bit Manipulation
 * Problem Link: https://leetcode.com/problems/single-number-iii/
 */

/*
 * 1) Brute Force - Using HashMap.
 *
 *    Intuition: Store the frequency of each element and find
 *    the two elements having frequency 1.
 *
 *    Algorithm:
 *    1. Create a HashMap to store element frequencies.
 *    2. Traverse the array and update the frequency of each element.
 *    3. Traverse the HashMap and collect elements having frequency 1.
 *    4. Return the answer array.
 *
 *    Time Complexity: O(N)
 *    Space Complexity: O(N)
 */


/*
 * 2) Optimal - Using XOR and Bit Manipulation.
 *
 *    Intuition: XOR of the entire array gives XOR of the two
 *    unique numbers. Find a set bit to separate them into groups.
 *
 *    Algorithm:
 *    1. XOR all elements of the array.
 *    2. Find the rightmost set bit using:
 *       rightmost = (XOR & (XOR - 1)) ^ XOR.
 *    3. Initialize b1 = 0 and b2 = 0.
 *    4. Traverse the array:
 *       - If (num & rightmost) != 0, XOR num with b1.
 *       - Otherwise, XOR num with b2.
 *    5. Return {b1, b2}.
 *
 *    Time Complexity: O(N)
 *    Space Complexity: O(1)
 */

import java.util.*;

public class P013_SingleNumberIII {

    // 1) Brute Force - HashMap
    public static int[] singleNumberHashMap(int[] nums) {

        HashMap<Integer, Integer> map = new HashMap<>();

        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        int[] ans = new int[2];
        int index = 0;

        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            if (entry.getValue() == 1) {
                ans[index++] = entry.getKey();
            }
        }

        return ans;
    }

    // 2) Optimal - XOR + Bit Manipulation
    public static int[] singleNumber(int[] nums) {

        long XOR = 0;

        for (int num : nums)
            XOR = XOR ^ num;

        long rightmost = (XOR & (XOR - 1)) ^ XOR;

        int b1 = 0;
        int b2 = 0;

        for (int num : nums) {
            if ((num & rightmost) != 0)
                b1 = b1 ^ num;
            else
                b2 = b2 ^ num;
        }

        return new int[]{b1, b2};
    }
}