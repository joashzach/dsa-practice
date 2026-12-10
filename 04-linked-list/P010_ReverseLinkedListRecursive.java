/*
 * Problem: Reverse Linked List
 * Topic: Linked List
 * Problem Link: https://leetcode.com/problems/reverse-linked-list/
 */

/*
 * 1) Brute Force - Using a Stack.
 *
 *    Intuition: Store node values in a stack and retrieve them
 *    in reverse order to update the list.
 *
 *    Algorithm:
 *    1. Traverse the list and push all values into a stack.
 *    2. Traverse again and update node values by popping the stack.
 *    3. Return head.
 *
 *    Time Complexity: O(n)
 *    Space Complexity: O(n)
 *
 * 2) Optimal - Recursive Pointer Manipulation.
 *
 *    Intuition: Recursively reverse the remaining list, then
 *    adjust the links to place the current node at the end.
 *
 *    Algorithm:
 *    1. If the list is empty or has one node, return head 
 *       Base Case - where the LL meets its end and should
 *       start backtracking.
 *    2. Recursively reverse the list starting from head.next.
 *       - Passes head.next to the same function
 *    3. After getting the newHead, store head.next in front.
 *    4. Point front.next to head to reverse the link.
 *    5. Set head.next to null and return newHead.
 *
 *    Time Complexity: O(n)
 *    Space Complexity: O(n) due to recursion stack.
 */

import java.util.ArrayDeque;
import java.util.Deque;

public class P010_ReverseLinkedListRecursive {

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
        ListNode temp = head;
        Deque<Integer> stack = new ArrayDeque<>();

        while (temp != null) {
            stack.push(temp.val);
            temp = temp.next;
        }

        temp = head;

        while (temp != null) {
            temp.val = stack.pop();
            temp = temp.next;
        }

        return head;
    }

    // 2) Optimal - Recursive
    public static ListNode solveOptimal(ListNode head) {
        if (head == null || head.next == null) {
            return head;
        }

        ListNode newHead = solveOptimal(head.next);

        ListNode front = head.next;
        front.next = head;
        head.next = null;

        return newHead;
    }
}