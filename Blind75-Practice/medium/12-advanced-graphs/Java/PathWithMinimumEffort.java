/*
 * 1631. Path With Minimum Effort
 * Difficulty: Medium
 * Pattern: Advanced Graphs / Dijkstra
 *
 * Problem:
 * You are a hiker preparing for an upcoming hike. You are given heights, a 2D
 * array of size rows x columns, where heights[row][col] represents the height
 * of a cell.
 *
 * You are situated in the top-left cell and hope to travel to the bottom-right
 * cell. You can move up, down, left, or right. A route's effort is the maximum
 * absolute difference in heights between two consecutive cells of the route.
 *
 * Return the minimum effort required to travel from the top-left cell to the
 * bottom-right cell.
 *
 * Example 1:
 * Input: heights = [[1,2,3],[3,8,4],[5,3,5]]
 * Output: 2
 * Explanation: The path [1,3,5,3,5] has maximum absolute difference 2.
 *
 * Example 2:
 * Input: heights = [[1,2,3],[3,8,4],[5,3,5]]
 * Output: 1
 *
 * Constraints:
 * - rows == heights.length
 * - columns == heights[i].length
 * - 1 <= rows, columns <= 100
 * - 1 <= heights[i][j] <= 10^6
 */

// [1,2,3]
// [3,8,4]
// [5,3,5]

public class PathWithMinimumEffort {
    public int minimumEffortPath(int[][] heights) {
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

    // int rows = heights.length;
    // int cols = heights[0].length;
    // int[][] effort = new int[rows][cols];
    // for (int[] row : effort) {
    //     Arrays.fill(row, Integer.MAX_VALUE);
    // }
    // effort[0][0] = 0;

    // int[][] directions = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
    // PriorityQueue<int[]> minHeap = new PriorityQueue<>((a, b) -> a[0] - b[0]);
    // minHeap.offer(new int[] {0, 0, 0});
    
    // while (!minHeap.isEmpty()) {
    //     int[] curr = minHeap.poll();
    //     int currEffort = curr[0];
    //     int r = curr[1];
    //     int c = curr[2];

    //     if (r == rows - 1 && c == cols - 1) {
    //         return currEffort;
    //     }
    //     if (currEffort > effort[r][c]) {
    //         continue;
    //     }

    //     for (int[] dir : directions) {
    //         int nr = r + dir[0];
    //         int nc = c + dir[1];
    //         if (nr < 0 || nr == rows || nc < 0 || nc == cols) {
    //             continue;
    //         }
    //         int nextEffort = Math.max(currEffort, Math.abs(heights[r][c] - heights[nr][nc]));
    //         if (nextEffort < effort[nr][nc]) {
    //             effort[nr][nc] = nextEffort;
    //             minHeap.offer(new int[] {nextEffort, nr, nc});
    //         }
    //     }
    // }
    // return 0;
    

    public static void main(String[] args) {
        System.out.println("Practice stub ready. Implement minimumEffortPath and add checks.");
    }
}
