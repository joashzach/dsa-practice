/*
 * Problem: Find Pairs with Given Sum in Doubly Linked List
 * Topic: Doubly Linked List, Two Pointers
 * Problem Link: https://takeuforward.org/practice/dsa/find-pairs-with-given-sum-in-doubly-linked-list
 */

/*
 * 1) Brute Force - Using Nested Loops.
 *
 *    Intuition: Check every possible pair of nodes and store
 *    the pairs whose sum equals the target.
 *
 *    Algorithm:
 *    1. Initialize t1 at the head.
 *    2. Initialize t2 at t1.next.
 *    3. Traverse using t2 and check the sum.
 *    4. If the sum equals target, store the pair.
 *    5. If the sum exceeds target, stop the inner loop
 *       because the list is sorted and further sums will
 *       only increase.
 *    6. Move t1 forward and repeat.
 *
 *    Time Complexity: O(n^2)
 *    Space Complexity: O(1) auxiliary space
 *
 * 2) Optimal - Using Two Pointers.
 *
 *    Intuition: Since the DLL is sorted, use two pointers
 *    starting from opposite ends to find pairs efficiently.
 *
 *    Algorithm:
 *    1. Initialize left at head and right at the tail.
 *    2. If the sum is smaller than target, move left forward.
 *    3. If the sum is greater than target, move right backward.
 *    4. If the sum equals target, store the pair and move
 *       both pointers inward.
 *    5. Continue until the pointers meet or cross.
 *
 *    Time Complexity: O(n)
 *    Space Complexity: O(1) auxiliary space
 */

import java.util.ArrayList;
import java.util.List;

// Definition of Doubly Linked List Node
class ListNode {
    int val;
    ListNode next;
    ListNode prev;

    ListNode(int val) {
        this.val = val;
        this.next = null;
        this.prev = null;
    }
}

public class P024_FindPairsWithGivenSumInDoublyLinkedList {

    // 1) Brute Force
    public static List<List<Integer>> solveBrute(ListNode head, int target) {
        List<List<Integer>> list = new ArrayList<>();

        ListNode t1 = head;
        ListNode t2 = null;

        while (t1 != null) {
            t2 = t1.next;

            while (t2 != null && t1.val + t2.val <= target) {
                if (t1.val + t2.val == target) {
                    list.add(List.of(t1.val, t2.val));
                }

                t2 = t2.next;
            }

            t1 = t1.next;
        }

        return list;
    }

    // 2) Optimal
    public static List<List<Integer>> solveOptimal(ListNode head, int target) {
        List<List<Integer>> list = new ArrayList<>();

        if (head == null || head.next == null) {
            return list;
        }

        ListNode left = head;
        ListNode right = head;

        // Find the tail
        while (right.next != null) {
            right = right.next;
        }

        // Two pointer approach
        while (left != right && left.prev != right) {

            int sum = left.val + right.val;

            if (sum < target) {
                left = left.next;
            }
            else if (sum > target) {
                right = right.prev;
            }
            else {
                list.add(List.of(left.val, right.val));

                left = left.next;
                right = right.prev;
            }
        }

        return list;
    }
}