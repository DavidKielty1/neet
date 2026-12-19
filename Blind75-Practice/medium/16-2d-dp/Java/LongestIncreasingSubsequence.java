/*
 * 300. Longest Increasing Subsequence
 * Difficulty: Medium
 * Pattern: Dynamic Programming (1D)
 *
 * Problem:
 * Given an integer array nums, return the length of the longest strictly
 * increasing subsequence.
 *
 * Example 1:
 * Input: nums = [10,9,2,5,3,7,101,18]
 * Output: 4
 * Explanation: The longest increasing subsequence is [2,3,7,101], therefore the
 * length is 4.
 *
 * Example 2:
 * Input: nums = [0,1,0,3,2,3]
 * Output: 4
 *
 * Example 3:
 * Input: nums = [7,7,7,7,7,7,7]
 * Output: 1
 *
 * Constraints:
 * - 1 <= nums.length <= 2500
 * - -10^4 <= nums[i] <= 10^4
 *
 * Notes:
 * - dp[i] = length of the longest increasing subsequence that ends at index i.
 * - For each i, look at every j < i. If nums[j] < nums[i], dp[i] can be
 *   dp[j] + 1.
 * - The answer is the maximum value in dp.
 * - Time: O(n^2). Space: O(n). An O(n log n) patience-sorting variant also exists.
 */

import java.util.Arrays;

public class LongestIncreasingSubsequence {
    public int lengthOfLIS(int[] nums) {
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

    // int[] dp = new int[nums.length];
    // Arrays.fill(dp, 1);
    // int best = 1;
    //
    // for (int i = 1; i < nums.length; i++) {
    //     for (int j = 0; j < i; j++) {
    //         if (nums[j] < nums[i]) {
    //             dp[i] = Math.max(dp[i], dp[j] + 1);
    //         }
    //     }
    //     best = Math.max(best, dp[i]);
    // }
    //
    // return best;

    public static void main(String[] args) {
        LongestIncreasingSubsequence sol = new LongestIncreasingSubsequence();
        assert sol.lengthOfLIS(new int[] {10, 9, 2, 5, 3, 7, 101, 18}) == 4;
        assert sol.lengthOfLIS(new int[] {0, 1, 0, 3, 2, 3}) == 4;
        assert sol.lengthOfLIS(new int[] {7, 7, 7, 7, 7, 7, 7}) == 1;
        System.out.println("All test cases passed!");
    }
}
