package com.mycompany.blooddonor;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;

public class BloodDonationApp extends JFrame {
    private DonorManager donorManager;
    private LocationGraph locationGraph;
    private JLabel statusLabel;
    
    public BloodDonationApp() {
        donorManager = new DonorManager();
        locationGraph = new LocationGraph();
        initializeSampleData();
        
        setTitle("Blood Donation Match Finder");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        // Create UI components
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // Title panel
        JPanel titlePanel = new JPanel();
        JLabel titleLabel = new JLabel("Blood Donation Match Finder");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titlePanel.add(titleLabel);
        
        // Status panel
        JPanel statusPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        statusLabel = new JLabel();
        updateStatusLabel();
        statusPanel.add(statusLabel);
        
        // Button panel
        JPanel buttonPanel = new JPanel(new GridLayout(2, 2, 10, 10));
        
        JButton registerButton = new JButton("Register Donor");
        JButton searchButton = new JButton("Search Donors");
        JButton emergencyButton = new JButton("Emergency Request");
        JButton cooldownButton = new JButton("View Cooldown Donors");
        JButton updateButton = new JButton("Update Cooldowns");
        JButton exitButton = new JButton("Exit");
        
        emergencyButton.setBackground(Color.RED);
        emergencyButton.setForeground(Color.WHITE);
        cooldownButton.setBackground(Color.ORANGE);
        
        buttonPanel.add(registerButton);
        buttonPanel.add(searchButton);
        buttonPanel.add(emergencyButton);
        buttonPanel.add(cooldownButton);
        
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        bottomPanel.add(updateButton);
        bottomPanel.add(exitButton);
        
        // Add action listeners
        registerButton.addActionListener(e -> openRegistrationDialog());
        searchButton.addActionListener(e -> openSearchDialog());
        emergencyButton.addActionListener(e -> handleEmergencyRequest());
        cooldownButton.addActionListener(e -> viewCooldownDonors());
        updateButton.addActionListener(e -> updateCooldowns());
        exitButton.addActionListener(e -> System.exit(0));
        
        panel.add(titlePanel, BorderLayout.NORTH);
        panel.add(statusPanel, BorderLayout.CENTER);
        panel.add(buttonPanel, BorderLayout.CENTER);
        panel.add(bottomPanel, BorderLayout.SOUTH);
        
        add(panel);
        setVisible(true);
        
        // Create a timer to update cooldowns every minute
        Timer timer = new Timer(60000, e -> updateCooldowns());
        timer.start();
    }
    
    private void updateStatusLabel() {
        int available = donorManager.getAvailableDonorsCount();
        int cooldown = donorManager.getCooldownDonorsCount();
        statusLabel.setText("Available Donors: " + available + " | Donors in Cooldown: " + cooldown);
    }
    
    private void initializeSampleData() {
        // Add sample locations
        String[] locations = {"Colombo", "Kandy", "Galle", "Jaffna", "Negombo", "Matara"};
        for (String location : locations) {
            locationGraph.addLocation(location);
        }
        
        // Add sample connections
        locationGraph.addConnection("Colombo", "Kandy", 100);
        locationGraph.addConnection("Colombo", "Negombo", 30);
        locationGraph.addConnection("Colombo", "Galle", 120);
        locationGraph.addConnection("Kandy", "Jaffna", 250);
        locationGraph.addConnection("Galle", "Matara", 30);
        
        // Add sample donors (some with recent donations to show cooldown)
        donorManager.registerDonor(new Donor("John Doe", "A+", "Colombo", "2023-01-15"));
        donorManager.registerDonor(new Donor("Jane Smith", "O-", "Kandy", "2023-03-20"));
        donorManager.registerDonor(new Donor("Robert Brown", "B+", "Galle", "2023-02-10"));
        donorManager.registerDonor(new Donor("Alice Johnson", "AB+", "Colombo", "2023-04-05"));
        donorManager.registerDonor(new Donor("David Wilson", "A-", "Negombo", LocalDate.now().minusMonths(2).format(java.time.format.DateTimeFormatter.ISO_DATE)));
        donorManager.registerDonor(new Donor("Sarah Davis", "O+", "Matara", LocalDate.now().minusMonths(1).format(java.time.format.DateTimeFormatter.ISO_DATE)));
    }
    
    private void openRegistrationDialog() {
        new DonorRegistrationDialog(this, donorManager, locationGraph);
        updateStatusLabel();
    }
    
    private void openSearchDialog() {
        new DonorSearchDialog(this, donorManager, locationGraph);
    }
    
    private void handleEmergencyRequest() {
        String bloodGroup = JOptionPane.showInputDialog(this, "Enter required blood group:");
        if (bloodGroup != null && !bloodGroup.trim().isEmpty()) {
            Donor emergencyDonor = donorManager.getEmergencyDonor(bloodGroup);
            if (emergencyDonor != null) {
                int option = JOptionPane.showConfirmDialog(this, 
                    "Emergency donor found:\n" + emergencyDonor.toString() + 
                    "\n\nMark this donor as used?",
                    "Emergency Donor", 
                    JOptionPane.YES_NO_OPTION);
                
                if (option == JOptionPane.YES_OPTION) {
                    donorManager.markDonorAsDonated(emergencyDonor);
                    JOptionPane.showMessageDialog(this, 
                        "Donor marked as used. They will be in cooldown for 3 months.",
                        "Donor Updated", 
                        JOptionPane.INFORMATION_MESSAGE);
                    updateStatusLabel();
                }
            } else {
                JOptionPane.showMessageDialog(this, 
                    "No available donors for blood group: " + bloodGroup,
                    "No Donors Found", 
                    JOptionPane.WARNING_MESSAGE);
            }
        }
    }
    
    private void viewCooldownDonors() {
        Donor[] cooldownDonors = donorManager.getCooldownDonorsArray();
        
        if (cooldownDonors.length == 0) {
            JOptionPane.showMessageDialog(this, 
                "No donors are currently in cooldown.",
                "Cooldown Donors", 
                JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        
        StringBuilder message = new StringBuilder();
        message.append("Donors in Cooldown (3 months between donations):\n\n");
        
        for (Donor donor : cooldownDonors) {
            message.append(donor.toString()).append("\n\n");
        }
        
        JTextArea textArea = new JTextArea(message.toString());
        textArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(textArea);
        scrollPane.setPreferredSize(new Dimension(500, 300));
        
        JOptionPane.showMessageDialog(this, scrollPane, "Cooldown Donors", JOptionPane.INFORMATION_MESSAGE);
    }
    
    private void updateCooldowns() {
        donorManager.updateDonorCooldowns();
        updateStatusLabel();
        JOptionPane.showMessageDialog(this, 
            "Donor cooldowns updated successfully!",
            "Cooldowns Updated", 
            JOptionPane.INFORMATION_MESSAGE);
    }
}