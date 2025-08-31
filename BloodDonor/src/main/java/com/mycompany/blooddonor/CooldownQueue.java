
package com.mycompany.blooddonor;

public class CooldownQueue {
    private CooldownNode front;
    private CooldownNode rear;
    private int size;
    
    public CooldownQueue() {
        front = null;
        rear = null;
        size = 0;
    }
    
    // Add donor to the end of the queue
    public void enqueue(Donor donor) {
        CooldownNode newNode = new CooldownNode(donor);
        if (rear == null) {
            front = newNode;
            rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }
        size++;
    }
    
    // Remove donor from the front of the queue
    public Donor dequeue() {
        if (isEmpty()) {
            throw new RuntimeException("Queue is empty");
        }
        
        Donor donor = front.donor;
        front = front.next;
        
        if (front == null) {
            rear = null;
        }
        
        size--;
        return donor;
    }
    
    // Peek at the front donor without removing
    public Donor peek() {
        if (isEmpty()) {
            throw new RuntimeException("Queue is empty");
        }
        return front.donor;
    }
    
    // Check if queue contains a specific donor
    public boolean contains(Donor donor) {
        CooldownNode current = front;
        while (current != null) {
            if (current.donor.equals(donor)) {
                return true;
            }
            current = current.next;
        }
        return false;
    }
    
    // Remove a specific donor from anywhere in the queue
    public boolean remove(Donor donor) {
        if (isEmpty()) return false;
        
        // If front needs to be removed
        if (front.donor.equals(donor)) {
            dequeue();
            return true;
        }
        
        // Search for the donor to remove
        CooldownNode current = front;
        while (current.next != null) {
            if (current.next.donor.equals(donor)) {
                if (current.next == rear) {
                    rear = current;
                }
                current.next = current.next.next;
                size--;
                return true;
            }
            current = current.next;
        }
        
        return false;
    }
    
    // Get all donors in the queue as an array
    public Donor[] toArray() {
        Donor[] array = new Donor[size];
        CooldownNode current = front;
        int index = 0;
        while (current != null) {
            array[index++] = current.donor;
            current = current.next;
        }
        return array;
    }
    
    public boolean isEmpty() {
        return size == 0;
    }
    
    public int size() {
        return size;
    }
    
    public void clear() {
        front = null;
        rear = null;
        size = 0;
    }
}