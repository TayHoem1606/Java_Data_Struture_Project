/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entity;
import adt.SortedListInterface;
import adt.SortedDoublyLinkedList;

import adt.SortedDoublyLinkedList;
import adt.SortedListInterface;

/**
 *
 * @author Siah Zheng Yang
 */
public class DonationDistribution implements Comparable<DonationDistribution> {
    private static int numOfDistribution = 0;
    private String distributionID;
    private String distributeCategory;
    private String distributionItemName;
    private String donationID;
    private int quantityOrAmount;
    private SortedListInterface<DistributionLine> distributionLines = new SortedDoublyLinkedList<>();
    private String status;
    private String dateDistributed;
    
    public DonationDistribution() {
        this.distributionID = "DD" + String.format("%03d", numOfDistribution + 1);
        this.distributeCategory = "";
        this.distributionItemName = "";
        this.quantityOrAmount = 0;
        this.distributionLines = null;
        this.donationID = "";
        this.status = "";
        this.dateDistributed = "-";
        numOfDistribution++;
    }
    

    public DonationDistribution(String distributeCategory, String distributionItemName, int quantityOrAmount, 
            String status, String dateDistributed, String donationID, SortedListInterface<DistributionLine> distributionLines) {
        this.distributionID = "DD" + String.format("%04d", numOfDistribution + 1);
        this.distributeCategory = distributeCategory;
        this.distributionItemName = distributionItemName;
        this.quantityOrAmount = quantityOrAmount;
        this.distributionLines = distributionLines;
        this.donationID = donationID;
        this.status = status;
        this.dateDistributed = dateDistributed;
        numOfDistribution++;
    }
    
    public String getDistributionID() {
        return this.distributionID;
    }
    
    public String getDistributeCategory() {
        return this.distributeCategory;
    }
    
    public String getDistributionItemName() {
        return this.distributionItemName;
    }
    
    public int getQuantityOrAmount() {
        return this.quantityOrAmount;
    }
    
    public SortedListInterface<DistributionLine> getDistributionLines() {
        return this.distributionLines;
    }
    
    public String getDonationID() {
        return this.donationID;
    }
    
    public String getStatus() {
        return this.status;
    }
    
    public String getDateDistributed() {
        return this.dateDistributed;
    }
    
    public static int getNumOfDistribution() {
        return numOfDistribution;
    }
    
    public void setDistributionID(String distributionID) {
        this.distributionID = distributionID;
    }
    
    public void setDistributeCategory(String distributeCategory) {
        this.distributeCategory = distributeCategory;
    }
    
    public void setDistributionItemName(String distributionItemName) {
        this.distributionItemName = distributionItemName;
    }
    
    public void setQuantityOrAmount(int quantityOrAmount) {
        this.quantityOrAmount = quantityOrAmount;
    }
    
    public void setDistributionLines(SortedListInterface<DistributionLine> distributionLines) {
        this.distributionLines = distributionLines;
    }
    
    public void setDonationID(String donationID) {
        this.donationID = donationID;
    }
    
    public void setStatus(String status) {
        this.status = status;
    }
    
    public void setDateDistributed(String dateDistributed) {
        this.dateDistributed = dateDistributed;
    }
    
    @Override
    public int compareTo(DonationDistribution dd) {
        return this.distributionID.compareTo(dd.distributionID);
    }
    
    @Override
    public String toString() {
        return String.format("%15s   %17s   %28s   %17d   %8s   %16s   %11s", this.distributionID, this.distributeCategory, 
                this.distributionItemName, this.quantityOrAmount, this.status, this.dateDistributed, this.donationID);
    }
}
