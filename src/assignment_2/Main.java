package assignment_2;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class Main {
    public static void main(String[] args) {
        Assignment2 a2 = new Assignment2();

        // Test Q1
        System.out.println("Q1 Reverse String ('CyberSecurity'): " + a2.reverseString("CyberSecurity"));

        // Test Q2
        Stack<Integer> stack = new Stack<>();
        stack.push(34); stack.push(3); stack.push(31); stack.push(98); stack.push(23);
        System.out.println("Q2 Sorted Stack: " + a2.sortStack(stack));

        // Test Q3
        Queue<Integer> q = new LinkedList<>();
        q.add(10); q.add(20); q.add(30); q.add(40);
        a2.reverseQueue(q);
        System.out.println("Q3 Reversed Queue: " + q);

        // Test Q4
        Assignment2.MinPriorityQueue pq = new Assignment2.MinPriorityQueue();
        pq.enqueue(40); pq.enqueue(10); pq.enqueue(30); pq.enqueue(20);
        System.out.print("Q4 Priority Queue Dequeue Order (Smallest First): ");
        while (!pq.isEmpty()) {
            System.out.print(pq.dequeue() + " ");
        }
        System.out.println();

        // Test Q5
        Queue<Integer> q1 = new LinkedList<>();
        q1.add(1); q1.add(4); q1.add(7);
        Queue<Integer> q2 = new LinkedList<>();
        q2.add(2); q2.add(5); q2.add(8);
        System.out.println("Q5 Merged Sorted Queue: " + a2.mergeSortedQueues(q1, q2));
    }
}