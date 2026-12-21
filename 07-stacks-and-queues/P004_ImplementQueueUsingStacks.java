/*
 * Problem: P004 - Implement Queue Using Stacks
 * Topic: Queue, Stack
 * Problem Link: https://leetcode.com/problems/implement-queue-using-stacks/
 */

/*
 * Concept:
 * A Queue follows FIFO (First In, First Out), whereas
 * a Stack follows LIFO (Last In, First Out).
 *
 * We implement a queue using two stacks (s1 and s2).
 *
 * Operations:
 *
 * 1) push(x)
 *    Inserts an element at the rear of the queue.
 *
 * 2) pop()
 *    Removes and returns the front element.
 *
 * 3) peek()
 *    Returns the front element without removing it.
 *
 * 4) empty()
 *    Checks whether the queue is empty.
 *
 * 1) Brute Force:
 *    During every push, move all elements from s1 to s2,
 *    insert the new element, and move them back to s1.
 *
 *    Time Complexity:
 *    push()  - O(N)
 *    pop()   - O(1)
 *    peek()  - O(1)
 *    empty() - O(1)
 *
 * 2) Optimal:
 *    Insert elements directly into s1.
 *    Transfer elements from s1 to s2 only when s2 is empty 
 *    and pop or peek from s2.
 *
 *    Time Complexity:
 *    push()  - O(1)
 *    pop()   - Amortized O(1)
 *    peek()  - Amortized O(1)
 *    empty() - O(1)
 *
 * Space Complexity: O(N)
 */

import java.util.Deque;
import java.util.ArrayDeque;

// 1) Brute Force

class P004_ImplementQueueUsingStacksBrute {

    private Deque<Integer> s1 = new ArrayDeque<>();
    private Deque<Integer> s2 = new ArrayDeque<>();

    public P004_ImplementQueueUsingStacksBrute() {
        
    }
    
    public void push(int x) {
        while (s1.size() != 0) {
            s2.push(s1.peek());
            s1.pop();
        }

        s1.push(x);

        while (s2.size() != 0) {
            s1.push(s2.peek());
            s2.pop();
        }
    }
    
    public int pop() {
        return s1.pop();
    }
    
    public int peek() {
        return s1.peek();
    }
    
    public boolean empty() {
        return s1.isEmpty();
    }
}


// 2) Optimal - Two Stacks

class P004_ImplementQueueUsingStacksOptimal {

    private Deque<Integer> s1 = new ArrayDeque<>();
    private Deque<Integer> s2 = new ArrayDeque<>();

    public P004_ImplementQueueUsingStacksOptimal() {
        
    }
    
    public void push(int x) {
        s1.push(x);
    }
    
    public int pop() {
        if (s2.size() != 0) {
            return s2.pop();
        } else {
            while (s1.size() != 0) {
                s2.push(s1.peek());
                s1.pop();
            }
            return s2.pop();
        }
    }
    
    public int peek() {
        if (s2.size() != 0) {
            return s2.peek();
        } else {
            while (s1.size() != 0) {
                s2.push(s1.peek());
                s1.pop();
            }
            return s2.peek();
        }
    }
    
    public boolean empty() {
        return s1.isEmpty() && s2.isEmpty();
    }
}