/*
 * 622. Design Circular Queue
 * Difficulty: Medium
 * Pattern: Linked List / Design
 *
 * Problem:
 * Design your implementation of the circular queue. The circular queue is a
 * linear data structure in which the operations are performed based on FIFO
 * (First In First Out) principle, and the last position is connected back to
 * the first position to make a circle. It is also called a Ring Buffer.
 *
 * Implement the MyCircularQueue class:
 * - MyCircularQueue(k) initializes the object with the size of the queue to be k.
 * - int Front() gets the front item from the queue. If the queue is empty, return -1.
 * - int Rear() gets the last item from the queue. If the queue is empty, return -1.
 * - boolean enQueue(int value) inserts an element into the circular queue. Return
 *   true if the operation is successful.
 * - boolean deQueue() deletes an element from the circular queue. Return true if
 *   the operation is successful.
 * - boolean isEmpty() checks whether the circular queue is empty or not.
 * - boolean isFull() checks whether the circular queue is full or not.
 *
 * You must solve the problem without using the built-in queue data structure.
 *
 * Example 1:
 * Input:
 * ["MyCircularQueue","enQueue","enQueue","enQueue","enQueue","Rear","isFull",
 *  "deQueue","enQueue","Rear"]
 * [[3],[1],[2],[3],[4],[],[],[],[4],[]]
 * Output:
 * [null,true,true,true,false,3,true,true,true,4]
 *
 * Constraints:
 * - 1 <= k <= 1000
 * - 0 <= value <= 1000
 * - At most 3000 calls will be made to enQueue, deQueue, Front, Rear, isEmpty,
 *   and isFull
 *
 * Notes:
 * - An array of size k plus head index and current size is enough.
 * - Rear index is (head + size - 1) % k. Next insert index is (head + size) % k.
 * - Time: O(1) per operation. Space: O(k).
 */

public class DesignCircularQueueLinkedList {
    public DesignCircularQueueLinkedList(int k) {
    }

    public boolean enQueue(int value) {
    }

    public boolean deQueue() {
    }

    public int Front() {
    }

    public int Rear() {
    }

    public boolean isEmpty() {
    }

    public boolean isFull() {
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

    // private static class Node {
    //     int val
    //     Node next;
    //     Node(int val) {
    //         this.val = val;
    //     }
    // }
    // private final int capacity;
    // private int size;
    // private Node head;
    // private Node tail;
    // public DesignCircularQueue(int k) {
    //     capacity = k;
    //     size = 0;
    // }
    // public boolean enQueue(int value) {
    //     if (isFull()) {
    //         return false;
    //     }
    //     Node node = new Node(value);
    //     if (isEmpty()) {
    //         head = node;
    //         tail = node;
    //     } else {
    //         tail.next = node;
    //         tail = node;
    //     }
    //     tail.next = head;
    //     size++;
    //     return true;
    // }
    // public boolean deQueue() {
    //     if (isEmpty()) {
    //         return false;
    //     }
    //     if (size == 1) {
    //         head = null;
    //         tail = null;
    //     } else {
    //         head = head.next;
    //         tail.next = head;
    //     }
    //     size--;
    //     return true;
    // }
    // public int Front() {
    //     return isEmpty() ? -1 : head.val;
    // }
    // public int Rear() {
    //     return isEmpty() ? -1 : tail.val;
    // }
    // public boolean isEmpty() {
    //     return size == 0;
    // }
    // public boolean isFull() {
    //     return size == capacity;
    // }

    public static void main(String[] args) {
        DesignCircularQueueLinkedList queue = new DesignCircularQueueLinkedList(3);
        assert queue.enQueue(1);
        assert queue.enQueue(2);
        assert queue.enQueue(3);
        assert !queue.enQueue(4);
        assert queue.Rear() == 3;
        assert queue.isFull();
        assert queue.deQueue();
        assert queue.enQueue(4);
        assert queue.Rear() == 4;
        System.out.println("All test cases passed!");
    }
}
