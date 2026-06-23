/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package boundary;

/**
 *
 * @author Siah Zheng Yang
 */

import adt.SortedListInterface;
import adt.SortedDoublyLinkedList;
import entity.DonationInfo;
import entity.DonationDistribution;
import entity.DistributionLine;
import entity.Donee;
import entity.EventInfo;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;
import utility.MessageUI2;

public class DonationDistributionMaintenanceUi {
    Scanner sc = new Scanner(System.in);
    
    public int getMenuChoice() {
        System.out.println("\n\nDonation Distributions System    ");
        System.out.println("================================ ");
        System.out.println("1) Add Distribution to list      ");
        System.out.println("2) Track Distribution Status     ");
        System.out.println("3) Update Distribution Details   ");
        System.out.println("4) Remove Distribution from list ");
        System.out.println("5) Generate Distribution Report  ");
        System.out.println("6) Exit distribution system      ");
        System.out.println("================================ ");
        int option;
        try {
            System.out.print("Your Option() -> ");
            option = sc.nextInt();
        } catch (Exception e) {
            MessageUI2.displayErrorInputAlphabetMessage();
            sc.nextLine(); // Consume the invalid input to avoid an infinite loop
            option = 0;
        }
        return option;
    }
    
    public int getDonationCategory() {
        System.out.println("\n\n\n\n\nSelect 1 from the options below");
        System.out.println("1. Donate food");
        System.out.println("2. Donate item");
        System.out.println("3. Donate money");
        int option;
        try {
            System.out.print("Your Option() -> ");
            option = sc.nextInt();
        } catch (Exception e) {
            MessageUI2.displayErrorInputAlphabetMessage();
            sc.nextLine(); // Consume the invalid input to avoid an infinite loop
            option = 0;
        }
        
        return option;
    }
    
    public int getUpdateMode() {
        System.out.println("\n\n\n\n\nSelect 1 from the options below");
        System.out.println("1. Update distributed item / food & drink / amount");
        System.out.println("2. Update distribution line list ");
        System.out.println("3. Update status");
        int option;
        try {
            System.out.print("Your Option() -> ");
            option = sc.nextInt();
        } catch (Exception e) {
            MessageUI2.displayErrorInputAlphabetMessage();
            sc.nextLine(); // Consume the invalid input to avoid an infinite loop
            option = 0;
        }
        
        return option;
    }
    
    public int getDistributionLineListUpdateMode(int currentQuantityOrAmount) {
        System.out.println("\n\n\n\n\nCurrent quantity / amount left: " + currentQuantityOrAmount);
        System.out.println("Select 1 from the options below");
        System.out.println("1. Re-distribute all items / food / cash ");
        System.out.println("2. Add new donee to list");
        System.out.println("3. Update status");
        System.out.println("4. Update distribution line list ");
        int option;
        try {
            System.out.print("Your Option() -> ");
            option = sc.nextInt();
        } catch (Exception e) {
            MessageUI2.displayErrorInputAlphabetMessage();
            sc.nextLine(); // Consume the invalid input to avoid an infinite loop
            option = 0;
        }
        
        return option;
    }
    
    public void listDonationDistribution(SortedListInterface<DonationDistribution> distributionList) {
        System.out.println("\n\nDistributions List");
        System.out.println("================================================================================================================================");
        System.out.printf("%15s | %17s | %28s | %17s | %8s | %8s | %16s | %11s\n", "Distribution ID", "Donation Category", 
                "Item Name / Food Name / Cash", "Quantity / Amount", "Donee ID", "Status", "Date Distributed", "Donation ID");
        System.out.println("================================================================================================================================");
        System.out.println(distributionList.toString());
        System.out.println("================================================================================================================================");
        for(DonationDistribution distribution: distributionList) {
            if (distribution.getDistributionLines() != null) {
                System.out.printf("%s: \n", distribution.getDistributionID());
                System.out.printf("%8s   %17s\n", "DoneeID", "Quantity / Amount");
                System.out.println(distribution.getDistributionLines().toString());
            }
        }
        System.out.println("================================================================================================================================");
    }
    
    public void displaySummaryReport(SortedListInterface<DonationDistribution> distributionList, 
            String year,String highestMonth, String lowestMonth) {
        LocalDateTime now = LocalDateTime.now();
        int number = 1;
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("EEEE, MMMM dd, yyyy HH:mm:ss");
        String formattedDateTime = now.format(formatter);
        System.out.println("======================================================================================================================");
        System.out.println("\t\t\t\t\t      CHARITY DONATION SYSTEM");
        System.out.println("\t\t\t\t\t\t    DISTRIBUTION SUBSYSTEM");
        System.out.println("======================================================================================================================");
        System.out.println("\t\t\t\t\t    DISTRIBUTION MONTHLY ANALYSIS REPORT");
        System.out.println("----------------------------------------------------------------------------------------------------------------------");
        System.out.println("\t\t\t\t    Generated at: " + formattedDateTime);
        System.out.println("======================================================================================================================");
        System.out.println();
        for (DonationDistribution distribution : distributionList) {
            String DistributionID = distribution.getDistributionID();
            String distributeCategory = distribution.getDistributeCategory();
            String distributionItemName = distribution.getDistributionItemName();
            int quantityOrAmount = distribution.getQuantityOrAmount();
            String status = distribution.getStatus();
            String dateDistributed = distribution.getDateDistributed();
            String donationID = distribution.getDonationID();
            System.out.printf("%-4d %-15s %-17s %-28s %-17d %-8s %-16s %-11s\n", number++, DistributionID, distributeCategory, 
                distributionItemName, quantityOrAmount, status, dateDistributed, donationID);
        }
        System.out.println("======================================================================================================================");
        System.out.println();
        System.out.println("Number Of Event On " + year + " : " + number);
        System.out.println("Highest Number Hold Event On Month  " +highestMonth);
        System.out.println("Lowest Number Hold Event On Month " +lowestMonth);
        System.out.println();

    }
    
    public void displayChart(int[] summaryOfDistributionInEachMonth) {
        int maxCount = 10;
        System.out.println("(Number Of Distribution)");//print head label

        for (int i = 0; i < maxCount; i++) {
            System.out.printf("\t%2d|", -(i * 2 - 20));
            for (int j = 0; j < summaryOfDistributionInEachMonth.length; j++) {
                // Print a bar ('*') if the count is greater than the current row number
                if ((summaryOfDistributionInEachMonth[j] / 2) >= maxCount - i) {
                    System.out.print("  * ");
                } else {
                    System.out.print("    ");
                }
            }
            System.out.println();  // New line after each row
        }

        System.out.println("\t  -------------------------------------------------");
        System.out.println("\t    Jan Feb Mar Apr May Jun Jul Aug Sep Oct Nov Dec\t(Months)");

    }
    
    public String inputDonationID() {
        System.out.print("Enter ID to select a donation to distribute: ");
        String donationID = sc.nextLine();
        
        return donationID;
    }
    
    public int inputQuantity() {
        int quantity;
        try {
            System.out.print("Enter quantity: ");
            quantity = sc.nextInt();
        } catch (Exception e) {
            MessageUI2.displayErrorInputAlphabetMessage();
            sc.nextLine(); // Consume the invalid input to avoid an infinite loop
            quantity = 0;
        }
        return quantity;
    }
    
    public int inputAmount() {
        int donateAmount;
        try {
            System.out.print("Enter donate amount: ");
            donateAmount = sc.nextInt();
        } catch (Exception e) {
            MessageUI2.displayErrorInputAlphabetMessage();
            sc.nextLine(); // Consume the invalid input to avoid an infinite loop
            donateAmount = 0;
        }
        return donateAmount;
    }
    
    public int inputQuantityDistribute() {
        int quantity;
        try {
            System.out.print("Enter quantity to be distributed: ");
            quantity = sc.nextInt();
        } catch (Exception e) {
            MessageUI2.displayErrorInputAlphabetMessage();
            sc.nextLine(); // Consume the invalid input to avoid an infinite loop
            quantity = 0;
        }
        return quantity;
    }
    
    public int inputAmountDistribute() {
        int donateAmount;
        try {
            System.out.print("Enter donate amount to be distributed: ");
            donateAmount = sc.nextInt();
        } catch (Exception e) {
            MessageUI2.displayErrorInputAlphabetMessage();
            sc.nextLine(); // Consume the invalid input to avoid an infinite loop
            donateAmount = 0;
        }
        return donateAmount;
    }
    
    public String inputDoneeID() {
        System.out.print("Please enter doneeID: ");
        String doneeID = sc.next();
        return doneeID;
    }
    
    public String inputDistributeYN() {
        System.out.print("Donation distributed? (Y/N) : ");
        String distributeYN = sc.next();
        return distributeYN;
    }
    
    public String inputFinishDistributeYN() {
        System.out.print("Donattion finish distributed? (Y/N) : ");
        String finishDistributeYN = sc.next();
        return finishDistributeYN;
    }
    
    public char changeDistributeModeFromPending() {
        System.out.print("Donation change to? (R: remain unchange/D: to Sending/S: to Sent) : ");
        char distributeChangeMode = sc.next().toUpperCase().charAt(0);
        return distributeChangeMode;
    }
    
    public char changeDistributeModeFromSending() {
        System.out.print("Donation change to? (P: to Pending/R: remain unchange/S: to Sent) : ");
        char distributeChangeMode = sc.next().toUpperCase().charAt(0);
        return distributeChangeMode;
    }
    
    public char changeDistributeModeFromSent() {
        System.out.print("Donation change to? (P: to Pending/S: to Sending/R: remain unchange) : ");
        char distributeChangeMode = sc.next().toUpperCase().charAt(0);
        return distributeChangeMode;
    }
    
    public String inputEventID() {
        System.out.println("Enter event ID: ");
        String eventID = sc.next();
        return eventID;
    }
    
    public char inputConfirmEnter() {
        System.out.print("Confirm to enter the above information into database? (Y = enter/N = reenter/X to cancel add): ");
        char confirmUpdate = sc.next().toUpperCase().charAt(0);
        return confirmUpdate;
    }
    
    public String inputDeleteDistributionID() {
        System.out.print("Please enter the donation distribution id to delete: ");
        String deleteId = sc.next();
        
        return deleteId;
    }
    
    public String inputModifyDistributionID() {
        System.out.print("Please enter the donation distribution id to modify: ");
        String modifyId = sc.next();
        
        return modifyId;
    }
    
    public char inputConfirmDelete() {
        System.out.print("Confirm to delete? (Y/N): ");
        char confirmDelete = sc.next().toUpperCase().charAt(0);
        return confirmDelete;
    }
    
    public char inputConfirmUpdate() {
        System.out.print("Confirm to update? (Y = Yes/N = No/C = Continue Update): ");
        char confirmDelete = sc.next().toUpperCase().charAt(0);
        return confirmDelete;
    }
    
    public char inputContinueAddDonee() {
        System.out.print("Continue to add donee? (Y/N): ");
        char continueAdd = sc.next().toUpperCase().charAt(0);
        return continueAdd;
    }
    
    public String inputYearForReport() {
        System.out.print("Enter The Year You Want To Generate A Report : ");
        String yearForReport = sc.next();
        return yearForReport;
    }
    
    public String getStatus() {
        String status;
        
        String distributeYN = inputDistributeYN();
            
        switch (distributeYN) {
            case "Y":
            case "y":
            case "Yes":
            case "yes":
            {
                String distributeSentYN = inputFinishDistributeYN();

                switch (distributeSentYN) {
                    case "Y":
                    case "y":
                    case "Yes":
                    case "yes":
                    {
                        status = "Sent";
                        break;
                    }
                    case "N":
                    case "n":
                    case "No":
                    case "no":
                    {
                        status = "Sending";
                        break;
                    }
                    default: {
                        MessageUI2.displayNotRecognizedSendingMessage();
                        status = "Sending";
                    }
                }
                break;
            }
            case "N":
            case "n":
            case "No":
            case "no":
            {
                status = "Pending";
                break;
            }
            default: {
                MessageUI2.displayNotRecognizedPendingMessage();
                status = "Pending";
            }
        }
        
        return status;
    }
    
    public DonationDistribution getDistributionLineList(SortedListInterface<Donee> donees, 
            DonationDistribution distribution, SortedListInterface<DistributionLine> distributionLines) {
        SortedListInterface<DistributionLine> distributionLineList = distributionLines;
        System.out.println(donees);
        
        int remainQuantityOrAmount = distribution.getQuantityOrAmount();
        Donee tempDonee = null;
        DonationDistribution tempDistribution = distribution;
        boolean doneeExist;
        boolean stopAddDonee;
        boolean repeatExist;
        do {
            doneeExist = false;
            stopAddDonee = false;
            repeatExist = false;
            System.out.print("Donee entered: ");
            for (DistributionLine distributionLine : distributionLineList) {
                System.out.print(distributionLine.getDoneeID() + ", ");
            }
            System.out.println("...");
            String doneeID = inputDoneeID();

            for(Donee donee : donees) {
                if(donee.getDoneeId().equalsIgnoreCase(doneeID)) {
                    doneeExist = true;
                    tempDonee = donee;
                }
            }
            
            for (DistributionLine distributionLine : distributionLineList) {
                if (doneeID.equalsIgnoreCase(distributionLine.getDoneeID())) {
                    repeatExist = true;
                }
            }
            
            int distributeQuantityOrAmount;
            if(doneeExist && !repeatExist) {
                switch(distribution.getDistributeCategory())
                {
                    case "Cash":
                    {
                        do {
                            distributeQuantityOrAmount = inputAmountDistribute();
                        }while(distributeQuantityOrAmount > remainQuantityOrAmount);
                        remainQuantityOrAmount -= distributeQuantityOrAmount;
                        break;
                    }
                    default: {
                        do {
                            distributeQuantityOrAmount = inputQuantityDistribute();
                        }while(distributeQuantityOrAmount > remainQuantityOrAmount);
                        remainQuantityOrAmount -= distributeQuantityOrAmount;
                    }
                }
                distributionLineList.add(new DistributionLine(tempDonee.getDoneeId(), distributeQuantityOrAmount));
                
                if (remainQuantityOrAmount == 0) {
                    stopAddDonee = true;
                    tempDistribution.setQuantityOrAmount(remainQuantityOrAmount);
                } else {
                    char continueAddDonee = inputContinueAddDonee();
                    if (continueAddDonee == 'N') {
                        stopAddDonee = true;
                        tempDistribution.setQuantityOrAmount(remainQuantityOrAmount);
                    } 
                }
            }
        } while(!doneeExist || !stopAddDonee);
        
        tempDistribution.setDistributionLines(distributionLineList);
        return tempDistribution;
    }
    
    public String updateStatus(String currentStatus) {
        String status = "";
        char distributeSentMode;
        
        switch(currentStatus) {
            case "Pending":
            {
                distributeSentMode = changeDistributeModeFromPending();

                switch (distributeSentMode) {
                    case 'R':
                    {
                        status = "Pending";
                        break;
                    }
                    case 'D':
                    {
                        status = "Sending";
                        break;
                    }
                    case 'S':
                    {
                        status = "Sent";
                        break;
                    }
                    default: {
                        MessageUI2.displayNotRecognizedUnchangeStatusMessage();
                        status = "Pending";
                    }
                }
                break;
            }
            case "Sending": 
            {
                distributeSentMode = changeDistributeModeFromSending();

                switch (distributeSentMode) {
                    case 'P':
                    {
                        status = "Pending";
                        break;
                    }
                    case 'R':
                    {
                        status = "Sending";
                        break;
                    }
                    case 'S':
                    {
                        status = "Sent";
                        break;
                    }
                    default: {
                        MessageUI2.displayNotRecognizedUnchangeStatusMessage();
                        status = "Sending";
                    }
                }
                break;
            }
            case "Sent": 
            {
                distributeSentMode = changeDistributeModeFromSent();

                switch (distributeSentMode) {
                    case 'P':
                    {
                        status = "Pending";
                        break;
                    }
                    case 'S':
                    {
                        status = "Sending";
                        break;
                    }
                    case 'R':
                    {
                        status = "Sent";
                        break;
                    }
                    default: {
                        MessageUI2.displayNotRecognizedUnchangeStatusMessage();
                        status = "Sent";
                    }
                }
                break;
            }
        }
        
        return status;
    }
    
    public String updateEventDate(String status, SortedListInterface<EventInfo> eventList) {
        String date = "-";
        switch(status) {
            case "Pending":
            {
                date = "-";
            }
            case "Sending":
            case "Sent":
            {
                date = getEventDate(eventList);
            }
        }
        return date;
    }
    
    public DonationDistribution updateDistributionLineList(SortedListInterface<Donee> donees, 
            DonationDistribution updateDistribution) {
        DonationDistribution tempDistribution = updateDistribution;
        int updateMode = 0;
        
        do {
            updateMode = getDistributionLineListUpdateMode(tempDistribution.getQuantityOrAmount());
        
            switch(updateMode) {
                case 1: 
                {
                    int quantityOrAmount = tempDistribution.getQuantityOrAmount();
                    for (DistributionLine distributionLine : tempDistribution.getDistributionLines()) {
                        quantityOrAmount += distributionLine.getQuantityOrAmount();
                    }
                    tempDistribution.setQuantityOrAmount(quantityOrAmount);
                    
                    SortedListInterface<DistributionLine> distributionLineList = new SortedDoublyLinkedList();
                    tempDistribution = getDistributionLineList(donees, tempDistribution, distributionLineList);
                }
                case 2:
                {
                    SortedListInterface<DistributionLine> distributionLineList = tempDistribution.getDistributionLines();
                    tempDistribution = getDistributionLineList(donees, tempDistribution, distributionLineList);
                }
            }
        } while (updateMode < 1 || updateMode > 2);
        
        return tempDistribution;
    }
    
    public DonationDistribution getDistributedItemDetail(SortedListInterface<DonationInfo> donations, DonationDistribution distribution, 
            String keyword) {
        int i = 0;
        int stockQuantity = 0;
        int quantityOrAmount = 0;
        String donationID;
        boolean foundDonationIndex = false;
        DonationDistribution tempDistribution = distribution;
        
        for (DonationInfo donation : donations) {
            if (donation.getCategories().equalsIgnoreCase(keyword)) {
                System.out.println(donation);
            }
        }

        do {
            donationID = inputDonationID();
            for (DonationInfo donation : donations) {
                if (donation.getCategories().equalsIgnoreCase(keyword) &&
                        donation.getDonationId().equalsIgnoreCase(donationID)) {
                    
                    if (donation.getCategories().equalsIgnoreCase("Cash")) {
                        stockQuantity = Integer.parseInt(donation.getQuantity().substring(2));
                    } else {
                        stockQuantity = Integer.parseInt(donation.getQuantity());
                    }
                    tempDistribution.setDistributionItemName(donation.getDonationName());
                    tempDistribution.setDonationID(donationID);
                    foundDonationIndex = true;
                    
                }
                i++;
            }
            if (!foundDonationIndex) {
                i = 0;
                MessageUI2.displayDonationIDNotFoundErrorMessage();
            }
        } while(!foundDonationIndex);
        
        do {
            if (keyword.equalsIgnoreCase("Cash")) {
                quantityOrAmount = inputAmount();
            } else {
                quantityOrAmount = inputQuantity();
            }
            if (stockQuantity < quantityOrAmount) {
                if (keyword.equalsIgnoreCase("Cash")) {
                    MessageUI2.displayQuantityStockNotEnoughErrorMessage();
                } else {
                    quantityOrAmount = inputQuantity();
                }
            }
        } while(stockQuantity < quantityOrAmount);
        
        tempDistribution.setQuantityOrAmount(quantityOrAmount);
        
        return tempDistribution;
    }
    
    public String getEventDate(SortedListInterface<EventInfo> eventList) {
        System.out.println(eventList);
        String distributeToEventID;
        String date = "";
        boolean found = false;
        do {
            distributeToEventID = inputEventID();
            for (EventInfo event : eventList) {
                if (event.getEventId().equalsIgnoreCase(distributeToEventID)) {
                    date = event.getDate();
                    found = true;
                }
            }
        } while (!found);
        
        return date;
    }
    
    public DonationDistribution getUpdateDistribution(SortedListInterface<DonationDistribution> distributionList) {
        boolean idExist = false;
        DonationDistribution updateDistribution = null;
        do {
            String updateID = inputModifyDistributionID();
            for (DonationDistribution distribution : distributionList) {
                if (distribution.getDistributionID().equalsIgnoreCase(updateID)) {
                    idExist = true;
                    updateDistribution = distribution;
                }
            }
            if (!idExist) {
                MessageUI2.displayDistributionIdNotFoundMessage();
            }
        } while(!idExist);
        
        return updateDistribution;
    }
    
    public String determineMonth(int month) {
        switch (month + 1) {
            case 1:
                return "January";

            case 2:
                return "February";

            case 3:
                return "March";

            case 4:
                return "April";

            case 5:
                return "May";

            case 6:
                return "June";

            case 7:
                return "July";

            case 8:
                return "August";

            case 9:
                return "September";

            case 10:
                return "October";

            case 11:
                return "November";

            case 12:
                return "December";

            default:
                return "Invalid month";

        }
    }
}
