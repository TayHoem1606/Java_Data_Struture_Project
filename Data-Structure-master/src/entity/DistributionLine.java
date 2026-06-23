/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entity;

/**
 *
 * @author Siah Zheng Yang
 */
public class DistributionLine implements Comparable<DistributionLine> {
    private String distributeDoneeID;
    private int quantityOrAmount;
    
    public DistributionLine(String distributeDoneeID, int quantityOrAmount) {
        this.distributeDoneeID = distributeDoneeID;
        this.quantityOrAmount = quantityOrAmount;
    }
    
    public String getDoneeID() {
        return distributeDoneeID;
    }
    
    public int getQuantityOrAmount() {
        return quantityOrAmount;
    }
    
    public void setDoneeID(String distributeDoneeID) {
        this.distributeDoneeID = distributeDoneeID;
    }
    
    public void setQuantityOrAmount(int quantityOrAmount) {
        this.quantityOrAmount = quantityOrAmount;
    }
    
    @Override
    public int compareTo(DistributionLine distributeLine) {
        return this.distributeDoneeID.compareTo(distributeLine.distributeDoneeID);
    }
    
    @Override
    public String toString() {
        return String.format("%8s   %17d", this.distributeDoneeID, this.quantityOrAmount);
    }
}
