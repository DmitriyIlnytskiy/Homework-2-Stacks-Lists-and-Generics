package org.example;

public class QueueDriver {
    public static void main(String[] args) {
        System.out.println("Testing Queue (Resizing Array)");
        Queue<String> queue = new Queue<>();

        // Test isEmpty on new queue
        System.out.println("Is empty? " + queue.isEmpty()); // Expected: true

        // Test Enqueue
        System.out.println("\nEnqueueing: A, B, C");
        queue.enqueue("A");
        queue.enqueue("B");
        queue.enqueue("C");

        // Test Size
        System.out.println("Size: " + queue.size()); // Expected: 3

        // Test Iterator
        System.out.print("Queue contents: ");
        for (String s : queue) {
            System.out.print(s + " ");
        }
        System.out.println();

        // Test Dequeue
        System.out.println("\nDequeue: " + queue.dequeue()); // Expected: A
        System.out.println("Dequeue: " + queue.dequeue()); // Expected: B

        // Test Enqueue triggering resize/wrap-around
        System.out.println("\nEnqueueing: D, E, F");
        queue.enqueue("D");
        queue.enqueue("E");
        queue.enqueue("F");

        System.out.print("Queue contents after updates: ");
        for (String s : queue) {
            System.out.print(s + " ");
        }
        System.out.println();
        System.out.println("Size: " + queue.size()); // Expected: 4
    }
}