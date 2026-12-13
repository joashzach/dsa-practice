/*
 * Problem: N-Queens
 * Topic: Recursion / Backtracking
 * Problem Link: https://leetcode.com/problems/n-queens/
 */

/*
 * 1) Optimal - Using Recursion, Backtracking and Hashing.
 *
 *    Intuition: Place one queen in each column while ensuring
 *    no two queens attack each other.
 *
 *    Use arrays to track occupied rows and diagonals so that
 *    each position can be checked in O(1) time.
 *
 *    Algorithm:
 *    1. Start placing queens from column 0.
 *    2. If all n columns are filled, add a copy of the board to ans.
 *    3. Try every row in the current column.
 *    4. Check whether the row and both diagonals are unoccupied.
 *    5. If safe, place the queen and mark the row and diagonals.
 *    6. Recursively explore the next column.
 *    7. Backtrack by removing the queen and resetting the markers.
 *
 *    Time Complexity: O(n!) - At most n choices for the first
 *    column, n - 1 for the second, and so on.
 *    Space Complexity: O(n) - Recursion stack and tracking arrays,
 *    excluding the board and answer list.
 */

import java.util.*;

public class P020_NQueens {

    // 1) Optimal
    public static List<List<String>> solveNQueens(int n) {
        List<List<String>> ans = new ArrayList<>();
        List<String> board = new ArrayList<>();

        String s = ".".repeat(n);

        for (int i = 0; i < n; i++) {
            board.add(s);
        }

        int[] leftRow = new int[n];
        int[] upperDiagonal = new int[2 * n - 1];
        int[] lowerDiagonal = new int[2 * n - 1];

        solve(0, board, ans, leftRow, upperDiagonal, lowerDiagonal, n);

        return ans;
    }

    private static void solve(int col, List<String> board,
        List<List<String>> ans, int[] leftRow, int[] upperDiagonal,
        int[] lowerDiagonal, int n) {

        // Base case: All queens are placed
        if (col == n) {
            ans.add(new ArrayList<>(board));
            return;
        }

        for (int row = 0; row < n; row++) {

            // Check whether the current position is safe
            if (leftRow[row] == 0
                && lowerDiagonal[row + col] == 0
                && upperDiagonal[n - 1 + col - row] == 0) {

                // Place the queen
                StringBuilder sb = new StringBuilder(board.get(row));
                sb.setCharAt(col, 'Q');
                board.set(row, sb.toString());

                // Mark the row and diagonals as occupied
                leftRow[row] = 1;
                lowerDiagonal[row + col] = 1;
                upperDiagonal[n - 1 + col - row] = 1;

                // Move to the next column
                solve(col + 1, board, ans, leftRow,
                    upperDiagonal, lowerDiagonal, n);

                // Backtrack: Remove the queen
                sb.setCharAt(col, '.');
                board.set(row, sb.toString());

                // Reset the row and diagonal markers
                leftRow[row] = 0;
                lowerDiagonal[row + col] = 0;
                upperDiagonal[n - 1 + col - row] = 0;
            }
        }
    }

}