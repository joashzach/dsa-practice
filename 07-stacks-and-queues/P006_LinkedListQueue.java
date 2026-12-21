/*
 * Problem: P006 - Implement Queue Using Linked List
 * Topic: Queue, Linked List
 * Problem Link: https://takeuforward.org/practice/dsa/implement-queue-using-linkedlist
 */

/*
 * Concept:
 * A Queue follows FIFO (First In, First Out).
 *
 * Implement a queue using a singly linked list.
 * Maintain two pointers:
 * start -> Front of the queue.
 * end   -> Rear of the queue.
 *
 * Operations:
 *
 * 1) push(x)
 *    Insert a new node at the end of the linked list.
 *    Update the end pointer.
 *
 * 2) pop()
 *    Remove the front node and return its value.
 *    Move start to the next node.
 *
 * 3) peek()
 *    Return the front element without removing it.
 *
 * 4) isEmpty()
 *    Check whether the queue is empty.
 *
 * Time Complexity:
 * push()    - O(1)
 * pop()     - O(1)
 * peek()    - O(1)
 * isEmpty() - O(1)
 *
 * Space Complexity: O(N)
 */

class P006_LinkedListQueue {

    class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    Node start = null;
    Node end = null;
    int size = 0;

    public P006_LinkedListQueue() {

    }

    public void push(int x) {

        Node temp = new Node(x);

        if (start == null) {
            start = temp;
            end = temp;
        }
        else {
            end.next = temp;
            end = end.next;
        }

        size++;
    }

    public int pop() {

        if (start == null) return -1;

        int val = start.data;
        start = start.next;
        size--;

        if (start == null) {
            end = null;
        }

        return val;
    }

    public int peek() {

        if (start == null) return -1;

        return start.data;
    }

    public boolean isEmpty() {
        return size == 0;
    }
}