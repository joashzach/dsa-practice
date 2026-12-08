/*
 * Problem: Remove Duplicates from Sorted DLL
 * Topic: Doubly Linked List
 * Problem Link: https://takeuforward.org/practice/dsa/remove-duplicates-from-sorted-doubly-linked-list
 */

/*
 * 1) Optimal - Using Pointer Manipulation.
 *
 *    Intuition: Since the DLL is sorted, duplicates will
 *    always be adjacent. Compare each node with its previous
 *    node and delete it if both values are equal.
 *
 *    Algorithm:
 *    1. Start temp from head.next.
 *    2. Compare temp with temp.prev.
 *    3. If values are equal, delete temp by updating pointers.
 *    4. Move temp to the next node.
 *    5. Return head.
 *
 *    Time Complexity: O(n)
 *    Space Complexity: O(1)
 */

public class P025_RemoveDuplicatesFromSortedDLL {

    static class ListNode {
        int val;
        ListNode next;
        ListNode prev;

        ListNode() {
            val = 0;
            next = null;
            prev = null;
        }

        ListNode(int data1) {
            val = data1;
            next = null;
            prev = null;
        }

        ListNode(int data1, ListNode next1, ListNode prev1) {
            val = data1;
            next = next1;
            prev = prev1;
        }
    }

    // 1) Optimal
    public static ListNode removeDuplicates(ListNode head) {

        if (head == null || head.next == null) return head;

        ListNode temp = head.next;
        ListNode prevNode = null;

        while (temp != null) {
            prevNode = temp.prev;
            ListNode nextNode = temp.next;

            if (prevNode.val == temp.val) {
                prevNode.next = nextNode;

                if (nextNode != null) {
                    nextNode.prev = prevNode;
                }
            }

            temp = nextNode;
        }

        return head;
    }
}