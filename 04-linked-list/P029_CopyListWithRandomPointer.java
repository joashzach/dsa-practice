
 /*
 * Problem: Copy List with Random Pointer
 * Topic: Linked List, Hashing, Pointer Manipulation
 * Problem Link: https://leetcode.com/problems/copy-list-with-random-pointer/
 */

/*
 * 1) Brute Force - Using HashMap.
 *
 *    Intuition: Use a HashMap to store the mapping between
 *    original nodes and their corresponding cloned nodes.
 *
 *    Algorithm:
 *    1. Traverse the original linked list and create a copy
 *       of each node.
 *    2. Store the original node and its cloned node as a
 *       key-value pair in the HashMap.
 *    3. Traverse the original list again.
 *    4. Connect the next and random pointers of cloned nodes
 *       using the HashMap.
 *    5. Return the cloned head using map.get(head).
 *
 *    Time Complexity: O(n)
 *    Space Complexity: O(n)
 *
 * 2) Optimal - Using Inserting Copy Nodes.
 *
 *    Intuition: Insert each copied node immediately after its
 *    original node. This allows random pointers to be connected
 *    without using an extra HashMap.
 *
 *    Algorithm:
 *    1. Create a copy of each node and insert it between the
 *       nodes of the original linked list.
 *    2. Connect the random pointers of cloned nodes using
 *       temp.random.next.
 *    3. Separate the original and cloned linked lists by
 *       correctly connecting their next pointers.
 *    4. Use a dummy node to build the cloned linked list
 *       and maintain its head.
 *    5. Return dummyNode.next as the cloned head.
 *
 *    Time Complexity: O(n)
 *    Space Complexity: O(1) auxiliary space.
 */

import java.util.HashMap;

public class P029_CopyListWithRandomPointer {

    static class Node {
        int val;
        Node next;
        Node random;

        Node(int val) {
            this.val = val;
            this.next = null;
            this.random = null;
        }
    }

    // 1) Brute Force
    public static Node solveBrute(Node head) {

        if (head == null) return null;

        HashMap<Node, Node> map = new HashMap<>();

        Node temp = head;

        while (temp != null) {
            Node copyNode = new Node(temp.val);
            map.put(temp, copyNode);
            temp = temp.next;
        }

        temp = head;

        while (temp != null) {

            Node copyNode = map.get(temp);

            copyNode.next = map.get(temp.next);
            copyNode.random = map.get(temp.random);

            temp = temp.next;
        }

        return map.get(head);
    }

    // 2) Optimal
    public static Node solveOptimal(Node head) {

        if (head == null) return null;

        Node temp = head;
        
        // Inserting the copy nodes in between
        while (temp != null) {
            Node copyNode = new Node(temp.val);
            copyNode.next = temp.next;
            temp.next = copyNode;

            temp = temp.next.next;
        }

        // Connecting the random pointers
        temp = head;

        while (temp != null) {
            Node copyNode = temp.next;

            if (temp.random != null) {
                copyNode.random = temp.random.next;
            } else {
                copyNode.random = null;
            }

            temp = temp.next.next;
        }

        // Connecting the next pointers of original LL and cloned LL
        temp = head;
        Node dummyNode = new Node(-1);
        Node res = dummyNode;

        while (temp != null) {
            res.next = temp.next;
            res = res.next;

            temp.next = res.next;
            temp = temp.next;
        }

        return dummyNode.next;
    }
}
