/*
 * Problem: Linked List Cycle (LeetCode #141)
 * Difficulty: Easy
 * Approach: Floyd's Tortoise and Hare algorithm using slow and fast pointers
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 */

public class LC_0141_LinkedListCycle {

    static class ListNode {
        int val;
        ListNode next;

        ListNode(int val) {
            this.val = val;
        }
    }

    public boolean hasCycle(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) {
                return true;
            }
        }

        return false;
    }

    public static void main(String[] args) {
        LC_0141_LinkedListCycle solver = new LC_0141_LinkedListCycle();

        ListNode head1 = new ListNode(3);
        ListNode node2 = new ListNode(2);
        head1.next = node2;
        head1.next.next = new ListNode(0);
        head1.next.next.next = new ListNode(-4);
        head1.next.next.next.next = node2;
        System.out.println("Input: [3, 2, 0, -4] (cycle at index 1) -> Output: " + solver.hasCycle(head1));

        ListNode head2 = new ListNode(1);
        System.out.println("Input: [1] (no cycle) -> Output: " + solver.hasCycle(head2));
    }
}
