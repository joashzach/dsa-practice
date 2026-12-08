/*
 * Problem: Reverse Nodes in K-Group
 * Topic: Linked List, Recursion / Pointer Manipulation
 * Problem Link: https://leetcode.com/problems/reverse-nodes-in-k-group/
 */

/*
 * 1) Optimal - Using Iterative Reversal.
 *
 *    Intuition: Reverse the linked list in groups of k nodes.
 *    Only complete groups of k nodes should be reversed.
 *    If fewer than k nodes remain, leave them unchanged.
 *
 *    Algorithm:
 *    1. Find the kth node from the current node.
 *    2. If the kth node does not exist, stop because the
 *       remaining nodes are fewer than k and must stay unchanged.
 *    3. Store the node after the current group and disconnect
 *       the group by setting kNode.next = null.
 *    4. Reverse the current group using iterative reversal.
 *    5. Connect the reversed group:
 *       - Update head if it is the first group.
 *       - Otherwise, connect the previous group's tail
 *         to the new group's head.
 *    6. The original group's head becomes its tail.
 *       Update prevNode and move temp to the next group.
 *    7. Repeat until all complete groups are reversed.
 *
 *    Time Complexity: O(n)
 *    Space Complexity: O(1)
 */

public class P026_ReverseNodesInKGroup {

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

    private ListNode findKNode(ListNode head, int k) {
        ListNode temp = head;

        while (temp != null && k > 1) {
            temp = temp.next;
            k--;
        }

        return temp;
    }

    private void reverseLL(ListNode head) {
        ListNode temp = head;
        ListNode prevNode = null;

        while (temp != null) {
            ListNode nextNode = temp.next;
            temp.next = prevNode;
            prevNode = temp;

            temp = nextNode;
        }
    }

    // 1) Optimal
    public ListNode reverseKGroup(ListNode head, int k) {
        ListNode temp = head;
        ListNode prevNode = null;

        while (temp != null) {
            ListNode kNode = findKNode(temp, k);

            if (kNode == null) {
                if (prevNode != null) prevNode.next = temp;
                break;
            }

            ListNode nextNode = kNode.next;
            kNode.next = null;

            reverseLL(temp);

            if (temp == head) head = kNode;
            else {
                prevNode.next = kNode;
            }

            prevNode = temp;
            temp = nextNode;
        }

        return head;
    }
}