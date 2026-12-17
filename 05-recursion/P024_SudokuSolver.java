/*
 * Problem: Sudoku Solver
 * Topic: Backtracking, Recursion
 * Problem Link: https://leetcode.com/problems/sudoku-solver/
 */

/*
 * 1) Optimal - Using Backtracking.
 *
 *    Intuition: Try placing digits from 1 to 9 in empty cells.
 *    If a placement leads to an invalid solution, backtrack
 *    by resetting the cell and trying another digit.
 *
 *    Algorithm:
 *    1. Traverse the board to find an empty cell ('.').
 *    2. Try digits from '1' to '9'.
 *    3. Check whether the digit is valid in its row,
 *       column and 3x3 subgrid.
 *    4. If valid, place the digit and recursively solve.
 *    5. If the recursive call fails, reset the cell to '.'.
 *    6. If no empty cells remain, return true.
 *
 *    Time Complexity: O(9^m), where m is the number of empty cells.
 *    Space Complexity: O(m) for the recursion stack.
 */

public class P024_SudokuSolver {

    // 1) Optimal
    public static void solveSudoku(char[][] board) {
        solve(board);
    }

    public static boolean solve(char[][] board) {
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[0].length; j++) {

                if (board[i][j] == '.') {

                    for (char c = '1'; c <= '9'; c++) {

                        if (isValid(board, i, j, c)) {
                            board[i][j] = c;

                            if (solve(board) == true)
                                return true;
                            else
                                board[i][j] = '.';
                        }
                    }

                    return false;
                }
            }
        }

        return true;
    }

    public static boolean isValid(char[][] board, int row, int col, char c) {
        for (int i = 0; i < 9; i++) {

            if (board[i][col] == c)
                return false;

            if (board[row][i] == c)
                return false;

            if (board[3 * (row / 3) + i / 3][3 * (col / 3) + i % 3] == c)
                return false;
        }

        return true;
    }
}