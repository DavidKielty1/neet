/*
 * 143. Reorder List
 * Difficulty: Medium
 * Pattern: Linked List
 *
 * Problem:
 * You are given the head of a singly linked list:
 * L0 -> L1 -> ... -> Ln-1 -> Ln
 *
 * Reorder it to:
 * L0 -> Ln -> L1 -> Ln-1 -> L2 -> Ln-2 -> ...
 *
 * You may not modify the values in the list's nodes. Only the nodes themselves
 * may be changed. Do this in place.
 *
 * Example 1:
 * Input: head = [1,2,3,4]
 * Output: [1,4,2,3]
 *
 * Example 2:
 * Input: head = [1,2,3,4,5]
 * Output: [1,5,2,4,3]
 *
 * Constraints:
 * - The number of nodes in the list is in the range [1, 5 * 10^4]
 * - 1 <= Node.val <= 1000
 *
 * Notes:
 * - Find the middle with slow and fast pointers.
 * - Reverse the second half.
 * - Merge the first half and the reversed second half by alternating nodes.
 * - Time: O(n). Space: O(1).
 */

public class ReorderList {
    public void reorderList(ListNode head) {
        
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

    // if (head == null || head.next == null) {
    //     return;
    // }
    //
    // ListNode slow = head;
    // ListNode fast = head;
    // while (fast.next != null && fast.next.next != null) {
    //     slow = slow.next;
    //     fast = fast.next.next;
    // }
    //
    // ListNode first = head;
    // ListNode second = reverse(slow.next);
    // slow.next = null;
    //
    // while (second != null) {
    //     ListNode nextFirst = first.next;
    //     ListNode nextSecond = second.next;
    //     first.next = second;
    //     second.next = nextFirst;
    //     first = nextFirst;
    //     second = nextSecond;
    // }
    //
    // private ListNode reverse(ListNode head) {
    //     ListNode prev = null;
    //     while (head != null) {
    //         ListNode next = head.next;
    //         head.next = prev;
    //         prev = head;
    //         head = next;
    //     }
    //     return prev;
    // }

    public static void main(String[] args) {
        System.out.println("Practice stub ready. Implement reorderList and add checks.");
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
