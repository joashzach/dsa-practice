/*
 * Problem: Rat in a Maze
 * Topic: Recursion / Backtracking
 * Problem Link: https://www.geeksforgeeks.org/problems/rat-in-a-maze-problem/1
 */

/*
 * 1) Optimal - Using Recursion and Backtracking.
 *
 *    Intuition: Starting from the top-left cell, explore all four
 *    possible directions to reach the bottom-right cell.
 *
 *    Mark visited cells as 0 to avoid visiting the same cell
 *    more than once in a path.
 *
 *    Algorithm:
 *    1. Start recursion from cell (0, 0).
 *    2. If the starting cell is blocked, return an empty list.
 *    3. Check boundaries and whether the current cell is blocked
 *       or already visited.
 *    4. If the destination is reached, add the current path to ans.
 *    5. Mark the current cell as visited.
 *    6. Explore the Right, Left, Down and Up directions using
 *       individual if conditions.
 *    7. Append the direction before each recursive call.
 *    8. Backtrack by removing the last character from sb.
 *    9. Restore the original value of the current cell.
 *
 *    Time Complexity: O(4^(n*n)) - Each cell can have up to
 *    four possible directions.
 *    Space Complexity: O(n*n) - Recursion stack and visited
 *    path, excluding the answer list.
 */

import java.util.*;

public class P021_RatInAMaze {

    // 1) Optimal
    public static List<String> findPath(int[][] grid) {
        List<String> ans = new ArrayList<>();
        StringBuilder sb = new StringBuilder();

        if (grid[0][0] == 0) return ans;

        generate(0, 0, ans, sb, grid);

        return ans;
    }

    private static void generate(int row, int col, List<String> ans,
        StringBuilder sb, int[][] grid) {

        int n = grid.length;

        // Boundary and visited checks
        if (row < 0 || col < 0 || row >= n || col >= n ||
            grid[row][col] == 0) {
            return;
        }

        // Destination reached
        if (row == n - 1 && col == n - 1) {
            ans.add(sb.toString());
            return;
        }

        // Mark current cell as visited
        int temp = grid[row][col];
        grid[row][col] = 0;

        // Right
        if (col + 1 < n && grid[row][col + 1] == 1) {
            sb.append('R');
            generate(row, col + 1, ans, sb, grid);
            sb.deleteCharAt(sb.length() - 1);
        }

        // Left
        if (col - 1 >= 0 && grid[row][col - 1] == 1) {
            sb.append('L');
            generate(row, col - 1, ans, sb, grid);
            sb.deleteCharAt(sb.length() - 1);
        }

        // Down
        if (row + 1 < n && grid[row + 1][col] == 1) {
            sb.append('D');
            generate(row + 1, col, ans, sb, grid);
            sb.deleteCharAt(sb.length() - 1);
        }

        // Up
        if (row - 1 >= 0 && grid[row - 1][col] == 1) {
            sb.append('U');
            generate(row - 1, col, ans, sb, grid);
            sb.deleteCharAt(sb.length() - 1);
        }

        // Backtrack: Restore the original cell
        grid[row][col] = temp;
    }
}