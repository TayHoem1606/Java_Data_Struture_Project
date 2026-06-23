/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entity;

import adt.SortedListInterface;

/**
 *
 * @author Tay Tem Hoe
 */
public class Donee implements Comparable<Donee>{
    private String doneeId;
    private String name;
    private String contactNo;
    private String address;
    private String postcode;
    private char category;
    private int donationRecord = 0;
    
    public Donee(){
        
    }

    public Donee(String doneeId, String name, String contactNo, String address,String postcode, char category) {
        this.doneeId = doneeId;
        this.name = name;
        this.contactNo = contactNo;
        this.address = address;
        this.postcode = postcode;
        this.category = category;
    }
    
    // Getters and Setters for the fields
    public String getDoneeId() {
        return doneeId;
    }

    public void setDoneeId(String doneeId) {
        this.doneeId = doneeId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getContactNo() {
        return contactNo;
    }

    public void setContactNo(String contactNo) {
        this.contactNo = contactNo;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getPostcode() {
        return postcode;
    }

    public void setPostcode(String postcode) {
        this.postcode = postcode;
    }

    public char getCategory() {
        return category;
    }

    public void setCategory(char category) {
        this.category = category;
    }

    public int getDonationRecord() {
        return donationRecord;
    }

    public void setDonationRecord() {
        this.donationRecord++;
    }

    @Override
    public int compareTo(Donee other) {
        return this.doneeId.compareTo(other.doneeId); // Compare by doneeId
    }

    @Override
    public String toString() {
        return String.format("|%-6s| %-25s| %-16s| %-35s| %-8s|", doneeId, name, contactNo, address + "," + postcode, category);
    }
    
     //Generate new Donee ID
    public String generateNextDoneeId(SortedListInterface<Donee> donees) {
        Donee donee = new Donee();
        
        String lastDoneeId = donee.getLastDoneeId(donees);

        if (lastDoneeId == null) {
            // If there are no Donees yet, start with "DE001"
            return "DE001";
        }

        return getNextDoneeId(lastDoneeId);
    }
    
    public String getLastDoneeId(SortedListInterface<Donee> donees){
        for (int i = 0; i < donees.size(); i++) {
            String lastDoneeId = donees.get(i).getDoneeId();
            if (i == donees.size() - 1) {
                return lastDoneeId;
            }
        }
        return null;
    }
    
    public String getNextDoneeId(String lastDoneeId) {
        // Extract the numeric part of the ID (assuming it's the last 3 characters)
        String prefix = lastDoneeId.substring(0, 2); // "DE"
        int numericPart = Integer.parseInt(lastDoneeId.substring(2)); // "010"

        // Increment the numeric part
        numericPart++;

        // Combine the prefix with the new numeric part
        return prefix + String.format("%03d", numericPart);
    }
    //Generate new Donee ID
    
}
