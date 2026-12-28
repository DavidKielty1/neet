/*
 * 92. Reverse Linked List II
 * Difficulty: Medium
 * Pattern: Linked List
 *
 * Problem:
 * Given the head of a singly linked list and two integers left and right where
 * left <= right, reverse the nodes of the list from position left to position
 * right, and return the reversed list. Positions are 1-indexed.
 *
 * Example 1:
 * Input: head = [1,2,3,4,5], left = 2, right = 4
 * Output: [1,4,3,2,5]
 *
 * Example 2:
 * Input: head = [5], left = 1, right = 1
 * Output: [5]
 *
 * Constraints:
 * - The number of nodes in the list is n
 * - 1 <= n <= 500
 * - -500 <= Node.val <= 500
 * - 1 <= left <= right <= n
 *
 * Notes:
 * - A dummy node handles reversing from the head.
 * - Walk to the node just before left. Then repeatedly pull the next node out
 *   and insert it at the front of the reversed segment.
 * - Time: O(n). Space: O(1).
 */

public class ReverseLinkedListII {
    public ListNode reverseBetween(ListNode head, int left, int right) {
        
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

    // ListNode dummy = new ListNode(0, head);
    // ListNode prev = dummy;
    // for (int i = 1; i < left; i++) {
    //     prev = prev.next;
    // }
    //
    // ListNode current = prev.next;
    // for (int i = 0; i < right - left; i++) {
    //     ListNode move = current.next;
    //     current.next = move.next;
    //     move.next = prev.next;
    //     prev.next = move;
    // }
    //
    // return dummy.next;

    public static void main(String[] args) {
        System.out.println("Practice stub ready. Implement reverseBetween and add checks.");
    }

    public static class ListNode {
        public int val;
        public ListNode next;

        public ListNode() {}

        public ListNode(int val) {
            this.val = val;
        }

        public ListNode(int val, ListNode next) {
            this.val = val;
            this.next = next;
        }
    }
}
