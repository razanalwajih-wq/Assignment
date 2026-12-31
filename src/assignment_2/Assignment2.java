package assignment_2;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class Assignment2 {

    // ================= Question 1: Reverse a string using Stack =================
    public String reverseString(String str) {
        Stack<Character> stack = new Stack<>();
        for (char c : str.toCharArray()) {
            stack.push(c);
        }
        StringBuilder reversed = new StringBuilder();
        while (!stack.isEmpty()) {
            reversed.append(stack.pop());
        }
        return reversed.toString();
    }

    // ================= Question 2: Sort a stack using only another Stack =================
    public Stack<Integer> sortStack(Stack<Integer> input) {
        Stack<Integer> tempStack = new Stack<>();
        while (!input.isEmpty()) {
            int current = input.pop();
            while (!tempStack.isEmpty() && tempStack.peek() > current) {
                input.push(tempStack.pop());
            }
            tempStack.push(current);
        }
        return tempStack;
    }

    // ================= Question 3: Reverse the order of elements in a Queue =================
    public void reverseQueue(Queue<Integer> queue) {
        Stack<Integer> stack = new Stack<>();
        while (!queue.isEmpty()) {
            stack.push(queue.poll());
        }
        while (!stack.isEmpty()) {
            queue.add(stack.pop());
        }
    }

    // ================= Question 4: Priority Queue (smallest element dequeued first) =================
    public static class MinPriorityQueue {
        private ArrayList<Integer> heap = new ArrayList<>();

        public void enqueue(int val) {
            heap.add(val);
            int i = heap.size() - 1;
            while (i > 0) {
                int parent = (i - 1) / 2;
                if (heap.get(i) < heap.get(parent)) {
                    swap(i, parent);
                    i = parent;
                } else {
                    break;
                }
            }
        }

        public int dequeue() {
            if (heap.isEmpty()) throw new IllegalStateException("Priority Queue is empty");
            int min = heap.get(0);
            int last = heap.remove(heap.size() - 1);
            if (!heap.isEmpty()) {
                heap.set(0, last);
                heapifyDown(0);
            }
            return min;
        }

        public boolean isEmpty() {
            return heap.isEmpty();
        }

        private void heapifyDown(int i) {
            int size = heap.size();
            while (true) {
                int left = 2 * i + 1;
                int right = 2 * i + 2;
                int smallest = i;

                if (left < size && heap.get(left) < heap.get(smallest)) smallest = left;
                if (right < size && heap.get(right) < heap.get(smallest)) smallest = right;

                if (smallest != i) {
                    swap(i, smallest);
                    i = smallest;
                } else {
                    break;
                }
            }
        }

        private void swap(int i, int j) {
            int temp = heap.get(i);
            heap.set(i, heap.get(j));
            heap.set(j, temp);
        }
    }

    // ================= Question 5: Merge two sorted queues into a single sorted queue =================
    public Queue<Integer> mergeSortedQueues(Queue<Integer> q1, Queue<Integer> q2) {
        Queue<Integer> merged = new LinkedList<>();
        while (!q1.isEmpty() && !q2.isEmpty()) {
            if (q1.peek() <= q2.peek()) {
                merged.add(q1.poll());
            } else {
                merged.add(q2.poll());
            }
        }
        while (!q1.isEmpty()) merged.add(q1.poll());
        while (!q2.isEmpty()) merged.add(q2.poll());
        return merged;
    }
}