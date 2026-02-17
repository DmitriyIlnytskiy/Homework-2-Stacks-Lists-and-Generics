package org.example;

import java.util.Iterator;
import java.util.NoSuchElementException;

public class Deque<Item> implements Iterable<Item> {
    private Node first; // Beginning of deque
    private Node last;  // End of deque
    private int n;      // Number of elements

    // Helper linked list class
    private class Node {
        Item item;
        Node next;
        Node prev;
    }

    // Constructor: Create an empty deque
    public Deque() {
        first = null;
        last = null;
        n = 0;
    }

    public boolean isEmpty() {
        return n == 0;
    }

    public int size() {
        return n;
    }

    // Add item to the left end (head)
    public void pushLeft(Item item) {
        Node oldFirst = first;
        first = new Node();
        first.item = item;
        first.next = oldFirst;
        first.prev = null; // New first has no previous

        if (this.isEmpty()) last = first;
        else           oldFirst.prev = first;

        n++;
    }

    // Add item to the right end (tail)
    public void pushRight(Item item) {
        Node oldLast = last;
        last = new Node();
        last.item = item;
        last.prev = oldLast;
        last.next = null; // New last has no next

        if (this.isEmpty()) first = last;
        else           oldLast.next = last;

        n++;
    }

    // Remove item from the left end
    public Item popLeft() {
        if (this.isEmpty()) throw new NoSuchElementException("Deque underflow");
        Item item = first.item;
        first = first.next;
        n--;

        if (this.isEmpty()) last = null;
        else           first.prev = null; // Avoid loitering

        return item;
    }

    // Remove item from the right end
    public Item popRight() {
        if (this.isEmpty()) throw new NoSuchElementException("Deque underflow");
        Item item = last.item;
        last = last.prev;
        n--;

        if (isEmpty()) first = null;
        else           last.next = null; // Avoid loitering

        return item;
    }

    public Iterator<Item> iterator() {
        return new ListIterator();
    }

    private class ListIterator implements Iterator<Item> {
        private Node current = first;

        public boolean hasNext() {
            return current != null;
        }

        public Item next() {
            if (!hasNext()) throw new NoSuchElementException();
            Item item = current.item;
            current = current.next;
            return item;
        }
    }
}