package control;

import Dao.DonationInitializer;
import Dao.DonorInitializer;
import utility.ConsoleScreenCleaner;
import adt.*;
import boundary.DonationMaintenanceUI;
import entity.DonationInfo;
import entity.Donor;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Date;
import utility.MessageUI;

/**
 *
 * @author Barry
 */
public class DonationMaintenance {

    private static final SortedListInterface<Donor> donors = DonorInitializer.getInstance().getDonorList();
    private static final DonationMaintenanceUI donationUI = new DonationMaintenanceUI();
    private static final SortedListInterface<DonationInfo> donations = DonationInitializer.getInstance().getDonationList();
    //clear screen function
    private static final ConsoleScreenCleaner cleaner = new ConsoleScreenCleaner();
    private static String option = "";
    //declare to using date fromat
    private static final SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy");
    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");

    //to execute overall subsystem
    public void donation() {
        boolean valid = false;
        //validation using boolean
        while (!valid) {
            //prompt input by calling donationUI
            option = donationUI.getMenuOption();
            switch (option) {
                case "1":
                    valid = true;
                    cleaner.clearScreen();
                    donationUI.displayAllDonation(donations);
                    addDonation();
                    break;
                case "2":
                    valid = true;
                    cleaner.clearScreen();
                    donationUI.displayAllDonation(donations);
                    removeDonation(donations);
                    break;
                case "3":
                    valid = true;
                    cleaner.clearScreen();
                    searchDonation();
                    break;
                case "4":
                    valid = true;
                    cleaner.clearScreen();
                    amendDonation();
                    break;
                case "5":
                    valid = true;
                    cleaner.clearScreen();
                    displayDonation();
                    break;
                case "6":
                    valid = true;
                    cleaner.clearScreen();
                    filteredDonation();
                    break;
                case "7":
                    valid = true;
                    cleaner.clearScreen();
                    generateDonationReport();
                    break;
                case "8":
                    valid = true;
                    MessageUI.displayExitMsg();
                    break;
                default:
                    valid = false;
                    MessageUI.displayInvalidInputMsg();
                    break;
            }
        }
    }

    //add new donation 
    public void addDonation() {
        //declare empty string
        String strOption = "";
        String categories = "";
        String donationName = "";
        String quantity = "";
        String expDate = "";
        String expStatus = "";
        String donationStatus = "";
        String donorId = "";
        String registeredDate = "";
        boolean valid = false;
        //validation using boolean
        while (!valid) {
            //prompt input by calling donationUI
            option = donationUI.getAddDonationOption();
            switch (option) {
                case "0":
                    donation();
                    break;
                case "1":
                    valid = true;
                    //registeredDate enter automatically
                    registeredDate = dateFormat.format(new Date());
                    categories = "Cash";
                    donationName = "Cash";
                    donorId = checkDonorId();
                    donationStatus = donationStatusOption(donationStatus);
                    quantity = "RM" + getQuantity(quantity, 1);
                    expDate = "00-00-0000";
                    expStatus = "0";
                    break;
                case "2":
                    valid = true;
                    registeredDate = dateFormat.format(new Date());
                    categories = "Food";
                    donationName = getFoodOption(donationName);
                    quantity = getQuantity(quantity, 2);
                    //expDate validation and automatically to detect expired status
                    do {
                        expDate = donationUI.inputExpDate();
                        try {
                            LocalDate dateChecker = LocalDate.parse(expDate, formatter);
                            expStatus = checkExpiredStatus(dateChecker);
                            if (!checkDateBefore(expDate, LocalDate.now())) {
                                System.out.println("Expired Date is " + dateChecker);
                                System.out.println("\nExpired Status is " + expStatus);
                                valid = true;
                            } else {
                                MessageUI.displayInvalidBeforeDate();
                                valid = false;
                            }
                        } catch (Exception e) {
                            MessageUI.displayInvalidDateMsg();
                            valid = false;
                        }
                    } while (!valid);
                    donorId = checkDonorId();
                    donationStatus = donationStatusOption(donationStatus);
                    break;
                case "3":
                    valid = true;
                    registeredDate = dateFormat.format(new Date());
                    categories = "Item";
                    donationName = getItemOption(donationName);
                    quantity = getQuantity(quantity, 2);
                    donorId = checkDonorId();
                    donationStatus = donationStatusOption(donationStatus);
                    expDate = "00-00-0000";
                    expStatus = "0";
                    break;
                case "4":
                    MessageUI.displayExitMsg();
                    System.exit(0);
                    break;
                default:
                    MessageUI.displayInvalidInputMsg();
                    valid = false;
                    break;
            }
        }
        //create a temporary entity to store input
        DonationInfo newDonation = DonationInfo.createNewDonation(categories, donationName,
                quantity, expDate, expStatus, donationStatus, donorId, registeredDate);
        //call adt .add to add new donation
        donations.add(newDonation);
        MessageUI.successAdd();
        donationUI.displayAllDonation(donations);
        continueOption(strOption);
    }

    //remove existing donation
    public void removeDonation(SortedListInterface<DonationInfo> donationList) {
        String idRemoveDonation = "";
        String removeConfirmation;
        boolean donationFound = false;
        //boolean validation
        while (!donationFound) {
            idRemoveDonation = donationUI.getRemoveDonation();
            //check the input id is exist or not
            for (DonationInfo donation : donationList) {
                String id = donation.getDonationId();
                //if true
                if (id.equalsIgnoreCase(idRemoveDonation)) {
                    donationFound = true;
                    System.out.println(id + " exists");
                    removeConfirmation = donationUI.getRemoveConfirmation();
                    if (removeConfirmation.equals("Y")) {
                        donationList.remove(donation);
                        MessageUI.successRemove();
                    } else if (removeConfirmation.equals("N")) {
                        System.out.println("**Remove cancelled...");
                        donation();
                    } else {
                        MessageUI.displayInvalidInputMsg();
                    }
                    break;
                }
            }
            //if not exist
            if (!donationFound) {
                MessageUI.displayInvalidDonationIdMsg();
            }
        }
        if (donationList.isEmpty()) {
            MessageUI.displayListEmptyMsg();
        } else {
            MessageUI.displayAfterRemoveMsg();
            donationUI.displayAllDonation(donationList);
        }
    }

    //search donation list by any key value
    public void searchDonation() {
        boolean valid = false;
        //boolean validation
        while (!valid) {
            option = donationUI.getSearchInput();
            //matching DonationInfo wiht user input
            DonationInfo searchDonation = new DonationInfo(option, option, option,
                    option, option, option, option, option, option);
            SortedListInterface<DonationInfo> foundDonations = donations.search(searchDonation);
            if (!foundDonations.isEmpty()) {
                donationUI.displayAllDonation(foundDonations);
                continueOption(option);
                valid = true;
            } else {
                System.out.println("\n**No Value found! Please try again...");
            }
        }
    }

    //amend existing donation
    public void amendDonation() {
        String donationId = "";
        String donationName = "";
        String categories = "";
        String quantity = "";
        String expDate = "";
        String expStatus = "";
        String donationStatus = "";
        String donorId = "";
        String registeredDate = "";
        DonationInfo oldDonation = null;
        boolean valid = false;
        boolean idFound = false;

        while (!idFound) {
            donationUI.displayAllDonation(donations);
            donationId = donationUI.inputDonationId();
            for (DonationInfo donation : donations) {
                if (donation.getDonationId().equalsIgnoreCase(donationId)) {
                    oldDonation = donation;
                    idFound = true;
                    break; // Stop searching once the donation is found
                }
            }
            if (!idFound) {
                MessageUI.displayInvalidDonationIdMsg();
            } else {
                donationId = oldDonation.getDonationId();
                categories = oldDonation.getCategories();
                donationName = oldDonation.getDonationName();
                quantity = oldDonation.getQuantity();
                expDate = oldDonation.getExpDate();
                expStatus = oldDonation.getExpStatus();
                donationStatus = oldDonation.getDonationStatus();
                donorId = oldDonation.getDonorId();
                registeredDate = oldDonation.getDateRegistered();
                while (!valid) {
                    donationUI.displayADonation(oldDonation);
                    option = donationUI.getAmendDonationMenu();
                    switch (option) {
                        case "0":
                            valid = true;
                            donation();
                            break;
                        case "1":
                            valid = true;
                            categories = "Cash";
                            donationName = "Cash";
                            quantity = "RM" + getQuantity(quantity, 1);
                            expDate = "00-00-0000";
                            expStatus = "0";
                            askForEditConfirmation(oldDonation, donationId, categories, donationName,
                                    quantity, expDate, expStatus, donationStatus, donorId, registeredDate);
                            valid = continueAmendOption(valid);
                            break;
                        case "2":
                            valid = true;
                            categories = "Food";
                            donationName = getFoodOption(donationName);
                            quantity = getQuantity(quantity, 2);
                            do {
                                expDate = donationUI.inputExpDate();
                                try {
                                    LocalDate dateChecker = LocalDate.parse(expDate, formatter);
                                    expStatus = checkExpiredStatus(dateChecker);
                                    if (!checkDateBefore(expDate, LocalDate.now())) {
                                        System.out.println("Expired Date is " + expDate);
                                        System.out.println("Expired Status is " + expStatus);
                                        valid = true;
                                    } else {
                                        MessageUI.displayInvalidBeforeDate();
                                    }
                                } catch (Exception e) {
                                    MessageUI.displayInvalidDateMsg();
                                }
                            } while (!valid);
                            askForEditConfirmation(oldDonation, donationId, categories, donationName,
                                    quantity, expDate, expStatus, donationStatus, donorId, registeredDate);
                            valid = continueAmendOption(valid);
                            break;
                        case "3":
                            valid = true;
                            categories = "Item";
                            donationName = getItemOption(donationName);
                            quantity = getQuantity(quantity, 2);
                            expDate = "00-00-0000";
                            expStatus = "0";
                            donationUI.displayADonation(DonationInfo.amendDonation(donationId, categories, donationName,
                                    quantity, expDate, expStatus, donationStatus, donorId, registeredDate));
                            askForEditConfirmation(oldDonation, donationId, categories, donationName,
                                    quantity, expDate, expStatus, donationStatus, donorId, registeredDate);
                            valid = continueAmendOption(valid);
                            break;
                        case "4":
                            valid = true;
                            MessageUI.displayExitMsg();
                            System.exit(0);
                            break;
                        default:
                            valid = false;
                            MessageUI.displayInvalidInputMsg();
                            break;
                    }
                }
            }
        }
        if (valid == true) {
            donation();
        }
    }

    public void displayDonation() {
        donationUI.displayAllDonation(donations);
        continueOption(option);
    }
    public void filteredDonation() {
        String strOption = "";
        boolean valid = false;
        SortedListInterface<DonationInfo> cashDonations = filterDonationsByCategory("Cash");
        SortedListInterface<DonationInfo> foodDonations = filterDonationsByCategory("Food");
        SortedListInterface<DonationInfo> itemDonations = filterDonationsByCategory("Item");
        while (!valid) {
            option = donationUI.getFilteredDonationMenu();
            switch (option) {
                case "0":
                    valid = true;
                    donation();
                    break;
                case "1":
                    valid = true;
                    donationUI.displayAllDonation(cashDonations);
                    continueOption(strOption);
                    break;
                case "2":
                    valid = true;
                    donationUI.displayAllDonation(foodDonations);
                    continueOption(strOption);
                    break;
                case "3":
                    valid = true;
                    donationUI.displayAllDonation(itemDonations);
                    continueOption(strOption);
                    break;
                case "4":
                    valid = true;
                    MessageUI.displayExitMsg();
                    System.exit(0);
                    break;
                default:
                    valid = false;
                    MessageUI.displayInvalidInputMsg();
                    break;
            }
        }
    }

    public void generateDonationReport() {
        String strOption = "";
        String year = "";
        boolean valid = false;
        while (!valid) {
            year = donationUI.getGenerateSummaryYear();
            if (year.matches("\\d{4}")) {
                break;
            } else {
                MessageUI.displayInvalidInputMsg();
            }
        }
        int[][] donationsByCategory = getDonationsByMonth(year);
        donationUI.displayDonationSummaryReport(donationsByCategory, year);
        donationUI.displayDonationChart(donationsByCategory);
        continueOption(strOption);
    }

    public static int[][] getDonationsByMonth(String year) {
        int[] cashDonations = new int[12];
        int[] itemDonations = new int[12];
        int[] foodDonations = new int[12];
        for (DonationInfo donation : donations) {
            LocalDate dateRegistered = LocalDate.parse(donation.getDateRegistered(), formatter);
            String donationYear = String.valueOf(dateRegistered.getYear());
            if (donationYear.equals(year)) {
                int month = dateRegistered.getMonthValue() - 1;
                int quantity = Integer.parseInt(donation.getQuantity().replaceAll("[^0-9]", ""));
                switch (donation.getCategories().toLowerCase()) {
                    case "cash":
                        cashDonations[month] += quantity;
                        break;
                    case "item":
                        itemDonations[month] += quantity;
                        break;
                    case "food":
                        foodDonations[month] += quantity;
                        break;
                }
            }
        }
        return new int[][]{cashDonations, itemDonations, foodDonations};
    }

    public String donationStatusOption(String donationStatus) {
        boolean valid = false;
        while (!valid) {
            option = donationUI.deliveryStatus();
            switch (option) {
                case "1":
                    valid = true;
                    donationStatus = "Pending";
                    break;
                case "2":
                    valid = true;
                    donationStatus = "Delivered";
                    break;
                case "3":
                    valid = true;
                    MessageUI.displayExitMsg();
                    System.exit(0);
                    break;
                default:
                    valid = false;
                    MessageUI.displayInvalidInputMsg();
                    break;
            }
        }
        return donationStatus;
    }

    public String checkDonorId() {
        boolean correct = false;
        String donorId = "";
        while (!correct) {
            donorId = donationUI.getDonorId();
            for (Donor donor : donors) {
                if (donor.getDonorID().equalsIgnoreCase(donorId)) {
                    donationUI.displayADonor(donor);
                    correct = true;
                    break;
                }
            }
            if (!correct) {
                MessageUI.displayInvalidDonerIdMsg();
            }
        }
        return donorId;
    }

    public void askForEditConfirmation(DonationInfo oldDonation, String donationId, String categories, String donationName,
            String quantity, String expDate, String expStatus, String donationStatus, String donorId, String registeredDate) {
        boolean confirm = false;
        while (!confirm) {
            String strOption = donationUI.confirmEditOption();
            if (!strOption.equals("Y") && !strOption.equals("N")) {
                MessageUI.displayInvalidInputMsg();
            } else if (strOption.equals("N")) {
                donation();
                break;
            } else {
                DonationInfo newDonation = DonationInfo.amendDonation(donationId, categories, donationName,
                        quantity, expDate, expStatus, donationStatus, donorId, registeredDate);
                donations.amend(oldDonation, newDonation);
                MessageUI.displayAmendSuccess(donationId);
                donationUI.displayAllDonation(donations);
                break;
            }
        }
    }

    public void continueOption(String strOption) {
        do {
            strOption = donationUI.getContinueOption();
            switch (strOption) {
                case "Y":
                    donation();
                    break;
                case "N":
                    MessageUI.displayExitMsg();
                    System.exit(0);
                default:
                    MessageUI.displayInvalidInputMsg();
                    break;
            }
        } while (!strOption.equals("N"));
    }

    public static boolean continueAmendOption(boolean valid) {
        String strOption = "";

        do {
            strOption = donationUI.getBooleanContinueOption();
            switch (strOption) {
                case "Y":
                    valid = false;
                    break;
                case "N":
                    valid = true;
                    break;
                default:
                    MessageUI.displayInvalidConfirmationMsg();
                    break;
            }
        } while (!strOption.equals("Y") && !strOption.equals("N"));

        return valid;
    }

    public static boolean checkDateBefore(String newDateEntry, LocalDate currentDate) {
        try {
            LocalDate date = LocalDate.parse(newDateEntry, DateTimeFormatter.ofPattern("dd-MM-yyyy"));
            return date.isBefore(currentDate);

        } catch (DateTimeParseException e) {
            MessageUI.displayInvalidDateMsg();
            return false;
        }
    }

    public static String checkExpiredStatus(LocalDate expDate) {
        if (expDate.isAfter(LocalDate.now())) {
            return "Valid";
        } else {
            return "Unvalid";
        }
    }

    public static SortedListInterface<DonationInfo> filterDonationsByCategory(String category) {
        SortedListInterface<DonationInfo> filteredDonations = new SortedDoublyLinkedList<>();

        for (DonationInfo donation : donations) {
            if (donation.getCategories().equalsIgnoreCase(category)) {
                filteredDonations.add(donation);
            }
        }
        return filteredDonations;
    }

    public static String getFoodOption(String donationName) {
        boolean valid = true;
        do {
            String foodOption = donationUI.getAddFoodOption();
            switch (foodOption) {
                case "1":
                    donationName = "Canned Goods";
                    valid = true;
                    break;
                case "2":
                    donationName = "Dry Goods";
                    valid = true;
                    break;
                case "3":
                    donationName = "Boxed Meal";
                    valid = true;
                    break;
                case "4":
                    donationName = "Snacks";
                    valid = true;
                    break;
                case "5":
                    donationName = "Condiments";
                    valid = true;
                    break;
                case "6":
                    donationName = "Powered Milk";
                    valid = true;
                    break;
                case "7":
                    MessageUI.displayExitMsg();
                    System.exit(0);
                    break;
                default:
                    MessageUI.displayInvalidInputMsg();
                    valid = false;
                    break;
            }
        } while (!valid);
        return donationName;
    }

    public static String getItemOption(String donationName) {
        boolean valid = true;
        do {
            String itemOption = donationUI.getAddItemOption();
            switch (itemOption) {
                case "1":
                    donationName = "Clothes";
                    valid = true;
                    break;
                case "2":
                    donationName = "Books";
                    valid = true;
                    break;
                case "3":
                    donationName = "Toys";
                    valid = true;
                    break;
                case "4":
                    donationName = "Blankets";
                    valid = true;
                    break;
                case "5":
                    donationName = "Electronics";
                    valid = true;
                    break;
                case "6":
                    donationName = "Furniture";
                    valid = true;
                    break;
                case "7":
                    MessageUI.displayExitMsg();
                    System.exit(0);
                    break;
                default:
                    MessageUI.displayInvalidInputMsg();
                    valid = false;
                    break;
            }
        } while (!valid);
        return donationName;
    }

    public static String getQuantity(String quantity, int x) {
        boolean valid = true;
        do {
            if (x == 2) {
                quantity = donationUI.inputQuantity();
            } else {
                quantity = donationUI.inputCashQuantity();
            }

            try {
                int iQuantity = Integer.parseInt(quantity);
                if (iQuantity > 0 && iQuantity <= 10000) {
                    if (x == 2) {
                        System.out.println("Quantity is " + quantity);
                    } else {
                        System.out.println("Quantity is RM" + quantity);
                    }
                    valid = true;
                } else {
                    MessageUI.displayQuantityChecking();
                    valid = false;
                }
            } catch (NumberFormatException e) {
                MessageUI.displayInvalidInputMsg();
                valid = false;
            }

        } while (!valid);
        return quantity;
    }

    public void runDonation() {
        DonationMaintenance donationMaintenance = new DonationMaintenance();
        donationMaintenance.donation();
    }
}