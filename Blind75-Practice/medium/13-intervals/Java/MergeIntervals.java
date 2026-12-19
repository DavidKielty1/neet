/*
 * 56. Merge Intervals
 * Difficulty: Medium
 * Pattern: Intervals / Sorting
 *
 * Problem:
 * Given an array of intervals where intervals[i] = [starti, endi], merge all
 * overlapping intervals and return an array of the non-overlapping intervals
 * that cover all the intervals in the input.
 *
 * Example 1:
 * Input: intervals = [[1,3],[2,6],[8,10],[15,18]]
 * Output: [[1,6],[8,10],[15,18]]
 * Explanation: [1,3] and [2,6] overlap, so they merge into [1,6].
 *
 * Example 2:
 * Input: intervals = [[1,4],[4,5]]
 * Output: [[1,5]]
 * Explanation: [1,4] and [4,5] are considered overlapping.
 *
 * Constraints:
 * - 1 <= intervals.length <= 10^4
 * - intervals[i].length == 2
 * - 0 <= starti <= endi <= 10^4
 *
 * Notes:
 * - Sort by start time so overlapping intervals become adjacent.
 * - Keep a current merged interval. If the next start is <= current end, extend
 *   the end. Otherwise emit the current interval and start a new one.
 * - Time: O(n log n). Space: O(n) for the output.
 */

import java.util.Arrays;

public class MergeIntervals {
    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));    
        List<int[]> merged = new ArrayList<>();
        int[] current = intervals[0];
        merged.add(current);

        for (int i = 0; i < intervals.length; i++) {
            if (intervals[i][0] <= current[1]) {
                if ()
                merged.get(listIdx).get(1) = intervals[i][1];
            }
            merged.get(listIdx) = new int[] {intervals[i][0], intervals[i][1]};
        }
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
    //

    // Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));
    // List<int[]> merged = new ArrayList<>();
    // int[] current = intervals[0];
    // merged.add(current);
    //
    // for (int i = 1; i < intervals.length; i++) {
    //     if (intervals[i][0] <= current[1]) {
    //         current[1] = Math.max(current[1], intervals[i][1]);
    //     } else {
    //         current = intervals[i];
    //         merged.add(current);
    //     }
    // }
    //
    // return merged.toArray(new int[merged.size()][]);

    public static void main(String[] args) {
        MergeIntervals sol = new MergeIntervals();
        assert Arrays.deepEquals(
            sol.merge(new int[][] {{1, 3}, {2, 6}, {8, 10}, {15, 18}}),
            new int[][] {{1, 6}, {8, 10}, {15, 18}}
        );
        assert Arrays.deepEquals(
            sol.merge(new int[][] {{1, 4}, {4, 5}}),
            new int[][] {{1, 5}}
        );
        System.out.println("All test cases passed!");
    }
}
