package com.mycompany.blooddonor;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

public class Donor {
    private String name;
    private String bloodGroup;
    private String location;
    private String lastDonationDate;
    private boolean available;
    
    public Donor(String name, String bloodGroup, String location, String lastDonationDate) {
        this.name = name;
        this.bloodGroup = bloodGroup;
        this.location = location;
        this.lastDonationDate = lastDonationDate;
        this.available = checkAvailability();
    }
    
    private boolean checkAvailability() {
        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
            LocalDate lastDonation = LocalDate.parse(lastDonationDate, formatter);
            LocalDate today = LocalDate.now();
            long monthsBetween = ChronoUnit.MONTHS.between(lastDonation, today);
            return monthsBetween >= 3; // 3 months cooldown period
        } catch (Exception e) {
            // If date parsing fails, assume donor is available
            return true;
        }
    }
    
    // Getters and setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public String getBloodGroup() { return bloodGroup; }
    public void setBloodGroup(String bloodGroup) { this.bloodGroup = bloodGroup; }
    
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
    
    public String getLastDonationDate() { return lastDonationDate; }
    public void setLastDonationDate(String lastDonationDate) { 
        this.lastDonationDate = lastDonationDate; 
        this.available = checkAvailability();
    }
    
    public boolean isAvailable() { return available; }
    public void setAvailable(boolean available) { this.available = available; }
    
    public long getDaysUntilAvailable() {
        if (available) return 0;
        
        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
            LocalDate lastDonation = LocalDate.parse(lastDonationDate, formatter);
            LocalDate nextDonationDate = lastDonation.plusMonths(3);
            LocalDate today = LocalDate.now();
            
            return ChronoUnit.DAYS.between(today, nextDonationDate);
        } catch (Exception e) {
            return 0;
        }
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Donor donor = (Donor) obj;
        return name.equals(donor.name) && 
               bloodGroup.equals(donor.bloodGroup) && 
               location.equals(donor.location);
    }
    
    @Override
    public String toString() {
        String status = available ? "Available" : "Cooldown (" + getDaysUntilAvailable() + " days left)";
        return name + " (" + bloodGroup + ") - " + location + " - " + status + " - Last donation: " + lastDonationDate;
    }
}