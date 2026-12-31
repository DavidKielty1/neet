/*
 * 846. Hand of Straights
 * Difficulty: Medium
 * Pattern: Greedy / Sorting / Hash Map
 *
 * Problem:
 * Alice has some number of cards and wants to rearrange the cards into groups
 * so that each group is of size groupSize and consists of groupSize consecutive
 * cards.
 *
 * Given an integer array hand where hand[i] is the value written on the ith card
 * and an integer groupSize, return true if she can rearrange the cards as
 * described, or false otherwise.
 *
 * Example 1:
 * Input: hand = [1,2,3,6,2,3,4,7,8], groupSize = 3
 * Output: true
 * Explanation: The cards can be rearranged as [1,2,3], [2,3,4], [6,7,8].
 *
 * Example 2:
 * Input: hand = [1,2,3,4,5], groupSize = 4
 * Output: false
 *
 * Constraints:
 * - 1 <= hand.length <= 10^4
 * - 0 <= hand[i] <= 10^9
 * - 1 <= groupSize <= hand.length
 */

public class HandOfStraights {
    public boolean isNStraightHand(int[] hand, int groupSize) {
        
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

    // if (hand.length % groupSize != 0) {
    //     return false;
    // }
    // TreeMap<Integer, Integer> counts = new TreeMap<>();
    // for (int card : hand) {
    //     counts.merge(card, 1, Integer::sum);
    // }

    // while (!counts.isEmpty()) {
    //     int start = counts.firstKey();
    //     for (int card = start; card < groupSize + start; card++) {
    //         if (counts.get(card) == null) {
    //             return false;
    //         }
    //         counts.compute(card, (key, count) -> count == 1 ? null : count - 1);
    //     }
    // }
    // return true;
    

    public static void main(String[] args) {
        System.out.println("Practice stub ready. Implement isNStraightHand and add checks.");
    }
}
