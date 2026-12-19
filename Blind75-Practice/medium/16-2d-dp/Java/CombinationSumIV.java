/*
 * 377. Combination Sum IV
 * Difficulty: Medium
 * Pattern: Dynamic Programming
 *
 * Problem:
 * Given an array of distinct integers nums and a target integer target, return
 * the number of possible combinations that add up to target.
 *
 * The test cases are generated so that the answer can fit in a 32-bit integer.
 *
 * Note that different sequences are counted as different combinations. For
 * example, 1+2 and 2+1 are two different combinations.
 *
 * Example 1:
 * Input: nums = [1,2,3], target = 4
 * Output: 7
 * Explanation:
 * (1, 1, 1, 1)
 * (1, 1, 2)
 * (1, 2, 1)
 * (1, 3)
 * (2, 1, 1)
 * (2, 2)
 * (3, 1)
 *
 * Example 2:
 * Input: nums = [9], target = 3
 * Output: 0
 *
 * Constraints:
 * - 1 <= nums.length <= 200
 * - 1 <= nums[i] <= 1000
 * - All the elements of nums are unique
 * - 1 <= target <= 1000
 *
 * Notes:
 * - Order matters, so this counts permutations, not unique combinations.
 * - dp[x] = number of ordered ways to make sum x.
 * - For each total, try every number as the last value used.
 * - Time: O(target * nums.length). Space: O(target).
 */

public class CombinationSumIV {
    public int combinationSum4(int[] nums, int target) {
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

    // int[] dp = new int[target + 1];
    // dp[0] = 1;
    //
    // for (int x = 1; x <= target; x++) {
    //     for (int num : nums) {
    //         if (num <= x) {
    //             dp[x] += dp[x - num];
    //         }
    //     }
    // }
    //
    // return dp[target];

    public static void main(String[] args) {
        CombinationSumIV sol = new CombinationSumIV();
        assert sol.combinationSum4(new int[] {1, 2, 3}, 4) == 7;
        assert sol.combinationSum4(new int[] {9}, 3) == 0;
        System.out.println("All test cases passed!");
    }
}
