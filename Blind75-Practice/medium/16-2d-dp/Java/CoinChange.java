/*
 * 322. Coin Change
 * Difficulty: Medium
 * Pattern: Dynamic Programming (Unbounded Knapsack)
 *
 * Problem:
 * You are given an integer array coins representing coins of different
 * denominations and an integer amount representing a total amount of money.
 *
 * Return the fewest number of coins that you need to make up that amount. If
 * that amount of money cannot be made up by any combination of the coins,
 * return -1.
 *
 * You may assume that you have an infinite number of each kind of coin.
 *
 * Example 1:
 * Input: coins = [1,2,5], amount = 11
 * Output: 3
 * Explanation: 11 = 5 + 5 + 1
 *
 * Example 2:
 * Input: coins = [2], amount = 3
 * Output: -1
 *
 * Example 3:
 * Input: coins = [1], amount = 0
 * Output: 0
 *
 * Constraints:
 * - 1 <= coins.length <= 12
 * - 1 <= coins[i] <= 2^31 - 1
 * - 0 <= amount <= 10^4
 *
 * Notes:
 * - dp[x] = fewest coins needed to make amount x.
 * - dp[0] = 0. For each amount, try every coin and take 1 + dp[x - coin].
 * - If dp[amount] is still unreachable, return -1.
 * - Time: O(amount * coins.length). Space: O(amount).
 */

import java.util.Arrays;

public class CoinChange {
    public int coinChange(int[] coins, int amount) {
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

    // int[] dp = new int[amount + 1];
    // Arrays.fill(dp, amount + 1);
    // dp[0] = 0;
    //
    // for (int x = 1; x <= amount; x++) {
    //     for (int coin : coins) {
    //         if (coin <= x) {
    //             dp[x] = Math.min(dp[x], dp[x - coin] + 1);
    //         }
    //     }
    // }
    //
    // return dp[amount] > amount ? -1 : dp[amount];

    public static void main(String[] args) {
        CoinChange sol = new CoinChange();
        assert sol.coinChange(new int[] {1, 2, 5}, 11) == 3;
        assert sol.coinChange(new int[] {2}, 3) == -1;
        assert sol.coinChange(new int[] {1}, 0) == 0;
        System.out.println("All test cases passed!");
    }
}
