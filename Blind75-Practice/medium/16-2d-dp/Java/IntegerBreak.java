/*
 * 343. Integer Break
 * Difficulty: Medium
 * Pattern: Dynamic Programming (1D)
 *
 * Problem:
 * Given an integer n, break it into the sum of k positive integers, where
 * k >= 2, and maximize the product of those integers.
 *
 * Return the maximum product you can get.
 *
 * Example 1:
 * Input: n = 2
 * Output: 1
 * Explanation: 2 = 1 + 1, 1 * 1 = 1.
 *
 * Example 2:
 * Input: n = 10
 * Output: 36
 * Explanation: 10 = 3 + 3 + 4, 3 * 3 * 4 = 36.
 *
 * Constraints:
 * - 2 <= n <= 58
 *
 * Notes:
 * - dp[x] = maximum product from breaking x into at least two positive integers.
 * - For each x, try a first cut j. The remainder x - j can stay unsplit, or it
 *   can be broken further using dp[x - j].
 * - Time: O(n^2). Space: O(n).
 */

public class IntegerBreak {
    public int integerBreak(int n) {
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
    // dp[1] = 1;
    //
    // for (int x = 2; x <= n; x++) {
    //     for (int j = 1; j < x; j++) {
    //         dp[x] = Math.max(dp[x], Math.max(j * (x - j), j * dp[x - j]));
    //     }
    // }
    //
    // return dp[n];

    public static void main(String[] args) {
        IntegerBreak sol = new IntegerBreak();
        assert sol.integerBreak(2) == 1;
        assert sol.integerBreak(10) == 36;
        System.out.println("All test cases passed!");
    }
}
