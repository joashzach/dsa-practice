/*
 * Problem: Implement Stack Using Arrays
 * Topic: Stack, Array
 * Problem Link: https://takeuforward.org/practice/dsa/implement-stack-using-arrays
 */

/*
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
 * 4) isEmpty()
 *    Checks whether the stack is empty.
 *
 * Time Complexity:
 * push()    - O(1)
 * pop()     - O(1)
 * top()     - O(1)
 * isEmpty() - O(1)
 *
 * Space Complexity: O(N)
 */

class P001_ImplementStackUsingArrays {

    private int[] arr;
    private int top; 

    public P001_ImplementStackUsingArrays() {
        arr = new int[1000];
        top = -1;
    }

    public void push(int x) {
       top++;
       arr[top] = x;
    }

    public int pop() {
      if (top == -1) return -1;
      return arr[top--];
    }

    public int top() {
        if (top == -1) return -1;
        return arr[top];
    }

    public boolean isEmpty() {
        if (top == -1) return true;
        else return false;
    }
}