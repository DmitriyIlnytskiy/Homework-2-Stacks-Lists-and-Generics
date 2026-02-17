package org.example;

public class DequeDriver {
    public static void main(String[] args) {
        System.out.println("Testing Deque (Double-Linked List)");
        Deque<Integer> deque = new Deque<>();

        // Test isEmpty
        System.out.println("Is empty? " + deque.isEmpty()); // Expected: true

        // Test Push Right
        deque.pushRight(10);
        deque.pushRight(20);
        // Current: 10, 20

        // Test Push Left
        deque.pushLeft(5);
        deque.pushLeft(1);
        // Current: 1, 5, 10, 20

        System.out.print("Deque contents: ");
        for (int elem : deque) {
            System.out.print(elem + " ");
        }
        System.out.println(); // Expected: 1 5 10 20

        System.out.println("Size: " + deque.size()); // Expected: 4

        // Test Pop Left
        System.out.println("Pop Left: " + deque.popLeft()); // Expected: 1

        // Test Pop Right
        System.out.println("Pop Right: " + deque.popRight()); // Expected: 20

        System.out.print("Final Deque contents: ");
        for (int i : deque) {
            System.out.print(i + " ");
        }
        System.out.println(); // Expected: 5 10
    }
}