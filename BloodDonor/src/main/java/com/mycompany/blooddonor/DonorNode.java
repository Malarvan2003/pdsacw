package com.mycompany.blooddonor;

public class DonorNode {
    public Donor donor;
    public DonorNode next;
    
    public DonorNode(Donor donor) {
        this.donor = donor;
        this.next = null;
    }
}