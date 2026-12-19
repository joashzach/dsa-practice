/*
 * Problem: Single Number II
 * Topic: Bit Manipulation
 * Problem Link: https://leetcode.com/problems/single-number-ii/
 */

/*
 * Problem Statement:
 * Given an integer array nums where every element appears three times
 * except for one element which appears exactly once, find the
 * single element and return it.
 */


/*
 * 1) Brute Force - Using HashMap.
 *
 *    Intuition:
 *    We can store the frequency of every element using a HashMap.
 *    The element having frequency 1 is our answer.
 *
 *    Algorithm:
 *    1. Create a HashMap to store elements and their frequencies.
 *    2. Traverse the array and update the frequency of each element.
 *    3. Traverse the HashMap.
 *    4. Return the element whose frequency is 1.
 *
 *    Time Complexity: O(N)
 *    Space Complexity: O(N)
 */


/*
 * 2) Better - Using Bit Manipulation (Bit Counting).
 *
 *    Intuition:
 *    Every number appears three times except one number.
 *    At every bit position, the set bits contributed by numbers
 *    appearing three times will be divisible by 3.
 *
 *    Therefore, if the count of set bits at a particular position
 *    gives remainder 1 when divided by 3, that bit belongs to
 *    the single number.
 *
 *    Algorithm:
 *    1. Initialize ans = 0.
 *    2. Iterate through all 32 bit positions (0 to 31).
 *    3. For every bit position, count the set bits across the array.
 *    4. If cnt % 3 == 1, set that bit in ans.
 *    5. Return ans.
 *
 *    Time Complexity: O(32 * N) = O(N)
 *    Space Complexity: O(1)
 */


/*
 * 3) Better - Using Sorting.
 *
 *    Intuition:
 *    After sorting, the elements appearing three times will be
 *    placed together.
 *
 *    We can check every third element to identify the number
 *    that does not follow the expected grouping.
 *
 *    Algorithm:
 *    1. Sort the array.
 *    2. Start iterating from index 1 with an increment of 3.
 *    3. Compare nums[i] with nums[i - 1].
 *    4. If they are different, nums[i - 1] is the single number.
 *    5. If no mismatch is found, return the last element.
 *
 *    Time Complexity: O(N log N) + O(N/3)
 *                     = O(N log N)
 *    Space Complexity: O(log N) auxiliary stack space for sorting.
 */


/*
 * 4) Optimal - Using Two Variables (ones and twos).
 *
 *    Intuition:
 *    We can solve this problem using bitwise operations without
 *    sorting or using extra space.
 *
 *    ones stores the bits that have appeared exactly once.
 *    twos stores the bits that have appeared exactly twice.
 *
 *    When a bit appears for the third time, it gets removed
 *    from both ones and twos.
 *
 *    Algorithm:
 *    1. Initialize ones = 0 and twos = 0.
 *    2. Traverse the array.
 *    3. Update ones using:
 *       ones = (ones ^ nums[i]) & ~twos;
 *    4. Update twos using:
 *       twos = (twos ^ nums[i]) & ~ones;
 *    5. Return ones.
 *
 *    Time Complexity: O(N)
 *    Space Complexity: O(1)
 */

import java.util.*;

public class P012_SingleNumberII {

    // 1) Brute Force - HashMap
    public static int singleNumberHashMap(int[] nums) {

        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {

            map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);
        }

        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {

            if (entry.getValue() == 1)
                return entry.getKey();
        }

        return -1;
    }


    // 2) Better - Bit Counting
    public static int singleNumberBitCount(int[] nums) {

        int ans = 0;

        for (int bitIndex = 0; bitIndex <= 31; bitIndex++) {

            int cnt = 0;

            for (int i = 0; i < nums.length; i++) {

                if ((nums[i] & (1 << bitIndex)) != 0) // Check if ith bit is set
                    cnt++;
            }

            if (cnt % 3 == 1)
                ans = ans | (1 << bitIndex); // Set the bit
        }

        return ans;
    }


    // 3) Better - Sorting
    public static int singleNumberSorting(int[] nums) {

        Arrays.sort(nums);

        for (int i = 1; i < nums.length; i += 3) {

            if (nums[i] != nums[i - 1])
                return nums[i - 1];
        }

        return nums[nums.length - 1];
    }


    // 4) Optimal - Using Ones and Twos Buckets
    public static int singleNumber(int[] nums) {

        int ones = 0;
        int twos = 0;

        for (int i = 0; i < nums.length; i++) {

            ones = (ones ^ nums[i]) & ~twos;

            twos = (twos ^ nums[i]) & ~ones;
        }

        return ones;
    }
}