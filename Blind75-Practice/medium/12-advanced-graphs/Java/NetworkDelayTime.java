/*
 * 743. Network Delay Time
 * Difficulty: Medium
 * Pattern: Advanced Graphs / Dijkstra
 *
 * Problem:
 * You are given a network of n nodes, labeled from 1 to n. You are also given
 * times, a list of directed travel times where times[i] = [ui, vi, wi] means
 * signal travel time from node ui to node vi is wi.
 *
 * We will send a signal from a given node k. Return the minimum time it takes
 * for all n nodes to receive the signal. If it is impossible for all n nodes to
 * receive the signal, return -1.
 *
 * Example 1:
 * Input: times = [[2,1,1],[2,3,1],[3,4,1]], n = 4, k = 2
 * Output: 2
 *
 * Example 2:
 * Input: times = [[1,2,1]], n = 2, k = 1
 * Output: 1
 *
 * Example 3:
 * Input: times = [[1,2,1]], n = 2, k = 2
 * Output: -1
 *
 * Constraints:
 * - 1 <= k <= n <= 100
 * - 1 <= times.length <= 6000
 * - times[i].length == 3
 * - 1 <= ui, vi <= n
 * - ui != vi
 * - 0 <= wi <= 100
 */

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.PriorityQueue;

public class NetworkDelayTime {
    public int networkDelayTime(int[][] times, int n, int k) {
        List<int[]>[] graph = new ArrayList[n + 1];
        for (int i = 1; i <= n; i++) {
            graph[i] = new ArrayList<>();
        }
        for (int[] time : times) {
            graph[time[0]].add(new int[] {time[1], time[2]});
        }

        int[] best = new int[n + 1];
        Arrays.fill(best, Integer.MAX_VALUE);
        best[k] = 0;

        PriorityQueue<int[]> heap = new PriorityQueue<>((a, b) -> Integer.compare(a[1], b[1]));
        heap.offer(new int[] {k, 0});
        
        
        while (!heap.isEmpty()) {
            int[] curr = heap.poll();
            int node = curr[0];
            int time = curr[1];
            if (time > best[node]) continue;

            for (int[] next : graph[node]) {
                int nextTime = time + next[1];
                if (nextTime < best[next[0]]) {
                    best[next[0]] = nextTime;
                    heap.offer(new int[] {next[0], time + next[1]});
                }
            }
        }

        int maxTime = 0;
        for (int i = 1; i < best.length; i++) {
            if (best[i] == Integer.MAX_VALUE) return -1;
            maxTime = Math.max(maxTime, best[i]);
        }
        return maxTime;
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

    // public int networkDelayTime(int[][] times, int n, int k) {
    //     List<int[]>[] graph = new ArrayList[n + 1];
    //     for (int i = 1; i <= n; i++) {
    //         graph[i] = new ArrayList<>();
    //     }
    //     for (int[] time : times) {
    //         graph[time[0]].add(new int[] {time[1], time[2]});
    //     }

    //     int[] best = new int[n + 1];
    //     Arrays.fill(best, Integer.MAX_VALUE);
    //     best[k] = 0;

    //     PriorityQueue<int[]> heap = new PriorityQueue<>((a, b) -> Integer.compare(a[1], b[1]));
    //     heap.offer(new int[] {k, 0});
        
        
    //     while (!heap.isEmpty()) {
    //         int[] curr = heap.poll();
    //         int node = curr[0];
    //         int time = curr[1];
    //         if (time > best[node]) continue;

    //         for (int[] next : graph[node]) {
    //             int nextTime = time + next[1];
    //             if (nextTime < best[next[0]]) {
    //                 best[next[0]] = nextTime;
    //                 heap.offer(new int[] {next[0], time + next[1]});
    //             }
    //         }
    //     }

    //     int maxTime = 0;
    //     for (int i = 1; i < best.length; i++) {
    //         if (best[i] == Integer.MAX_VALUE) return -1;
    //         maxTime = Math.max(maxTime, best[i]);
    //     }
    //     return maxTime;
    // }
    

    public static void main(String[] args) {
        System.out.println("Practice stub ready. Implement networkDelayTime and add checks.");
    }
}
