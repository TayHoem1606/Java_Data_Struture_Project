/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entity;

import adt.SortedDoublyLinkedList;
import adt.SortedListInterface;
import java.text.SimpleDateFormat;
import java.util.Comparator;
import java.util.Date;
import java.util.Objects;

/**
 *
 * @author Acer
 */
public class Donor implements Comparable<Donor>{
    // Private fields
    private String donorName;
    private String companyName;
    private String contactNumber;
    private String address;
    private String category;
    private String registrationDate;
    private String donorID;
    SortedListInterface<DonationInfo> donationList= new SortedDoublyLinkedList<>();
    
    public Donor(){
    
    }
    // Constructor
    public Donor(String donorID,String donorName,String companyName,String contactNumber, String address, String category,String registrationDate) {
        this.donorID=donorID;
        this.donorName = donorName;
        this.companyName=companyName;
        this.contactNumber = contactNumber;
        this.address = address;
        this.category = category;
        this.registrationDate=registrationDate;
    }
    
    

    
    public SortedListInterface<DonationInfo> getDonation(){
    return donationList;
    }
    
    public void setDonation(SortedListInterface<DonationInfo> donationList){
    this.donationList=donationList;
    
    }
    
    public String getDonorID() {
        return donorID;
    }

    public void setDonorID(String donorID) {
        this.donorID = donorID;
    }
    
    public String getDonorName() {
        return donorName;
    }

    public void setDonorName(String donorName) {
        this.donorName = donorName;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }
    public String getContactNumber() {
        return contactNumber;
    }

    public void setContactNumber(String contactNumber) {
        this.contactNumber = contactNumber;
    }

    
    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }


    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }
    
    public String getRegistrationDate() {
        return registrationDate;
    }

    public void setRegistrationDate(String registrationDate) {
        this.registrationDate = registrationDate;
    }
   
    
    @Override
public String toString() {
    return String.format("%-10s %-25s %-40s %-20s %-30s %-20s %-20s\n", 
                         donorID, 
                         donorName,
                         companyName, 
                         contactNumber, 
                         address, 
                         category,
                         registrationDate);
}



   
 @Override
    public int compareTo(Donor other) {
        // Default comparison logic: category first, then donorName
        int categoryComparison = this.category.compareTo(other.category);
        if (categoryComparison != 0) {
            return categoryComparison;
        }
        return this.donorName.compareTo(other.donorName);
    }
    public static Comparator<Donor> byCategoryAndName() {
        return Comparator
            .comparing(Donor::getCategory)
            .thenComparing(Donor::getDonorName);
    }
    
@Override
public boolean equals(Object obj) {
    if (this == obj) return true;
    if (obj == null || getClass() != obj.getClass()) return false;
    Donor donor = (Donor) obj;

    // Compare fields, ensuring null values are handled correctly
    return (this.donorID == null ? donor.donorID == null : this.donorID.equals(donor.donorID)) ||
           (this.donorName == null ? donor.donorName == null : this.donorName.equals(donor.donorName))||
           (this.companyName == null ? donor.companyName == null : this.companyName.equals(donor.companyName)) ||
           (this.address == null ? donor.address == null : this.address.equals(donor.address)) ||
           (this.category == null ? donor.category == null : this.category.equals(donor.category)) ||
           (this.contactNumber == null ? donor.contactNumber == null : this.contactNumber.equals(donor.contactNumber))||
           (this.registrationDate == null ? donor.registrationDate == null : this.registrationDate.equals(donor.registrationDate));
}



        @Override
    public int hashCode() {
        return Objects.hash(donorID, donorName, companyName, address, category, contactNumber, registrationDate);
    }

    }