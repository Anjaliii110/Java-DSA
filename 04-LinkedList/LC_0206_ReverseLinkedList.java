/*
 * Problem: Reverse Linked List (LeetCode #206)
 * Difficulty: Easy
 * Approach: Iterative three-pointer reversal (prev, curr, next)
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 */

public class LC_0206_ReverseLinkedList {

    static class ListNode {
        int val;
        ListNode next;

        ListNode(int val) {
            this.val = val;
        }
    }

    public ListNode reverseList(ListNode head) {
        ListNode prev = null;
        ListNode curr = head;

        while (curr != null) {
            ListNode nextTemp = curr.next;
            curr.next = prev;
            prev = curr;
            curr = nextTemp;
        }

        return prev;
    }

    private static String listToString(ListNode head) {
        StringBuilder sb = new StringBuilder("[");
        while (head != null) {
            sb.append(head.val);
            if (head.next != null) {
                sb.append(" -> ");
            }
            head = head.next;
        }
        sb.append("]");
        return sb.toString();
    }

    public static void main(String[] args) {
        LC_0206_ReverseLinkedList solver = new LC_0206_ReverseLinkedList();
        ListNode head = new ListNode(1);
        head.next = new ListNode(2);
        head.next.next = new ListNode(3);
        head.next.next.next = new ListNode(4);
        head.next.next.next.next = new ListNode(5);

        System.out.println("Input: " + listToString(head));
        ListNode reversed = solver.reverseList(head);
        System.out.println("Output: " + listToString(reversed));
    }
}
