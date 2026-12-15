/*
 * Problem: M Coloring Problem
 * Topic: Recursion / Backtracking / Graph
 * Problem Link: https://takeuforward.org/practice/dsa/m-coloring-problem
 */

/*
 * 1) Optimal - Using Recursion and Backtracking.
 *
 *    Intuition: Color each vertex using at most m colors such that
 *    no two adjacent vertices have the same color.
 *
 *    Try every available color and backtrack if no valid coloring
 *    is possible.
 *
 *    Algorithm:
 *    1. Create an adjacency matrix to represent the graph.
 *    2. Initialize a colors array with 0.
 *    3. Start recursion from vertex 0.
 *    4. Try all colors from 1 to m for the current vertex.
 *    5. Check whether the color is safe using isSafe().
 *    6. If safe, assign the color and recursively color the
 *       next vertex.
 *    7. If recursion fails, backtrack by resetting the color to 0.
 *    8. If all vertices are colored, return true.
 *
 *    Time Complexity: O(n * m^n) - Each vertex has m possible
 *    colors, and checking whether a color is safe takes O(n).
 *
 *    Space Complexity: O(n^2) - Adjacency matrix requires O(n^2)
 *    space. Colors array and recursion stack require O(n) space.
 */


public class P023_MColoringProblem {

    // 1) Optimal
    public static boolean graphColoring(int[][] edges, int m, int n) {

        // Create adjacency matrix
        int[][] adj = new int[n][n];

        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];

            adj[u][v] = 1;
            adj[v][u] = 1;
        }

        // Initialize colors array
        int[] colors = new int[n];

        return solve(0, adj, colors, m, n);
    }

    private static boolean solve(int node, int[][] adj,
        int[] colors, int m, int n) {

        // All vertices are colored
        if (node == n) {
            return true;
        }

        // Try all available colors
        for (int color = 1; color <= m; color++) {

            if (isSafe(node, color, adj, colors, n)) {

                // Assign color to current vertex
                colors[node] = color;

                // Recursively color the next vertex
                if (solve(node + 1, adj, colors, m, n)) {
                    return true;
                }

                // Backtrack: Reset current vertex color
                colors[node] = 0;
            }
        }

        return false;
    }

    private static boolean isSafe(int node, int color,
        int[][] adj, int[] colors, int n) {

        // Check all vertices, if adjacent and same color, return false
        for (int i = 0; i < n; i++) {

            if (adj[node][i] == 1 && colors[i] == color) {
                return false;
            }
        }
        // Otherwise, return true
        return true;
    }
}