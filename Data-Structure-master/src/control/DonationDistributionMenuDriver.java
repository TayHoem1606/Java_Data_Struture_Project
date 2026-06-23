/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package control;

/**
 *
 * @author Siah Zheng Yang
 */
import Dao.DoneeInitializer;
import adt.SortedDoublyLinkedList;
import adt.SortedListInterface;
import boundary.DonationDistributionMaintenanceUi;
import Dao.DataForDonationDistribution;

import Dao.DataForEvent;
import Dao.DoneeInitializer;
import Dao.DonationInitializer;

import entity.DistributionLine;
import entity.DonationDistribution;
import entity.DonationInfo;
import entity.Donee;
import entity.EventInfo;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;
import utility.MessageUI;
import utility.MessageUI2;

public class DonationDistributionMenuDriver {

    private static SortedListInterface<DonationDistribution> distributionList = new SortedDoublyLinkedList<>(); //change to distributionList
    DataForDonationDistribution distributionData = new DataForDonationDistribution();
    private static SortedListInterface<DonationInfo> donations = new SortedDoublyLinkedList<>();
    private static SortedListInterface<EventInfo> eventList = new SortedDoublyLinkedList<>();
    private static SortedListInterface<Donee> donees = new SortedDoublyLinkedList<>();
    private static DonationDistributionMaintenanceUi distributionUI = new DonationDistributionMaintenanceUi();

    public void runDistribution(SortedListInterface<DonationDistribution> distributionList, SortedListInterface<DonationInfo> donations, SortedListInterface<EventInfo> eventList, SortedListInterface<Donee> donees) {
        DataForDonationDistribution distributionData = new DataForDonationDistribution();
        DataForEvent eventData = new DataForEvent();
        DoneeInitializer doneeInitializer = new DoneeInitializer();

        this.donations = donations;
        this.eventList = eventList;
        this.donees = donees;
        this.distributionList = distributionList;

        Scanner sc = new Scanner(System.in);
        int option = 0;

        while (option != 6) {
            option = distributionUI.getMenuChoice();
            switch (option) {
                case 1: {
                    addDistribution();
                    break;
                }
                case 2: {
                    distributionUI.listDonationDistribution(distributionList);
                    break;
                }
                case 3: {
                    updateDistribution();
                    break;
                }
                case 4: {
                    removeDistribution();
                    break;
                }
                case 5: {
                    summaryReport();
                    break;
                }
                case 6: {
                    MessageUI.displayExitMsg();
                    break;
                }
                default: {
                    MessageUI.displayInvalidInputMsg();
                }
            }
        }
    }

    public static void addDistribution() {
        char confirmUpdate = 'n';
        int option = 0;
        DonationDistribution distribution = new DonationDistribution();
        String doneeID;
        String dateDistributed = "";
        do {
            do {
                option = distributionUI.getDonationCategory();

                if (option < 1 || option > 3) {
                    //MessageUI.displayInvalidChoiceMessage();
                }
            } while (option < 1 || option > 3);

            switch (option) {
                case 1: {
                    distribution.setDistributeCategory("Food");
                    distribution = distributionUI.getDistributedItemDetail(donations, distribution, "Food");
                    break;
                }
                case 2: {
                    distribution.setDistributeCategory("Item");
                    distribution = distributionUI.getDistributedItemDetail(donations, distribution, "Item");
                    break;
                }
                case 3: {
                    distribution.setDistributeCategory("Cash");
                    distribution = distributionUI.getDistributedItemDetail(donations, distribution, "Cash");
                    break;
                }
            }

            SortedListInterface<DistributionLine> distributionLineList = new SortedDoublyLinkedList();
            distribution = distributionUI.getDistributionLineList(donees, distribution, distributionLineList);

            distribution.setStatus(distributionUI.getStatus());

            if (distribution.getStatus().equalsIgnoreCase("Sent") || distribution.getStatus().equalsIgnoreCase("Sending")) {
                //Get Event Date
                distribution.setDateDistributed(distributionUI.getEventDate(eventList));
            } else {
                distribution.setDateDistributed("-");
            }

            do {
                confirmUpdate = distributionUI.inputConfirmEnter();
            } while (confirmUpdate != 'Y' && confirmUpdate != 'N' && confirmUpdate != 'X');

        } while (confirmUpdate == 'N');

        if (confirmUpdate == 'Y') {
            distributionList.add(distribution);
        }
    }

    public static void removeDistribution() {
        String deleteId;
        char confirmDelete;
        distributionUI.listDonationDistribution(distributionList);
        DonationDistribution distributionDelete = null;
        boolean foundID = false;
        do {
            deleteId = distributionUI.inputDeleteDistributionID();
            for (DonationDistribution distribution : distributionList) {
                if (distribution.getDistributionID().equalsIgnoreCase(deleteId)) {
                    foundID = true;
                    distributionDelete = distribution;
                }
            }
        } while (!foundID);

        do {
            confirmDelete = distributionUI.inputConfirmDelete();
            switch (confirmDelete) {
                case 'Y':
                    distributionList.remove(distributionDelete);
                    break;
                case 'N':
                    System.out.println("Delete process cancelled. ");
                    break;
                default:
                    System.out.println("Invalid input! Please retry");
            }
        } while (confirmDelete != 'Y' && confirmDelete != 'N');
    }

    public static void updateDistribution() {
        char confirmUpdate = 'Y';
        distributionUI.listDonationDistribution(distributionList);
        int option = 0;
        DonationDistribution updateDistribution = distributionUI.getUpdateDistribution(distributionList);
        DonationDistribution distribution = updateDistribution;

        do {
            int updateMode = 0;
            do {
                updateMode = distributionUI.getUpdateMode();
            } while (updateMode < 1 || updateMode > 3);

            String doneeID;

            switch (updateMode) {
                case 1: {
                    String currentCategory = updateDistribution.getDistributeCategory();
                    do {
                        option = distributionUI.getDonationCategory();

                        if (option < 1 || option > 3) {
                            MessageUI.displayInvalidInputMsg();
                        }
                    } while (option < 1 || option > 3);

                    switch (option) {
                        case 1: {
                            updateDistribution.setDistributeCategory("Food");
                            updateDistribution = distributionUI.getDistributedItemDetail(donations, updateDistribution, "Food");
                            break;
                        }
                        case 2: {
                            updateDistribution.setDistributeCategory("Item");
                            updateDistribution = distributionUI.getDistributedItemDetail(donations, updateDistribution, "Item");
                            break;
                        }
                        case 3: {
                            updateDistribution.setDistributeCategory("Cash");
                            updateDistribution = distributionUI.getDistributedItemDetail(donations, updateDistribution, "Cash");
                            break;
                        }
                    }

                    if (updateDistribution.getDistributeCategory().equalsIgnoreCase(currentCategory)) {
                        updateDistribution = distributionUI.updateDistributionLineList(donees, updateDistribution);
                    }
                    break;
                }
                case 2: {
                    updateDistribution = distributionUI.updateDistributionLineList(donees, updateDistribution);
                    break;
                }
                case 3: {
                    String currentStatus = updateDistribution.getStatus();
                    updateDistribution.setStatus(distributionUI.updateStatus(updateDistribution.getStatus()));
                    if (!updateDistribution.getStatus().equalsIgnoreCase(currentStatus)
                            && !updateDistribution.getStatus().equalsIgnoreCase("Pending")) {
                        updateDistribution.setDateDistributed(distributionUI.updateEventDate(
                                updateDistribution.getStatus(), eventList));
                    }
                }
            }

            confirmUpdate = distributionUI.inputConfirmUpdate();

        } while (confirmUpdate == 'C');

        switch (confirmUpdate) {
            case 'Y': {
                distributionList.amend(distribution, updateDistribution);
                break;
            }
            case 'N': {
                MessageUI2.cancelUpdateMessage();
                break;
            }
        }
    }

    public static void summaryReport() {
        SortedListInterface<DonationDistribution> distributionForSummary = new SortedDoublyLinkedList<>();
        String inputYear;
        int[] countNumberOfMonth = new int[12];
        while (true) {
            inputYear = distributionUI.inputYearForReport();

            if (inputYear.chars().allMatch(Character::isDigit) && inputYear.length() == 4) {
                break;  // Exit loop if input is valid
            } else {
                System.out.print("Invalid input! Please enter a 4-digit number as year.");
            }
        }

        for (DonationDistribution distribution : distributionList) {
            String checkDistributionDate = distribution.getDateDistributed();
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
            LocalDate date = LocalDate.parse(checkDistributionDate, formatter);
            int year = date.getYear();
            int month = date.getMonthValue();

            if (year == Integer.parseInt(inputYear)) {
                distributionForSummary.add(distribution);
                for (int i = 0; i < month; i++) {
                    if (i == month - 1) {
                        countNumberOfMonth[i]++;
                    }
                }
            }

        }

        // Initialize variables to find lowest and highest months
        int lowestMonth = 0; // To store the index of the month with the lowest events
        int highestMonth = 0; // To store the index of the month with the highest events
        int lowestMonthCount = Integer.MAX_VALUE; // To track the lowest event count
        int highestMonthCount = Integer.MIN_VALUE; // To track the highest event count

        // Determine the highest and lowest months
        for (int i = 0; i < countNumberOfMonth.length; i++) {
            int numberOfDistribution = countNumberOfMonth[i];
            if (numberOfDistribution > highestMonthCount) {
                highestMonthCount = numberOfDistribution;
                highestMonth = i; // Store the index of the month
            }
            if (numberOfDistribution < lowestMonthCount) {
                lowestMonthCount = numberOfDistribution;
                lowestMonth = i; // Store the index of the month
            }
        }

        String strHighestMonth = distributionUI.determineMonth(highestMonth);
        String strLowestMonth = distributionUI.determineMonth(lowestMonth);

        distributionUI.displaySummaryReport(distributionForSummary, inputYear, strHighestMonth, strLowestMonth);
        distributionUI.displayChart(countNumberOfMonth);
    }

    public static SortedListInterface<DonationDistribution> getDistributionList() {
        return distributionList;
    }

}
