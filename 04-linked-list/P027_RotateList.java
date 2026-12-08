/*
 * Problem: Rotate List
 * Topic: Linked List
 * Problem Link: https://leetcode.com/problems/rotate-list/
 */

/*
 * 1) Optimal - Using Circular Linked List.
 *
 *    Intuition: Rotate the list by connecting the tail to the
 *    head, temporarily forming a circular linked list. Find
 *    the new last node and break the circle.
 *
 *    Algorithm:
 *    1. Handle empty and single-node lists.
 *    2. Find the length and tail of the list.
 *    3. Reduce k using k % len to handle large rotations.
 *       (Eg: if k=13, 13=5+5+3, so we should do k=k%len to get k=3)
 *    4. If k becomes 0, return the original list.
 *    5. Connect the tail to the head to form a circle.
 *    6. Find the new last node at position len - k.
 *    7. Set head to the next node and break the circle.
 *
 *    Time Complexity: O(n)
 *    Space Complexity: O(1)
 */

public class P027_RotateList {

    static class ListNode {
        int val;
        ListNode next;

        ListNode() {
            val = 0;
            next = null;
        }

        ListNode(int val) {
            this.val = val;
            this.next = null;
        }

        ListNode(int val, ListNode next) {
            this.val = val;
            this.next = next;
        }
    }

    // 1) Optimal
    public static ListNode rotateRight(ListNode head, int k) {
        if (head == null || head.next == null) return head;

        ListNode temp = head;
        ListNode tail = head;
        int len = 1;

        while (tail.next != null) {
            tail = tail.next;
            len++;
        }

        k = k % len;

        if (k == 0) return head;

        tail.next = head;

        int newLastNode = len - k;

        while (newLastNode > 1) {
            temp = temp.next;
            newLastNode--;
        }

        head = temp.next;
        temp.next = null;

        return head;
    }
}