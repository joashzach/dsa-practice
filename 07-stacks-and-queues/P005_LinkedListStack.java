/*
 * Problem: P005 - Implement Stack Using Linked List
 * Topic: Stack, Linked List
 * Problem Link - https://takeuforward.org/practice/dsa/implement-stack-using-linkedlist
 */

/*
 * Concept:
 * A Stack follows LIFO (Last In, First Out).
 *
 * Implement a stack using a singly linked list.
 * Maintain a top pointer to track the topmost node.
 *
 * Operations:
 *
 * 1) push(x)
 *    Insert a new node at the beginning of the linked list.
 *    Update top to the new node.
 *
 * 2) pop()
 *    Remove the top node and return its value.
 *    Move top to the next node.
 *
 * 3) top()
 *    Return the value of the top node.
 *
 * 4) isEmpty()
 *    Check whether the stack is empty.
 *
 * Time Complexity:
 * push()    - O(1)
 * pop()     - O(1)
 * top()     - O(1)
 * isEmpty() - O(1)
 *
 * Space Complexity: O(N)
 */

class P005_LinkedListStack {

    class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    Node top = null;
    int size = 0;

    public P005_LinkedListStack() {

    }

    public void push(int x) {
        Node temp = new Node(x);
        temp.next = top;
        top = temp;
        size++;
    }

    public int pop() {
        if (top == null) {
            return -1;
        }

        Node temp = top;
        int val = temp.data;
        top = top.next;
        size--;

        return val;
    }

    public int top() {
        if (top == null) {
            return -1;
        }

        return top.data;
    }

    public boolean isEmpty() {
        return size == 0;
    }
}