/*
 * 146. LRU Cache
 * Difficulty: Medium
 * Pattern: Linked List / Design
 *
 * Problem:
 * Design a data structure that follows the constraints of a Least Recently Used
 * (LRU) cache.
 *
 * Implement the `LRUCache` class:
 * - `LRUCache(int capacity)` initializes the cache with a positive capacity.
 * - `int get(int key)` returns the value of the key if it exists, otherwise -1.
 * - `void put(int key, int value)` updates the value if the key exists. Otherwise
 *   inserts the pair. If this exceeds `capacity`, evict the least recently used key.
 *
 * Both `get` and `put` must run in O(1) average time.
 *
 * Example 1:
 * Input:
 * ["LRUCache","put","put","get","put","get","put","get","get","get"]
 * [[2],[1,1],[2,2],[1],[3,3],[2],[4,4],[1],[3],[4]]
 * Output:
 * [null,null,null,1,null,-1,null,-1,3,4]
 * Explanation:
 * LRUCache lRUCache = new LRUCache(2);
 * lRUCache.put(1, 1); // cache is {1=1}
 * lRUCache.put(2, 2); // cache is {1=1, 2=2}
 * lRUCache.get(1);    // return 1
 * lRUCache.put(3, 3); // evicts key 2, cache is {1=1, 3=3}
 * lRUCache.get(2);    // return -1
 * lRUCache.put(4, 4); // evicts key 1, cache is {4=4, 3=3}
 * lRUCache.get(1);    // return -1
 * lRUCache.get(3);    // return 3
 * lRUCache.get(4);    // return 4
 *
 * Constraints:
 * - 1 <= capacity <= 3000
 * - 0 <= key <= 10^4
 * - 0 <= value <= 10^5
 * - At most 2 * 10^5 calls will be made to get and put
 *
 * Notes:
 * - A hash map gives O(1) lookup. A doubly linked list gives O(1) reorder and eviction.
 * - Dummy head and tail nodes avoid null checks on the ends.
 * - Most recently used sits next to head. Least recently used sits just before tail.
 * - Time: O(1) per get and put. Space: O(capacity).
 */

import org.w3c.dom.Node;

public class LRUCache {
    public LRUCache(int capacity) {
    }

    public int get(int key) {
    }

    public void put(int key, int value) {
    }    

    private void moveToFront(Node node) {
    }

    private void unlink(Node node) {
    }

    private void insertAfterHead(Node node) {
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
        // private static class Node {
        //     int key;
        //     int value;
        //     Node prev;
        //     Node next;
        //
        //     Node(int key, int value) {
        //         this.key = key;
        //         this.value = value;
        //     }
        // }
        //
        // private final int capacity;
        // private final Map<Integer, Node> nodes = new HashMap<>();
        // private final Node head = new Node(0, 0);
        // private final Node tail = new Node(0, 0);
        //
        // public LRUCache(int capacity) {
        //     this.capacity = capacity;
        //     head.next = tail;
        //     tail.prev = head;
        // }
        //
        // public int get(int key) {
        //     Node node = nodes.get(key);
        //     if (node == null) {
        //         return -1;
        //     }
        //     moveToFront(node);
        //     return node.value;
        // }
        //
        // public void put(int key, int value) {
        //     Node node = nodes.get(key);
        //     if (node != null) {
        //         node.value = value;
        //         moveToFront(node);
        //         return;
        //     }
        //     Node created = new Node(key, value);
        //     nodes.put(key, created);
        //     insertAfterHead(created);
        //     if (nodes.size() > capacity) {
        //         Node leastRecent = tail.prev;
        //         unlink(leastRecent);
        //         nodes.remove(leastRecent.key);
        //     }
        // }
        //
        // private void moveToFront(Node node) {
        //     unlink(node);
        //     insertAfterHead(node);
        // }
        //
        // private void unlink(Node node) {
        //     node.prev.next = node.next;
        //     node.next.prev = node.prev;
        // }
        //
        // private void insertAfterHead(Node node) {
        //     node.next = head.next;
        //     node.prev = head;
        //     head.next.prev = node;
        //     head.next = node;
        // }

    public static void main(String[] args) {
        LRUCache cache = new LRUCache(2);
        cache.put(1, 1);
        cache.put(2, 2);
        assert cache.get(1) == 1;
        cache.put(3, 3);
        assert cache.get(2) == -1;
        cache.put(4, 4);
        assert cache.get(1) == -1;
        assert cache.get(3) == 3;
        assert cache.get(4) == 4;
        System.out.println("All test cases passed!");
    }
}


