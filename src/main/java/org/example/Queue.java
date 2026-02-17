package org.example;

import java.util.Iterator;
import java.util.NoSuchElementException;

public class Queue<Item> implements Iterable<Item> {
    private Item[] q;       // Array to store queue elements
    private int n;          // Number of elements on queue
    private int first;      // Index of first element of queue
    private int last;       // Index of next available slot

    // Constructor: Create an empty queue
    public Queue() {
        q = (Item[]) new Object[2]; // Initial capacity of 2
        n = 0;
        first = 0;
        last = 0;
    }

    // Is the queue empty?
    public boolean isEmpty() {
        return n == 0;
    }

    // Return the number of items in the queue
    public int size() {
        return n;
    }

    // Helper method to resize the underlying array
    @SuppressWarnings("unchecked")
    private void resize(int capacity) {
        assert capacity >= n;
        Item[] temp = (Item[]) new Object[capacity];
        for (int i = 0; i < n; i++) {
            temp[i] = q[(first + i) % q.length]; // Unwrap the circular buffer
        }
        q = temp;
        first = 0;
        last = n;
    }

    // Add an item to the back of the queue
    public void enqueue(Item item) {
        if (n == q.length) resize((int)(1.618 * q.length)); // golden ratio size if full
        q[last++] = item;
        if (last == q.length) last = 0;          // Wrap around
        n++;
    }

    // Remove an item from the front of the queue
    public Item dequeue() {
        if (this.isEmpty()) throw new NoSuchElementException("Queue underflow");
        Item item = q[first];
        q[first] = null; // Avoid loitering
        n--;
        first++;
        if (first == q.length) first = 0; // Wrap around

        // Shrink size if necessary (quarter full)
        if (n > 0 && n == q.length / 4) resize(q.length / 2);
        return item;
    }

    // Iterator implementation
    public Iterator<Item> iterator() {
        return new ArrayIterator();
    }

    private class ArrayIterator implements Iterator<Item> {
        private int i = 0;

        public boolean hasNext() {
            return i < n;
        }

        public Item next() {
            if (!hasNext()) throw new NoSuchElementException();
            Item item = q[(first + i) % q.length];
            i++;
            return item;
        }
    }
}