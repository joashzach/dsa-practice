
/*
 * Problem: Asteroid Collision
 * Topic: Arrays, Stack
 * Link: https://leetcode.com/problems/asteroid-collision/
 */

/*
 * 1) Optimal - Using Stack
 *
 *    Intuition:
 *    Store surviving asteroids in a stack.
 *    Resolve collisions when a negative asteroid meets a positive one.
 *
 *    Algorithm:
 *    1. Push positive asteroids directly into the stack.
 *    2. For negative asteroids, check for collisions with positive
 *       asteroids at the top of the stack.
 *    3. Pop smaller asteroids.
 *    4. If both are equal, destroy both.
 *    5. If the stack top is larger, destroy the current asteroid.
 *    6. Push the current asteroid if it survives.
 *
 *    Time Complexity: O(n)
 *    Space Complexity: O(n)
 */

import java.util.*;

public class P021_AsteroidCollision {

    public static int[] solveOptimal(int[] asteroids) {
        Stack<Integer> st = new Stack<>();

        for (int i = 0; i < asteroids.length; i++) {
            int curr = asteroids[i];

            // If current element is +ve
            if (curr > 0) st.push(curr);

            // If current element is -ve
            else {
                while (!st.isEmpty() && st.peek() > 0 && Math.abs(curr) > st.peek()) 
                    st.pop();
                
                if (!st.isEmpty() && st.peek() == Math.abs(curr)) 
                    st.pop();
                
                // Only push -ve if stack is empty or top ellement is -ve
                else if (st.isEmpty() || st.peek() < 0) 
                    st.push(curr);
            }
        }

        int[] ans = new int[st.size()];

        for (int i = 0; i < st.size(); i++) {
            ans[i] = st.get(i);
        }

        return ans;
    }
}
