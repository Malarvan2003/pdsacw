/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.blooddonor;

public class CooldownNode {
    public Donor donor;
    public CooldownNode next;
    
    public CooldownNode(Donor donor) {
        this.donor = donor;
        this.next = null;
    }
}