/*
 * 253. Meeting Rooms II
 * Difficulty: Medium
 * Pattern: Intervals / Heap
 *
 * Problem:
 * Given an array of meeting time intervals where intervals[i] = [starti, endi],
 * return the minimum number of conference rooms required.
 *
 * Example 1:
 * Input: intervals = [[0,30],[5,10],[15,20]]
 * Output: 2
 *
 * Example 2:
 * Input: intervals = [[7,10],[2,4]]
 * Output: 1
 *
 * Constraints:
 * - 1 <= intervals.length <= 10^4
 * - intervals[i].length == 2
 * - 0 <= starti < endi <= 10^6
 *
 * Notes:
 * - Sort meetings by start time.
 * - A min-heap of end times tracks rooms currently in use.
 * - If the earliest ending meeting finishes at or before the next start, reuse
 *   that room. Otherwise allocate a new room.
 * - The heap size is the number of rooms needed at that moment. Track the max.
 * - Time: O(n log n). Space: O(n).
 */

import java.util.Arrays;
import java.util.PriorityQueue;

public class MeetingRoomsII {
    public int minMeetingRooms(int[][] intervals) {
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
    // PriorityQueue<Integer> ends = new PriorityQueue<>();
    //
    // for (int[] meeting : intervals) {
    //     if (!ends.isEmpty() && ends.peek() <= meeting[0]) {
    //         ends.poll();
    //     }
    //     ends.offer(meeting[1]);
    // }
    //
    // return ends.size();

    public static void main(String[] args) {
        MeetingRoomsII sol = new MeetingRoomsII();
        assert sol.minMeetingRooms(new int[][] {{0, 30}, {5, 10}, {15, 20}}) == 2;
        assert sol.minMeetingRooms(new int[][] {{7, 10}, {2, 4}}) == 1;
        System.out.println("All test cases passed!");
    }
}
