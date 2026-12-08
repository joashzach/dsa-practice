/*
 * Problem: Delete All Occurrences of a Key in DLL
 * Topic: Doubly Linked List
 * Problem Link: https://takeuforward.org/practice/dsa/delete-all-occurrences-of-a-key-in-dll
 */

/*
 * 1) Optimal - Using Pointer Manipulation.
 *
 *    Intuition: Traverse the DLL and delete nodes matching
 *    the target by updating their previous and next pointers.
 *
 *    Algorithm:
 *    1. Traverse the list using temp.
 *    2. Store temp.prev and temp.next before deletion.
 *    3. If temp.val == target:
 *       - If deleting the head, update head and head.prev.
 *       - If deleting the last node, update prevNode.next.
 *       - Otherwise, connect prevNode and nextNode.
 *    4. Move temp to the saved nextNode.
 *    5. Return the updated head.
 *
 *    Time Complexity: O(n)
 *    Space Complexity: O(1)
 */

public class P023_DeleteAllOccurrencesOfKeyInDLL {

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
    public static ListNode deleteAllOccurrences(ListNode head, int target) {
        ListNode temp = head;

        while (temp != null) {
            ListNode prevNode = temp.prev;
            ListNode nextNode = temp.next;

            if (temp.val == target) {

                // Delete head node
                if (temp == head) {
                    head = nextNode;

                    if (head != null) {
                        head.prev = null;
                    }
                }

                // Delete last node
                else if (nextNode == null) {
                    prevNode.next = null;
                }

                // Delete middle node
                else {
                    prevNode.next = nextNode;
                    nextNode.prev = prevNode;
                }
            }

            temp = nextNode;
        }

        return head;
    }
}