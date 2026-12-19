/*
 * 57. Insert Interval
 * Difficulty: Medium
 * Pattern: Intervals
 *
 * Problem:
 * You are given an array of non-overlapping intervals where
 * intervals[i] = [starti, endi] is sorted in ascending order by starti.
 * You are also given an interval newInterval = [start, end].
 *
 * Insert newInterval into intervals so that intervals is still sorted and still
 * has no overlapping intervals (merge if needed). Return intervals after the
 * insertion.
 *
 * Example 1:
 * Input: intervals = [[1,3],[6,9]], newInterval = [2,5]
 * Output: [[1,5],[6,9]]
 *
 * Example 2:
 * Input: intervals = [[1,2],[3,5],[6,7],[8,10],[12,16]], newInterval = [4,8]
 * Output: [[1,2],[3,10],[12,16]]
 * Explanation: [4,8] overlaps [3,5], [6,7], and [8,10].
 *
 * Constraints:
 * - 0 <= intervals.length <= 10^4
 * - intervals[i].length == 2
 * - 0 <= starti <= endi <= 10^5
 * - intervals is sorted by starti in ascending order
 * - intervals does not contain overlapping intervals
 * - newInterval.length == 2
 * - 0 <= start <= end <= 10^5
 *
 * Notes:
 * - The input is already sorted, so a linear scan is enough.
 * - Copy intervals that end before newInterval starts.
 * - Merge every interval that overlaps newInterval.
 * - Copy the remaining intervals after the merged block.
 * - Time: O(n). Space: O(n) for the output.
 */

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class InsertInterval {
    public int[][] insert(int[][] intervals, int[] newInterval) {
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

    // List<int[]> result = new ArrayList<>();
    // int i = 0;
    // int n = intervals.length;
    //
    // while (i < n && intervals[i][1] < newInterval[0]) {
    //     result.add(intervals[i]);
    //     i++;
    // }
    //
    // while (i < n && intervals[i][0] <= newInterval[1]) {
    //     newInterval[0] = Math.min(newInterval[0], intervals[i][0]);
    //     newInterval[1] = Math.max(newInterval[1], intervals[i][1]);
    //     i++;
    // }
    // result.add(newInterval);
    //
    // while (i < n) {
    //     result.add(intervals[i]);
    //     i++;
    // }
    //
    // return result.toArray(new int[result.size()][]);

    public static void main(String[] args) {
        InsertInterval sol = new InsertInterval();
        assert Arrays.deepEquals(
            sol.insert(new int[][] {{1, 3}, {6, 9}}, new int[] {2, 5}),
            new int[][] {{1, 5}, {6, 9}}
        );
        assert Arrays.deepEquals(
            sol.insert(
                new int[][] {{1, 2}, {3, 5}, {6, 7}, {8, 10}, {12, 16}},
                new int[] {4, 8}
            ),
            new int[][] {{1, 2}, {3, 10}, {12, 16}}
        );
        System.out.println("All test cases passed!");
    }
}
