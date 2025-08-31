package com.mycompany.blooddonor;

public class DonorLinkedList {
    private DonorNode head;
    private int size;
    
    public DonorLinkedList() {
        head = null;
        size = 0;
    }
    
    // Add donor to the end of the list
    public void addDonor(Donor donor) {
        DonorNode newNode = new DonorNode(donor);
        if (head == null) {
            head = newNode;
        } else {
            DonorNode current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = newNode;
        }
        size++;
    }
    
    // Remove a specific donor
    public boolean removeDonor(Donor donor) {
        if (head == null) return false;
        
        // If head needs to be removed
        if (head.donor.equals(donor)) {
            head = head.next;
            size--;
            return true;
        }
        
        // Search for the donor to remove
        DonorNode current = head;
        while (current.next != null) {
            if (current.next.donor.equals(donor)) {
                current.next = current.next.next;
                size--;
                return true;
            }
            current = current.next;
        }
        
        return false;
    }
    
    // Check if list contains a donor
    public boolean containsDonor(Donor donor) {
        DonorNode current = head;
        while (current != null) {
            if (current.donor.equals(donor)) {
                return true;
            }
            current = current.next;
        }
        return false;
    }
    
    // Get donor at specific index
    public Donor getDonor(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
        
        DonorNode current = head;
        for (int i = 0; i < index; i++) {
            current = current.next;
        }
        return current.donor;
    }
    
    // Get all donors as an array
    public Donor[] toArray() {
        Donor[] array = new Donor[size];
        DonorNode current = head;
        int index = 0;
        while (current != null) {
            array[index++] = current.donor;
            current = current.next;
        }
        return array;
    }
    
    public int size() {
        return size;
    }
    
    public boolean isEmpty() {
        return size == 0;
    }
    
    public void clear() {
        head = null;
        size = 0;
    }
}