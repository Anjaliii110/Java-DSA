/*
 * Problem: Implement Queue using Stacks (LeetCode #232)
 * Difficulty: Easy
 * Approach: Two stacks (inStack and outStack) with lazy transfer for amortized O(1) operations
 * Time Complexity: O(1) amortized per operation
 * Space Complexity: O(n)
 */

import java.util.ArrayDeque;
import java.util.Deque;

public class LC_0232_ImplementQueueUsingStacks {

    private final Deque<Integer> inStack;
    private final Deque<Integer> outStack;

    public LC_0232_ImplementQueueUsingStacks() {
        inStack = new ArrayDeque<>();
        outStack = new ArrayDeque<>();
    }

    public void push(int x) {
        inStack.push(x);
    }

    public int pop() {
        shiftStacks();
        return outStack.pop();
    }

    public int peek() {
        shiftStacks();
        return outStack.peek();
    }

    public boolean empty() {
        return inStack.isEmpty() && outStack.isEmpty();
    }

    private void shiftStacks() {
        if (outStack.isEmpty()) {
            while (!inStack.isEmpty()) {
                outStack.push(inStack.pop());
            }
        }
    }

    public static void main(String[] args) {
        LC_0232_ImplementQueueUsingStacks queue = new LC_0232_ImplementQueueUsingStacks();
        queue.push(1);
        queue.push(2);
        System.out.println("peek() -> " + queue.peek());
        System.out.println("pop() -> " + queue.pop());
        System.out.println("empty() -> " + queue.empty());
    }
}
