/*
 * 138. Copy List with Random Pointer
 * Difficulty: Medium
 * Pattern: Linked List / Hash Map
 *
 * Problem:
 * A linked list of length n is given such that each node contains an extra
 * random pointer, which could point to any node in the list, or null.
 *
 * Construct a deep copy of the list. The deep copy should consist of exactly n
 * brand new nodes, where each new node has its value set to the value of its
 * corresponding original node. Both the next and random pointer of the new
 * nodes should point to new nodes in the copied list, or null.
 *
 * Return the head of the copied linked list.
 *
 * The linked list is shown as a list of n nodes. Each node is written as
 * [val, random_index], where val is Node.val and random_index is the index
 * of the node that random points to, from 0 to n - 1, or null if random
 * points to nothing. The code itself receives only the head of the list.
 *
 * Example 1:
 * Input: head = [[7,null],[13,0],[11,4],[10,2],[1,0]]
 * Output: [[7,null],[13,0],[11,4],[10,2],[1,0]]
 *
 * Example 2:
 * Input: head = [[1,1],[2,1]]
 * Output: [[1,1],[2,1]]
 *
 * Example 3:
 * Input: head = [[3,null],[3,0],[3,null]]
 * Output: [[3,null],[3,0],[3,null]]
 *
 * Constraints:
 * - 0 <= n <= 1000
 * - -10^4 <= Node.val <= 10^4
 * - Node.random is null or is pointing to some node in the linked list
 *
 * Notes:
 * - First pass: clone every node and map original -> copy.
 * - Second pass: wire next and random through the map.
 * - Time: O(n). Space: O(n).
 */

public class CopyListWithRandomPointer {
    public Node copyRandomList(Node head) {
        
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

    // if (head == null) {
    //     return null;
    // }
    //
    // Map<Node, Node> copies = new HashMap<>();
    // Node current = head;
    // while (current != null) {
    //     copies.put(current, new Node(current.val));
    //     current = current.next;
    // }
    //
    // current = head;
    // while (current != null) {
    //     Node copy = copies.get(current);
    //     copy.next = copies.get(current.next);
    //     copy.random = copies.get(current.random);
    //     current = current.next;
    // }
    //
    // return copies.get(head);

    public static void main(String[] args) {
        System.out.println("Practice stub ready. Implement copyRandomList and add checks.");
    }

    public static class Node {
        public int val;
        public Node next;
        public Node random;

        public Node(int val) {
            this.val = val;
            this.next = null;
            this.random = null;
        }
    }
}
