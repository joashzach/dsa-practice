/*
 * Problem: Middle of the Linked List
 * Topic: Linked List
 * Problem Link: https://leetcode.com/problems/middle-of-the-linked-list/
 */

/*
 * 1) Brute Force - Count nodes and traverse to the middle position.
 *
 *    Intuition: Find the length of the list to determine its middle position.
 *
 *    Algorithm:
 *    1. Traverse the list and count the nodes.
 *    2. Calculate k = len / 2 + 1.
 *    3. Traverse again to the kth node and return it.
 *
 *    Time Complexity: O(n)
 *    Space Complexity: O(1)
 *
 * 2) Optimal - Using Slow and Fast Pointers.
 *
 *    Intuition: Move slow one step and fast two steps.
 *    When fast reaches the end, slow is at the middle.
 *
 *    Algorithm:
 *    1. Initialize slow and fast at head.
 *    2. Move slow one step and fast two steps.
 *    3. For an even number of nodes, fast becomes null.
 *    4. For an odd number of nodes, fast.next becomes null.
 *    5. Return slow.
 *
 *    Time Complexity: O(n)
 *    Space Complexity: O(1)
 */

public class P008_MiddleOfTheLinkedList {

    static class ListNode {
        int val;
        ListNode next;

        ListNode() {
            val = 0;
            next = null;
        }

        ListNode(int data1) {
            val = data1;
            next = null;
        }

        ListNode(int data1, ListNode next1) {
            val = data1;
            next = next1;
        }
    }

    // 1) Brute Force
    public static ListNode solveBrute(ListNode head) {
        int len = 0;
        ListNode temp = head;

        while (temp != null) {
            len++;
            temp = temp.next;
        }

        int k = len / 2 + 1;
        temp = head;

        for (int i = 1; i < k; i++) {
            temp = temp.next;
        }

        return temp;
    }

    // 2) Optimal
    public static ListNode solveOptimal(ListNode head) {
        if (head == null) return null;

        ListNode slow = head;
        ListNode fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        return slow;
    }
}