/*
 * Problem: P002 - Implement Queue Using Arrays
 * Topic: Queue, Array
 * Problem Link: https://takeuforward.org/practice/dsa/implement-queue-using-arrays
 */

/*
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
 * 4) isEmpty()
 *    Checks whether the queue is empty.
 *
 * Time Complexity:
 * push()    - O(1)
 * pop()     - O(1)
 * peek()    - O(1)
 * isEmpty() - O(1)
 *
 * Space Complexity: O(N)
 */

class P002_ImplementQueueUsingArrays {
    private int[] q;
    private int start;
    private int end;
    private int arrSize;
    private int size = 1000;

    public P002_ImplementQueueUsingArrays() {
        q = new int[size];
        start = -1;
        end = -1;
        arrSize = 0;
    }

    public void push(int x) {
       if(arrSize == size) return;
       if(arrSize == 0){
        start = 0;
        end = 0;
       }
       else 
        end = (end + 1) % size;

        q[end] = x;
        arrSize++;
    }

    public int pop() {
      if(arrSize == 0) return -1;
      int el = q[start];
      if(arrSize == 1) {
        start = -1;
        end = -1;
      }
      else  
        start = (start + 1) % size;
      arrSize--;
      return el;
    }

    public int peek() {
        if (arrSize == 0) return -1;
        return q[start];
    }

    public boolean isEmpty() {
        return arrSize == 0;
    }
}