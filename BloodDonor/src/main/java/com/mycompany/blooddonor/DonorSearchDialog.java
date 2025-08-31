package com.mycompany.blooddonor;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Map;

public class DonorSearchDialog extends JDialog {
    private DonorManager donorManager;
    private LocationGraph locationGraph;
    
    private JComboBox<String> bloodGroupCombo;
    private JComboBox<String> locationCombo;
    private JTextArea resultsArea;
    
    public DonorSearchDialog(JFrame parent, DonorManager donorManager, LocationGraph locationGraph) {
        super(parent, "Search Donors", true);
        this.donorManager = donorManager;
        this.locationGraph = locationGraph;
        
        setSize(600, 500);
        setLocationRelativeTo(parent);
        
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        JPanel searchPanel = new JPanel(new GridLayout(2, 2, 10, 10));
        
        searchPanel.add(new JLabel("Blood Group:"));
        String[] bloodGroups = {"A+", "A-", "B+", "B-", "AB+", "AB-", "O+", "O-"};
        bloodGroupCombo = new JComboBox<>(bloodGroups);
        searchPanel.add(bloodGroupCombo);
        
        searchPanel.add(new JLabel("Your Location:"));
        String[] locations = {"Colombo", "Kandy", "Galle", "Jaffna", "Negombo", "Matara"};
        locationCombo = new JComboBox<>(locations);
        searchPanel.add(locationCombo);
        
        JButton searchButton = new JButton("Search");
        searchButton.addActionListener(e -> searchDonors());
        
        JButton cancelButton = new JButton("Close");
        cancelButton.addActionListener(e -> dispose());
        
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttonPanel.add(searchButton);
        buttonPanel.add(cancelButton);
        
        resultsArea = new JTextArea();
        resultsArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(resultsArea);
        
        panel.add(searchPanel, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);
        panel.add(buttonPanel, BorderLayout.SOUTH);
        
        add(panel);
        setVisible(true);
    }
    
    private void searchDonors() {
        String bloodGroup = (String) bloodGroupCombo.getSelectedItem();
        String location = (String) locationCombo.getSelectedItem();
        
        DonorLinkedList donors = donorManager.findDonorsByBloodGroup(bloodGroup);
        
        if (donors.isEmpty()) {
            resultsArea.setText("No donors found for blood group: " + bloodGroup);
            return;
        }
        
        // Get distances from the requested location
        Map<String, Integer> distances = locationGraph.findNearestDonors(location);
        
        StringBuilder results = new StringBuilder();
        results.append("Donors with blood group ").append(bloodGroup).append(":\n\n");
        
        for (int i = 0; i < donors.size(); i++) {
            Donor donor = donors.getDonor(i);
            int distance = distances.getOrDefault(donor.getLocation(), Integer.MAX_VALUE);
            results.append(donor.toString())
                  .append(" - Distance: ")
                  .append(distance != Integer.MAX_VALUE ? distance + " km" : "Unknown")
                  .append("\n\n");
        }
        
        resultsArea.setText(results.toString());
    }
}