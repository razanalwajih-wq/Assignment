package assignment_1;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        Assignment1 a1 = new Assignment1();

        System.out.println("===== ARRAY QUESTIONS (Q1 - Q4) =====");
        int[] arr = {10, 20, 30, 40, 50};
        System.out.println("Q1 Cloned Array: " + Arrays.toString(a1.cloneArray(arr)));
        System.out.println("Q2 After Random Remove: " + Arrays.toString(a1.removeRandomElement(arr)));
        System.out.println("Q3 After Removing 30: " + Arrays.toString(a1.removeSpecificElement(arr, 30)));
        a1.reverseArray(arr);
        System.out.println("Q4 Reversed Array: " + Arrays.toString(arr));

        System.out.println("\n===== SINGLY LINKED LIST QUESTIONS (Q5 - Q9) =====");
        Assignment1.SNode list1 = new Assignment1.SNode(1);
        list1.next = new Assignment1.SNode(2);
        list1.next.next = new Assignment1.SNode(3);

        Assignment1.SNode list2 = new Assignment1.SNode(4);
        list2.next = new Assignment1.SNode(5);

        Assignment1.SNode combined = a1.concatenateLists(list1, list2);
        System.out.print("Q5 Concatenated: ");
        a1.printSingly(combined);

        combined = a1.rotateRight(combined, 2);
        System.out.print("Q6 Rotated Right by 2: ");
        a1.printSingly(combined);

        System.out.println("Q7 Position of 3 (1-based): " + a1.searchSinglyPosition(combined, 3));
        System.out.println("Q8 Index of 5 (0-based): " + a1.findIndexSingly(combined, 5));

        combined = a1.removeAtPositionSingly(combined, 2);
        System.out.print("Q9 After Removing Position 2: ");
        a1.printSingly(combined);

        System.out.println("\n===== DOUBLY LINKED LIST QUESTIONS (Q10 - Q12) =====");
        Assignment1.DNode d1 = new Assignment1.DNode(10);
        Assignment1.DNode d2 = new Assignment1.DNode(20);
        Assignment1.DNode d3 = new Assignment1.DNode(10);
        Assignment1.DNode d4 = new Assignment1.DNode(30);
        d1.next = d2; d2.prev = d1;
        d2.next = d3; d3.prev = d2;
        d3.next = d4; d4.prev = d3;

        d1 = a1.removeDuplicatesDoubly(d1);
        System.out.print("Q10 Without Duplicates: ");
        a1.printDoubly(d1);
        System.out.print("Q11 ");
        a1.printReverseDoubly(d1);
        System.out.println("Q12 Index of 30 in Doubly List: " + a1.searchDoubly(d1, 30));

        System.out.println("\n===== CIRCULAR LINKED LIST QUESTIONS (Q13 - Q16) =====");
        Assignment1.CNode cHead = null;
        cHead = a1.insertAtPositionCircular(cHead, 100, 0);
        cHead = a1.insertAtPositionCircular(cHead, 200, 1);
        cHead = a1.insertAtPositionCircular(cHead, 300, 2);
        cHead = a1.insertAtPositionCircular(cHead, 400, 3);
        cHead = a1.insertAtPositionCircular(cHead, 250, 2);
        System.out.print("Q13 After Insertions: ");
        a1.printCircular(cHead);

        cHead = a1.deleteAtPositionCircular(cHead, 2);
        System.out.print("Q14 After Deleting Position 2: ");
        a1.printCircular(cHead);

        System.out.println("Q15 Index of 300 in Circular List: " + a1.searchCircular(cHead, 300));

        Assignment1.CNode[] halves = a1.splitCircularList(cHead);
        System.out.print("Q16 First Half: ");
        a1.printCircular(halves[0]);
        System.out.print("Q16 Second Half: ");
        a1.printCircular(halves[1]);
    }
}