/*
 * 416. Partition Equal Subset Sum
 * Difficulty: Medium
 * Pattern: Dynamic Programming (0/1 Knapsack)
 *
 * Problem:
 * Given an integer array nums, return true if you can partition the array into
 * two subsets such that the sum of the elements in both subsets is equal, or
 * false otherwise.
 *
 * Example 1:
 * Input: nums = [1,5,11,5]
 * Output: true
 * Explanation: The array can be partitioned as [1, 5, 5] and [11].
 *
 * Example 2:
 * Input: nums = [1,2,3,5]
 * Output: false
 *
 * Constraints:
 * - 1 <= nums.length <= 200
 * - 1 <= nums[i] <= 100
 *
 * Notes:
 * - If the total sum is odd, an equal partition is impossible.
 * - Otherwise the problem is: can some subset sum to total / 2?
 * - dp[s] = true if some subset of the numbers seen so far sums to s.
 * - Iterate sums downward so each number is used at most once.
 * - Time: O(n * sum). Space: O(sum).
 */

public class PartitionEqualSubsetSum {
    public boolean canPartition(int[] nums) {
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

    // int total = 0;
    // for (int n : nums) {
    //     total += n;
    // }
    // if (total % 2 != 0) {
    //     return false;
    // }
    //
    // int target = total / 2;
    // boolean[] dp = new boolean[target + 1];
    // dp[0] = true;
    //
    // for (int n : nums) {
    //     for (int s = target; s >= n; s--) {
    //         dp[s] = dp[s] || dp[s - n];
    //     }
    // }
    //
    // return dp[target];

    public static void main(String[] args) {
        PartitionEqualSubsetSum sol = new PartitionEqualSubsetSum();
        assert sol.canPartition(new int[] {1, 5, 11, 5});
        assert !sol.canPartition(new int[] {1, 2, 3, 5});
        System.out.println("All test cases passed!");
    }
}
