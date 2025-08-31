package com.mycompany.blooddonor;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class DonorRegistrationDialog extends JDialog {
    private DonorManager donorManager;
    private LocationGraph locationGraph;
    
    private JTextField nameField;
    private JComboBox<String> bloodGroupCombo;
    private JComboBox<String> locationCombo;
    private JTextField lastDonationField;
    
    public DonorRegistrationDialog(JFrame parent, DonorManager donorManager, LocationGraph locationGraph) {
        super(parent, "Register New Donor", true);
        this.donorManager = donorManager;
        this.locationGraph = locationGraph;
        
        setSize(400, 300);
        setLocationRelativeTo(parent);
        
        JPanel panel = new JPanel(new GridLayout(5, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        panel.add(new JLabel("Name:"));
        nameField = new JTextField();
        panel.add(nameField);
        
        panel.add(new JLabel("Blood Group:"));
        String[] bloodGroups = {"A+", "A-", "B+", "B-", "AB+", "AB-", "O+", "O-"};
        bloodGroupCombo = new JComboBox<>(bloodGroups);
        panel.add(bloodGroupCombo);
        
        panel.add(new JLabel("Location:"));
        String[] locations = {"Colombo", "Kandy", "Galle", "Jaffna", "Negombo", "Matara"};
        locationCombo = new JComboBox<>(locations);
        panel.add(locationCombo);
        
        panel.add(new JLabel("Last Donation (YYYY-MM-DD):"));
        lastDonationField = new JTextField();
        panel.add(lastDonationField);
        
        JButton registerButton = new JButton("Register");
        registerButton.addActionListener(e -> registerDonor());
        
        JButton cancelButton = new JButton("Cancel");
        cancelButton.addActionListener(e -> dispose());
        
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttonPanel.add(registerButton);
        buttonPanel.add(cancelButton);
        
        add(panel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
        
        setVisible(true);
    }
    
    private void registerDonor() {
        String name = nameField.getText().trim();
        String bloodGroup = (String) bloodGroupCombo.getSelectedItem();
        String location = (String) locationCombo.getSelectedItem();
        String lastDonation = lastDonationField.getText().trim();
        
        if (name.isEmpty() || lastDonation.isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                "Please fill in all fields", 
                "Error", 
                JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        Donor donor = new Donor(name, bloodGroup, location, lastDonation);
        donorManager.registerDonor(donor);
        
        JOptionPane.showMessageDialog(this, 
            "Donor registered successfully!", 
            "Success", 
            JOptionPane.INFORMATION_MESSAGE);
        
        dispose();
    }
}