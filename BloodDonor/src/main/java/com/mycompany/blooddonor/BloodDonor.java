
package com.mycompany.blooddonor;

public class BloodDonor {
    public static void main(String[] args) {
        // Launch the Blood Donation Application
        javax.swing.SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new BloodDonationApp();
            }
        });
    }
}