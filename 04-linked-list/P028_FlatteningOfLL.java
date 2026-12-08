/*
 * Problem: Flattening of Linked List
 * Topic: Linked List, Recursion, Merge Sort
 * Problem Link: https://takeuforward.org/practice/dsa/flattening-of-ll
 */

/*
 * 1) Brute Force - Using ArrayList and Sorting.
 *
 *    Intuition: Collect all node values, sort them, and
 *    create a new flattened linked list using child pointers.
 *
 *    Algorithm:
 *    1. Traverse all next and child pointers.
 *    2. Store all node values in an ArrayList.
 *    3. Sort the ArrayList.
 *    4. Create a new linked list using child pointers.
 *    5. Return the new head.
 *
 *    Time Complexity: O(T log T)
 *    Space Complexity: O(T)
 *
 * 2) Optimal - Using Recursion and Merging.
 *
 *    Intuition: Since every child list is already sorted,
 *    recursively flatten the remaining lists and merge
 *    them with the current list.
 *
 *    Algorithm:
 *    1. Recursively flatten head.next.
 *    2. Merge the current child list with the flattened list.
 *    3. Compare node values and connect smaller nodes
 *       using child pointers.
 *    4. Attach the remaining nodes.
 *    5. Return the merged head.
 *
 *    Time Complexity: O(K * T)
 *    Space Complexity: O(K) auxiliary space for recursion.
 *
 *    T = Total number of nodes.
 *    K = Number of top-level lists.
 */

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class P028_FlatteningOfLL {

    static class ListNode {
        int val;
        ListNode next;
        ListNode child;

        ListNode() {
            val = 0;
            next = null;
            child = null;
        }

        ListNode(int data1) {
            val = data1;
            next = null;
            child = null;
        }

        ListNode(int data1, ListNode next1, ListNode next2) {
            val = data1;
            next = next1;
            child = next2;
        }
    }

    // 1) Brute Force
    public static ListNode solveBrute(ListNode head) {

        if (head == null) return null;

        List<Integer> list = new ArrayList<>();

        ListNode temp = head;
        ListNode nextTemp = null;

        while (temp != null) {
            nextTemp = temp.next;

            while (temp != null) {
                list.add(temp.val);
                temp = temp.child;
            }

            temp = nextTemp;
        }

        Collections.sort(list);

        ListNode newNode = new ListNode(list.get(0));
        head = newNode;
        temp = head;

        for (int i = 1; i < list.size(); i++) {
            newNode = new ListNode(list.get(i));
            temp.child = newNode;
            temp = temp.child;
        }

        temp.child = null;

        return head;
    }

    // 2) Optimal
    private static ListNode merge(ListNode list1, ListNode list2) {

        ListNode dummyNode = new ListNode(-1);
        ListNode res = dummyNode;

        while (list1 != null && list2 != null) {

            if (list1.val < list2.val) {
                res.child = list1;
                res = list1;
                list1 = list1.child;
            }
            else {
                res.child = list2;
                res = list2;
                list2 = list2.child;
            }
        }

        if (list1 != null) res.child = list1;
        if (list2 != null) res.child = list2;

        return dummyNode.child;
    }

    public static ListNode solveOptimal(ListNode head) {

        if (head == null || head.next == null) return head;

        ListNode mergedHead = solveOptimal(head.next);

        head = merge(head, mergedHead);

        return head;
    }
}