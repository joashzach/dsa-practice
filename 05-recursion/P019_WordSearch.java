/*
 * Problem: Word Search
 * Topic: Recursion / Backtracking
 * Problem Link: https://leetcode.com/problems/word-search/
 */

/*
 * 1) Optimal - Using Recursion and Backtracking.
 *
 *    Intuition: Start from every cell matching the first character
 *    of the word and explore all four directions to find the word.
 *
 *    Mark visited cells temporarily to avoid using the same cell
 *    more than once in a path.
 *
 *    Algorithm:
 *    1. Iterate through every cell in the board.
 *    2. If a cell matches the first character, start recursion.
 *    3. If the entire word is matched, return true. 
 *    4. Check boundaries and whether the current character matches.
 *    5. Mark the current cell as visited, to not visit again
 *    6. Explore all four directions recursively.
 *    7. Restore the original character before returning, 
 *       because we cannot change input board and
 *       a cell might be needed by another possible path.
 *
 *    Time Complexity: O(m * n * 4 * 3^(L-1)) - Each cell can be
 *    a starting point, with at most 4 choices initially and
 *    3 choices afterwards, where L is the word length.
 *    Space Complexity: O(L) - Recursion stack.
 */

public class P019_WordSearch {

    // 1) Optimal
    public static boolean exist(char[][] board, String word) {

        int rows = board.length;
        int cols = board[0].length;

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {

                if (board[i][j] == word.charAt(0)) {
                    if (search(board, word, i, j, 0)) {
                        return true;
                    }
                }
            }
        }

        return false;
    }

    private static boolean search(char[][] board, String word,
        int row, int col, int index) {

        // Base case: Entire word is found
        if (index == word.length()) {
            return true;
        }

        // Boundary and character checks
        if (row < 0 || col < 0 ||
            row >= board.length || col >= board[0].length ||
            board[row][col] != word.charAt(index)) {
            return false;
        }

        // Mark the current cell as visited
        char temp = board[row][col];
        board[row][col] = '#';

        // Explore all four directions
        boolean found =
            search(board, word, row + 1, col, index + 1) ||
            search(board, word, row - 1, col, index + 1) ||
            search(board, word, row, col + 1, index + 1) ||
            search(board, word, row, col - 1, index + 1);

        // Backtrack: Restore the original character
        board[row][col] = temp;

        return found;
    }

}