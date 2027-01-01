
/*
 * Problem: Online Stock Span
 * Topic: Stack, Monotonic Stack
 * Link: https://leetcode.com/problems/online-stock-span/
 */

/*
 * 1) Brute Force
 *
 *    Intuition:
 *    Store all previous stock prices.
 *    Traverse backwards to count consecutive prices <= current price.
 *
 *    Algorithm:
 *    1. Add the current price to the prices list.
 *    2. Traverse backwards from the previous day.
 *    3. Count consecutive prices less than or equal to the current price.
 *    4. Stop when a greater price is found.
 *
 *    Time Complexity: O(n) per next() call
 *    Space Complexity: O(n)
 *
 *
 * 2) Optimal - Monotonic Stack
 *
 *    Intuition:
 *    Maintain a decreasing stack of {price, index}.
 *    Pop all previous prices less than or equal to the current price.
 *    - Previous Greater Element
 *
 *    Algorithm:
 *    1. Increment the current index.
 *    2. Pop elements with prices <= current price.
 *    3. Calculate the span using the nearest greater price index.
 *    4. Push the current price and index into the stack.
 *
 *    Time Complexity: Amortized O(1) per next() call
 *    Space Complexity: O(n)
 */

import java.util.*;

public class P027_OnlineStockSpan {

    // 1) Brute Force
    static class StockSpannerBrute {

        List<Integer> prices;

        public StockSpannerBrute() {
            prices = new ArrayList<>();
        }

        public int next(int price) {
            prices.add(price);
            int cnt = 1;

            for (int i = prices.size() - 2; i >= 0; i--) {
                if (prices.get(i) <= price)
                    cnt++;
                else
                    break;
            }

            return cnt;
        }
    }

    // 2) Optimal - Monotonic Stack
    static class StockSpannerOptimal {

        Stack<int[]> st;
        int ind;

        public StockSpannerOptimal() {
            st = new Stack<>();
            ind = -1;
        }

        public int next(int price) {

            ind++;

            while (!st.isEmpty() && st.peek()[0] <= price)
                st.pop();

            int ans = ind - (st.isEmpty() ? -1 : st.peek()[1]);

            st.push(new int[]{price, ind});

            return ans;
        }
    }
}
