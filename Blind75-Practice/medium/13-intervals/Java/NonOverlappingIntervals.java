/*
 * 435. Non-overlapping Intervals
 * Difficulty: Medium
 * Pattern: Intervals / Greedy
 *
 * Problem:
 * Given an array of intervals where intervals[i] = [starti, endi], return the
 * minimum number of intervals you need to remove to make the rest of the
 * intervals non-overlapping.
 *
 * Two intervals overlap when one starts before the other ends. Intervals that
 * only touch at an endpoint, such as [1,2] and [2,3], do not overlap.
 *
 * Example 1:
 * Input: intervals = [[1,2],[2,3],[3,4],[1,3]]
 * Output: 1
 * Explanation: Remove [1,3] and the rest do not overlap.
 *
 * Example 2:
 * Input: intervals = [[1,2],[1,2],[1,2]]
 * Output: 2
 *
 * Example 3:
 * Input: intervals = [[1,2],[2,3]]
 * Output: 0
 *
 * Constraints:
 * - 1 <= intervals.length <= 10^5
 * - intervals[i].length == 2
 * - -5 * 10^4 <= starti < endi <= 5 * 10^4
 *
 * Notes:
 * - Sort by end time. Always keep the interval that finishes first.
 * - If the next interval starts before the last kept end, it overlaps, so
 *   remove it (increment the count) and keep the earlier end.
 * - Time: O(n log n). Space: O(1) extra besides the sort.
 */

public class NonOverlappingIntervals {
    public int eraseOverlapIntervals(int[][] intervals) {
        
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

    // Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));
    // int overlapping = 0;
    // int currLast = intervals[0][1];

    // for (int i = 1; i < intervals.length; i++) {
    //     if (intervals[i][0] < currLast) {
    //         overlapping++;
    //         currLast = Math.min(currLast, intervals[i][1]);
    //         continue;
    //     }
    // }
    // return overlapping;

    public static void main(String[] args) {
        NonOverlappingIntervals sol = new NonOverlappingIntervals();
        assert sol.eraseOverlapIntervals(new int[][] {{1, 2}, {2, 3}, {3, 4}, {1, 3}}) == 1;
        assert sol.eraseOverlapIntervals(new int[][] {{1, 2}, {1, 2}, {1, 2}}) == 2;
        assert sol.eraseOverlapIntervals(new int[][] {{1, 2}, {2, 3}}) == 0;
        System.out.println("All test cases passed!");
    }
}
