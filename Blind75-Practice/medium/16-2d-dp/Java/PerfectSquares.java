/*
 * 279. Perfect Squares
 * Difficulty: Medium
 * Pattern: Dynamic Programming (Unbounded Knapsack)
 *
 * Problem:
 * Given an integer n, return the least number of perfect square numbers that
 * sum to n.
 *
 * A perfect square is an integer that is the square of an integer; in other
 * words, it is the product of some integer with itself. For example, 1, 4, 9,
 * and 16 are perfect squares while 3 and 11 are not.
 *
 * Example 1:
 * Input: n = 12
 * Output: 3
 * Explanation: 12 = 4 + 4 + 4.
 *
 * Example 2:
 * Input: n = 13
 * Output: 2
 * Explanation: 13 = 4 + 9.
 *
 * Constraints:
 * - 1 <= n <= 10^4
 *
 * Notes:
 * - Same shape as Coin Change: the "coins" are 1, 4, 9, ... up to n.
 * - dp[x] = least number of perfect squares that sum to x.
 * - Time: O(n * sqrt(n)). Space: O(n).
 */

import java.util.Arrays;

public class PerfectSquares {
    public int numSquares(int n) {
    }
    //
    //
    //
    //
    //
    //
    //
    //
    //
    //
    //
    //
    //
    //
    //
    //
    //
    //
    //
    //
    //
    //
    //
    //
    //
    //
    //
    //
    //
    //
    //
    //
    //
    //
    //
    //
    //
    //
    //
    //
    //
    //
    //
    //
    //
    //
    //
    //
    //
    //

    // int[] dp = new int[n + 1];
    // Arrays.fill(dp, n + 1);
    // dp[0] = 0;
    //
    // for (int x = 1; x <= n; x++) {
    //     for (int k = 1; k * k <= x; k++) {
    //         dp[x] = Math.min(dp[x], dp[x - k * k] + 1);
    //     }
    // }
    //
    // return dp[n];

    public static void main(String[] args) {
        PerfectSquares sol = new PerfectSquares();
        assert sol.numSquares(12) == 3;
        assert sol.numSquares(13) == 2;
        System.out.println("All test cases passed!");
    }
}
