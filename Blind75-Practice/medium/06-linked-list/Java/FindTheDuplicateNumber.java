/*
 * 287. Find the Duplicate Number
 * Difficulty: Medium
 * Pattern: Linked List / Floyd Cycle Detection
 *
 * Problem:
 * Given an array of integers nums containing n + 1 integers where each integer
 * is in the range [1, n] inclusive, there is only one repeated number in nums.
 * Return this repeated number.
 *
 * You must solve the problem without modifying the array nums and using only
 * constant extra space.
 *
 * Example 1:
 * Input: nums = [1,3,4,2,2]
 * Output: 2
 *
 * Example 2:
 * Input: nums = [3,1,3,4,2]
 * Output: 3
 *
 * Example 3:
 * Input: nums = [3,3,3,3,3]
 * Output: 3
 *
 * Constraints:
 * - 1 <= n <= 10^5
 * - nums.length == n + 1
 * - 1 <= nums[i] <= n
 * - All the integers in nums appear only once except for precisely one integer
 *   which appears two or more times
 *
 * Notes:
 * - Treat the array as a linked list: index i points to nums[i].
 * - The duplicate value is the entrance of a cycle.
 * - Floyd: move slow one step and fast two steps until they meet. Then reset
 *   one pointer to the start and move both one step at a time. They meet at
 *   the cycle entrance.
 * - Time: O(n). Space: O(1).
 */

public class FindTheDuplicateNumber {
    public int findDuplicate(int[] nums) {
        int slow = nums[0];
        int fast = nums[0];
        do {
            slow = nums[slow];
            fast = nums[nums[fast]];
        } while (slow != fast);
        
        slow = nums[0];
        while (slow != fast) {
            slow = nums[slow];
            fast = nums[fast];
        }
        
        return slow;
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

    // int slow = nums[0];
    // int fast = nums[0];
    // do {
    //     slow = nums[slow];
    //     fast = nums[nums[fast]];
    // } while (slow != fast);
    //
    // slow = nums[0];
    // while (slow != fast) {
    //     slow = nums[slow];
    //     fast = nums[fast];
    // }
    //
    // return slow;

    public static void main(String[] args) {
        FindTheDuplicateNumber sol = new FindTheDuplicateNumber();
        assert sol.findDuplicate(new int[] {1, 3, 4, 2, 2}) == 2;
        assert sol.findDuplicate(new int[] {3, 1, 3, 4, 2}) == 3;
        assert sol.findDuplicate(new int[] {3, 3, 3, 3, 3}) == 3;
        System.out.println("All test cases passed!");
    }
}
