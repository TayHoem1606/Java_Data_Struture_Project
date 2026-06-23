/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Dao;

/**
 *
 * @author Siah Zheng Yang
 */

import entity.DonationDistribution;
import entity.DistributionLine;
import entity.EventInfo;
import adt.SortedDoublyLinkedList;
import adt.SortedListInterface;
import entity.Donee;
import java.util.Arrays;
import java.util.List;
import java.util.ArrayList;
import java.util.Random;

public class DataForDonationDistribution {
    private static SortedListInterface<DonationDistribution> distributionList;
    
    public static void DataForDonationDistribution(SortedListInterface<EventInfo> eventList, 
            SortedListInterface<Donee> donees) {
        Random random = new Random();
        distributionList = new SortedDoublyLinkedList<>();
        
        List<String> categoryTypes = Arrays.asList("Item", "Food", "Cash");
        List<String> statusTypes = Arrays.asList("Pending", "Sending", "Sent");
        ArrayList<String> dateList = new ArrayList<String>();
        ArrayList<String> doneeIDList = new ArrayList<String>();
        List<String> foodList = Arrays.asList("Canned Goods", "Dry Goods", "Boxed Meal", "Snacks", "Condiments", "Powered Milk");
        List<String> itemList = Arrays.asList("Clothes", "Books", "Toys", "Blankets", "Electronics", "Furniture");
        
        int o = 0;
        for (EventInfo event : eventList) {
            dateList.add(event.getDate());
            o++;
        }
        
        o = 0;
        for (Donee donee : donees) {
            doneeIDList.add(donee.getDoneeId());
            o++;
        }
        
        for(int i = 0; i < 100; i++) {
            SortedListInterface<DistributionLine> distributionLines = new SortedDoublyLinkedList<>();
            String status = statusTypes.get(random.nextInt(statusTypes.size()));
            String date;
            switch(status) {
                case "Pending": {
                    date = "-";
                } 
                break;
                default: {
                    date = dateList.get(random.nextInt(dateList.size()));
                }
            }
            String category = categoryTypes.get(random.nextInt(categoryTypes.size()));
            int distributionLineCount = random.nextInt(1,10);
            int quantityOrAmount;
            String itemName;
            switch(category) {
                case "Cash":
                {
                    itemName = "Cash";
                    quantityOrAmount = random.nextInt(1000, 10000);
                    break;
                }
                case "Food": 
                {
                    itemName = foodList.get(random.nextInt(foodList.size()));
                    quantityOrAmount = random.nextInt(100, 1000);
                    break;
                }
                case "Item": {
                    itemName = itemList.get(random.nextInt(itemList.size()));
                    quantityOrAmount = random.nextInt(100, 1000) - 1;
                    break;
                }
                default : {
                    itemName = "";
                    quantityOrAmount = random.nextInt(100, 1000) - 1;
                }
            }
            for (int j = 0; j < distributionLineCount; j++) {
                int distributeQuantityOrAmount = random.nextInt(quantityOrAmount) + 1;
                
                String doneeID  = doneeIDList.get(random.nextInt(doneeIDList.size()));
                distributionLines.add(new DistributionLine(doneeID, distributeQuantityOrAmount));
                if (distributeQuantityOrAmount == quantityOrAmount) {
                    quantityOrAmount = 0;
                    break;
                } else {
                    quantityOrAmount -= distributeQuantityOrAmount;
                }
            }
            String donationID = "DI" + (random.nextInt(10) + 1);
            
            distributionList.add(new DonationDistribution(category, itemName, quantityOrAmount, status, date, donationID, distributionLines));
        }
        distributionList.add(new DonationDistribution("Item", "Clothes", 2, "Pendng", "-", "DI00101", null));
    }
    
    public SortedListInterface<DonationDistribution> getDonationDistributionList(SortedListInterface<EventInfo> eventList, 
            SortedListInterface<Donee> donees) {
        DataForDonationDistribution(eventList, donees);
        return distributionList;
    }
}
