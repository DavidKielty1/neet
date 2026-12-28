/*
 * 19. Remove Nth Node From End of List
 * Difficulty: Medium
 * Pattern: Linked List / Two Pointers
 *
 * Problem:
 * Given the head of a linked list, remove the nth node from the end of the list
 * and return its head.
 *
 * Example 1:
 * Input: head = [1,2,3,4,5], n = 2
 * Output: [1,2,3,5]
 *
 * Example 2:
 * Input: head = [1], n = 1
 * Output: []
 *
 * Example 3:
 * Input: head = [1,2], n = 1
 * Output: [1]
 *
 * Constraints:
 * - The number of nodes in the list is sz
 * - 1 <= sz <= 30
 * - 0 <= Node.val <= 100
 * - 1 <= n <= sz
 *
 * Notes:
 * - A dummy node handles the case where the head itself is removed.
 * - Advance a fast pointer n + 1 steps from dummy, then move fast and slow
 *   together. When fast reaches the end, slow is just before the target node.
 * - Time: O(sz). Space: O(1).
 */

public class RemoveNthNodeFromEndOfList {
    public ListNode removeNthFromEnd(ListNode head, int n) {
        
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
    // ListNode fast = dummy;
    // ListNode slow = dummy;
    //
    // for (int i = 0; i <= n; i++) {
    //     fast = fast.next;
    // }
    //
    // while (fast != null) {
    //     fast = fast.next;
    //     slow = slow.next;
    // }
    //
    // slow.next = slow.next.next;
    // return dummy.next;

    public static void main(String[] args) {
        System.out.println("Practice stub ready. Implement removeNthFromEnd and add checks.");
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
