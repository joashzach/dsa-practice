/*
 * Problem: Set/Unset the Rightmost Unset Bit
 * Topic: Bit Manipulation
 * Problem Link: https://www.geeksforgeeks.org/problems/set-the-rightmost-unset-bit4436/1
 */

/*
 * 1) Optimal - Using Bit Manipulation.
 *
 *    Intuition: Adding 1 changes the rightmost unset bit (0)
 *    to 1. Using OR with the original number restores the
 *    trailing 1s while keeping the rightmost unset bit set.
 *
 *    Algorithm:
 *    1. Add 1 to n.
 *    2. Perform OR between n and (n + 1).
 *    3. Return the resulting number.
 *
 *    Example:
 *    n     = 7  = 0111
 *    n + 1 = 8  = 1000 (To set the rightmost unset bit)
 *
 *    OR    = 1111 = 15 (To restore the trailing 1s)
 *
 *    Time Complexity: O(1)
 *    Space Complexity: O(1)
 */

public class P005_SetRightmostUnsetBit {

    // 1) Optimal
    public static int setBit(int n) {
        return n | (n + 1);
    }
}