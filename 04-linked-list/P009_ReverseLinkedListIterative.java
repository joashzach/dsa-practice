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
 * 2) Optimal - Iterative Pointer Manipulation.
 *
 *    Intuition: Reverse the links between nodes one by one
 *    without losing access to the remaining list.
 *
 *    Algorithm:
 *    1. Initialize prevNode as null and temp at head.
 *    2. Store temp.next in nextNode to preserve the remaining list
 *       before changing the current node's link.
 *    3. Point temp.next to prevNode to reverse the link.
 *    4. Move prevNode to temp and temp to nextNode.
 *    5. Repeat until temp becomes null and return prevNode.
 *
 *    Time Complexity: O(n)
 *    Space Complexity: O(1)
 */

import java.util.ArrayDeque;
import java.util.Deque;

public class P009_ReverseLinkedListIterative {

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

    // 2) Optimal - Iterative
    public static ListNode solveOptimal(ListNode head) {
        ListNode temp = head;
        ListNode prevNode = null;

        while (temp != null) {
            ListNode nextNode = temp.next;
            temp.next = prevNode;

            prevNode = temp;
            temp = nextNode;
        }

        return prevNode;
    }
}