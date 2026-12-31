package assignment_1;

import java.util.HashSet;
import java.util.Random;

public class Assignment1 {

    // ================= Node Classes =================
    public static class SNode {
        int data;
        SNode next;
        public SNode(int data) { this.data = data; }
    }

    public static class DNode {
        int data;
        DNode prev, next;
        public DNode(int data) { this.data = data; }
    }

    public static class CNode {
        int data;
        CNode next;
        public CNode(int data) { this.data = data; }
    }

    // ================= Question 1: Clone an array =================
    public int[] cloneArray(int[] arr) {
        int[] copy = new int[arr.length];
        for (int i = 0; i < arr.length; i++) {
            copy[i] = arr[i];
        }
        return copy;
    }

    // ================= Question 2: Remove a random element from an array =================
    public int[] removeRandomElement(int[] arr) {
        if (arr.length == 0) return arr;
        Random rand = new Random();
        int randomIndex = rand.nextInt(arr.length);
        int[] result = new int[arr.length - 1];
        for (int i = 0, j = 0; i < arr.length; i++) {
            if (i != randomIndex) {
                result[j++] = arr[i];
            }
        }
        System.out.println("Removed random element: " + arr[randomIndex]);
        return result;
    }

    // ================= Question 3: Remove a specific element from an array =================
    public int[] removeSpecificElement(int[] arr, int target) {
        int count = 0;
        for (int val : arr) {
            if (val == target) count++;
        }
        if (count == 0) return arr;
        int[] result = new int[arr.length - count];
        for (int i = 0, j = 0; i < arr.length; i++) {
            if (arr[i] != target) {
                result[j++] = arr[i];
            }
        }
        return result;
    }

    // ================= Question 4: Reverse an array =================
    public void reverseArray(int[] arr) {
        int left = 0, right = arr.length - 1;
        while (left < right) {
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;
            left++;
            right--;
        }
    }

    // ================= Question 5: Concatenate two singly linked lists =================
    public SNode concatenateLists(SNode head1, SNode head2) {
        if (head1 == null) return head2;
        SNode temp = head1;
        while (temp.next != null) {
            temp = temp.next;
        }
        temp.next = head2;
        return head1;
    }

    // ================= Question 6: Rotate a linked list to the right by k places =================
    public SNode rotateRight(SNode head, int k) {
        if (head == null || head.next == null || k == 0) return head;
        SNode tail = head;
        int length = 1;
        while (tail.next != null) {
            tail = tail.next;
            length++;
        }
        k = k % length;
        if (k == 0) return head;

        tail.next = head;
        int stepsToNewTail = length - k;
        SNode newTail = head;
        for (int i = 1; i < stepsToNewTail; i++) {
            newTail = newTail.next;
        }
        SNode newHead = newTail.next;
        newTail.next = null;
        return newHead;
    }

    // ================= Question 7: Search for element in singly linked list (1-based position) =================
    public int searchSinglyPosition(SNode head, int target) {
        SNode temp = head;
        int pos = 1;
        while (temp != null) {
            if (temp.data == target) return pos;
            temp = temp.next;
            pos++;
        }
        return -1;
    }

    // ================= Question 8: Find index of a given data value (0-based, -1 if not found) =================
    public int findIndexSingly(SNode head, int value) {
        SNode temp = head;
        int index = 0;
        while (temp != null) {
            if (temp.data == value) return index;
            temp = temp.next;
            index++;
        }
        return -1;
    }

    // ================= Question 9: Remove at specific position (0-based) from singly linked list =================
    public SNode removeAtPositionSingly(SNode head, int pos) {
        if (head == null || pos < 0) return head;
        if (pos == 0) return head.next;
        SNode temp = head;
        for (int i = 0; temp != null && i < pos - 1; i++) {
            temp = temp.next;
        }
        if (temp == null || temp.next == null) return head;
        temp.next = temp.next.next;
        return head;
    }

    // ================= Question 10: Remove duplicates from doubly linked list =================
    public DNode removeDuplicatesDoubly(DNode head) {
        if (head == null) return null;
        HashSet<Integer> seen = new HashSet<>();
        DNode curr = head;
        while (curr != null) {
            if (seen.contains(curr.data)) {
                if (curr.prev != null) curr.prev.next = curr.next;
                if (curr.next != null) curr.next.prev = curr.prev;
            } else {
                seen.add(curr.data);
            }
            curr = curr.next;
        }
        return head;
    }

    // ================= Question 11: Traverse a doubly linked list in reverse and print =================
    public void printReverseDoubly(DNode head) {
        if (head == null) return;
        DNode tail = head;
        while (tail.next != null) {
            tail = tail.next;
        }
        System.out.print("Reverse Doubly List: ");
        while (tail != null) {
            System.out.print(tail.data + " ");
            tail = tail.prev;
        }
        System.out.println();
    }

    // ================= Question 12: Search for an element in a doubly linked list =================
    public int searchDoubly(DNode head, int target) {
        DNode curr = head;
        int index = 0;
        while (curr != null) {
            if (curr.data == target) return index;
            curr = curr.next;
            index++;
        }
        return -1;
    }

    // ================= Question 13: Insert a node at a specific position (0-based) in circular linked list =================
    public CNode insertAtPositionCircular(CNode head, int data, int pos) {
        CNode newNode = new CNode(data);
        if (head == null) {
            newNode.next = newNode;
            return newNode;
        }
        if (pos == 0) {
            CNode tail = head;
            while (tail.next != head) tail = tail.next;
            newNode.next = head;
            tail.next = newNode;
            return newNode;
        }
        CNode curr = head;
        for (int i = 0; i < pos - 1 && curr.next != head; i++) {
            curr = curr.next;
        }
        newNode.next = curr.next;
        curr.next = newNode;
        return head;
    }

    // ================= Question 14: Delete a node from a specific position (0-based) in circular linked list =================
    public CNode deleteAtPositionCircular(CNode head, int pos) {
        if (head == null) return null;
        if (head.next == head && pos == 0) return null;

        if (pos == 0) {
            CNode tail = head;
            while (tail.next != head) tail = tail.next;
            tail.next = head.next;
            return head.next;
        }
        CNode curr = head;
        for (int i = 0; i < pos - 1 && curr.next != head; i++) {
            curr = curr.next;
        }
        if (curr.next != head) {
            curr.next = curr.next.next;
        }
        return head;
    }

    // ================= Question 15: Search for an element in a circular linked list =================
    public int searchCircular(CNode head, int target) {
        if (head == null) return -1;
        CNode curr = head;
        int index = 0;
        do {
            if (curr.data == target) return index;
            curr = curr.next;
            index++;
        } while (curr != head);
        return -1;
    }

    // ================= Question 16: Split a circular linked list into two halves =================
    public CNode[] splitCircularList(CNode head) {
        if (head == null || head.next == head) return new CNode[]{head, null};
        CNode slow = head, fast = head;
        while (fast.next != head && fast.next.next != head) {
            fast = fast.next.next;
            slow = slow.next;
        }
        if (fast.next.next == head) {
            fast = fast.next;
        }
        CNode head1 = head;
        CNode head2 = slow.next;
        fast.next = head2;
        slow.next = head1;
        return new CNode[]{head1, head2};
    }

    // ================= Helper Print Methods =================
    public void printSingly(SNode head) {
        SNode temp = head;
        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("null");
    }

    public void printDoubly(DNode head) {
        DNode temp = head;
        while (temp != null) {
            System.out.print(temp.data + " <-> ");
            temp = temp.next;
        }
        System.out.println("null");
    }

    public void printCircular(CNode head) {
        if (head == null) { System.out.println("Empty"); return; }
        CNode temp = head;
        do {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        } while (temp != head);
        System.out.println("(back to head)");
    }
}