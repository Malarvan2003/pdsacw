package com.mycompany.blooddonor;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;

public class DonorManager {
    private HashMap<String, DonorLinkedList> donorsByBloodGroup;
    private DonorLinkedList emergencyList;
    private CooldownQueue cooldownQueue;
    
    public DonorManager() {
        donorsByBloodGroup = new HashMap<>();
        emergencyList = new DonorLinkedList();
        cooldownQueue = new CooldownQueue();
        
        // Initialize for all blood groups
        String[] bloodGroups = {"A+", "A-", "B+", "B-", "AB+", "AB-", "O+", "O-"};
        for (String bg : bloodGroups) {
            donorsByBloodGroup.put(bg, new DonorLinkedList());
        }
    }
    
    public void registerDonor(Donor donor) {
        String bloodGroup = donor.getBloodGroup();
        if (donorsByBloodGroup.containsKey(bloodGroup)) {
            // Add to blood group list
            donorsByBloodGroup.get(bloodGroup).addDonor(donor);
            
            // Add to emergency list if available
            if (donor.isAvailable()) {
                emergencyList.addDonor(donor);
            } else {
                cooldownQueue.enqueue(donor);
            }
            System.out.println("Donor registered: " + donor.getName());
        } else {
            System.out.println("Invalid blood group: " + bloodGroup);
        }
    }
    
    public DonorLinkedList findDonorsByBloodGroup(String bloodGroup) {
        return donorsByBloodGroup.getOrDefault(bloodGroup, new DonorLinkedList());
    }
    
    public Donor getEmergencyDonor(String bloodGroup) {
        // Search emergency list for matching blood group
        Donor[] emergencyDonors = emergencyList.toArray();
        for (Donor donor : emergencyDonors) {
            if (donor.getBloodGroup().equals(bloodGroup) && donor.isAvailable()) {
                return donor;
            }
        }
        return null;
    }
    
    public void updateDonorCooldowns() {
        // Check cooldown period (3 months between donations)
        int queueSize = cooldownQueue.size();
        int updatedCount = 0;
        
        for (int i = 0; i < queueSize; i++) {
            Donor donor = cooldownQueue.dequeue();
            if (donor.isAvailable()) {
                emergencyList.addDonor(donor);
                updatedCount++;
            } else {
                cooldownQueue.enqueue(donor);
            }
        }
        
        if (updatedCount > 0) {
            System.out.println(updatedCount + " donors are now available after cooldown");
        }
    }
    
    public void markDonorAsDonated(Donor donor) {
        donor.setLastDonationDate(LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd")));
        
        // Remove from emergency list
        emergencyList.removeDonor(donor);
        
        // Add to cooldown queue
        cooldownQueue.enqueue(donor);
    }
    
    public boolean deleteDonor(String name, String bloodGroup) {
        DonorLinkedList donors = donorsByBloodGroup.get(bloodGroup);
        if (donors != null) {
            // Find and remove donor from blood group list
            for (int i = 0; i < donors.size(); i++) {
                Donor donor = donors.getDonor(i);
                if (donor.getName().equals(name)) {
                    donors.removeDonor(donor);
                    
                    // Remove from emergency list
                    emergencyList.removeDonor(donor);
                    
                    // Remove from cooldown queue
                    cooldownQueue.remove(donor);
                    
                    return true;
                }
            }
        }
        return false;
    }
    
    public CooldownQueue getCooldownQueue() {
        return cooldownQueue;
    }
    
    public int getAvailableDonorsCount() {
        return emergencyList.size();
    }
    
    public int getCooldownDonorsCount() {
        return cooldownQueue.size();
    }
    
    // Get all donors in cooldown as an array for display
    public Donor[] getCooldownDonorsArray() {
        return cooldownQueue.toArray();
    }
}