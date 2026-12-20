/*
 * Problem: P003 - Implement Stack Using Queues
 * Topic: Stack, Queue
 * Problem Link: https://leetcode.com/problems/implement-stack-using-queues/
 */

/*
 * Concept:
 * A Stack follows LIFO (Last In, First Out), whereas
 * a Queue follows FIFO (First In, First Out).
 *
 * We implement a stack using a single queue by rearranging
 * the elements after every insertion.
 *
 * Operations:
 *
 * 1) push(x)
 *    Inserts an element at the top of the stack.
 *
 * 2) pop()
 *    Removes and returns the topmost element.
 *
 * 3) top()
 *    Returns the topmost element without removing it.
 *
 * 4) empty()
 *    Checks whether the stack is empty.
 *
 * Important:
 * We store the original queue size in 'n' before inserting
 * the new element.
 *
 * This is because we only want to rotate the previously
 * existing elements, not the newly inserted element.
 *
 * After inserting x, we move all the older elements from
 * the front to the rear. This brings x to the front,
 * maintaining the LIFO behaviour of a stack.
 *
 * Time Complexity:
 * push()  - O(N)
 * pop()   - O(1)
 * top()   - O(1)
 * empty() - O(1)
 *
 * Space Complexity: O(N)
 */

import java.util.Queue;
import java.util.ArrayDeque;

class P003_ImplementStackUsingQueues {

    Queue<Integer> queue = new ArrayDeque<>();

    public P003_ImplementStackUsingQueues() {
        
    }
    
    public void push(int x) {
        int n = queue.size();
        queue.add(x);

        for(int i = 0; i < n; i++)
            queue.add(queue.remove());
    }
    
    public int pop() {
        return queue.remove();
    }
    
    public int top() {
        return queue.peek();
    }
    
    public boolean empty() {
        return queue.isEmpty();
    }
}