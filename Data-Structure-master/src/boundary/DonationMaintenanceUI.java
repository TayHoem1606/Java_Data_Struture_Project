/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package boundary;

import entity.DonationInfo;
import entity.Donor;
import java.util.Scanner;
import adt.SortedListInterface;
import java.text.SimpleDateFormat;

/**
 *
 * @author Barry
 */
public class DonationMaintenanceUI {

    Scanner scanner = new Scanner(System.in);

    public String getMenuOption() {
        System.out.println("\n\n*Donation Menu*");
        System.out.println("1. Add donation");
        System.out.println("2. Remove donation");
        System.out.println("3. Search donation");
        System.out.println("4. Amend donation");
        System.out.println("5. Display donation");
        System.out.println("6. Filter donation");
        System.out.println("7. Generate Summary Report");
        System.out.println("8. Exit");
        System.out.print("\nPlease enter your option: ");
        String option = scanner.nextLine().trim();
        return option;
    }

    public String getAddFoodOption() {
        System.out.println("\n\n*Food Donation Menu*");
        System.out.println("1. Canned Goods");
        System.out.println("2. Dry Goods");
        System.out.println("3. Boxed Meal");
        System.out.println("4. Snacks");
        System.out.println("5. Condiments");
        System.out.println("6. Powered Milk");
        System.out.println("7. Exit");
        System.out.print("\nPlease enter your option: ");
        String option = scanner.nextLine().trim();
        return option;
    }

    public String getAddItemOption() {
        System.out.println("\n\n*Item Donation Menu*");
        System.out.println("1. Clothes");
        System.out.println("2. Books");
        System.out.println("3. Toys");
        System.out.println("4. Blankets");
        System.out.println("5. Electronics");
        System.out.println("6. Furniture");
        System.out.println("7. Exit");
        System.out.print("\nPlease enter your option: ");
        String option = scanner.nextLine().trim();
        return option;
    }

    public String getAddDonationOption() {
        System.out.println("\n\n*Add Donation Menu*");
        System.out.println("0. Back");
        System.out.println("1. Cash");
        System.out.println("2. Food");
        System.out.println("3. Item");
        System.out.println("4. Exit");
        System.out.print("\nPlease enter your option: ");
        String option = scanner.nextLine().trim();
        return option;
    }

    public String getAmendDonationMenu() {
        System.out.println("\n\n*Amend Donation Menu*");
        System.out.println("0. Back");
        System.out.println("1. Cash");
        System.out.println("2. Food");
        System.out.println("3. Item");
        System.out.println("4. Exit");
        System.out.print("\nPlease enter your option (Donation that you want to amend): ");
        String option = scanner.nextLine().trim();
        return option;
    }

    public String getFilteredDonationMenu() {
        System.out.println("\n\n*Filter Donation Menu*");
        System.out.println("0. Back");
        System.out.println("1. Filter by Cash");
        System.out.println("2. Filter by Food");
        System.out.println("3. Filter by Item");
        System.out.println("4. Exit");
        System.out.print("\nPlease enter your option (Category that you want to display): ");
        String option = scanner.nextLine().trim();
        return option;
    }

    public String getGenerateDonationSummaryMenu() {
        System.out.println("\n*Generate Donation Summary Report*");
        System.out.println("0. Back");
        System.out.println("1. The Top Donation in Cash");
        System.out.println("2. The Top Donation in Food");
        System.out.println("3. The Top Donation in Item");
        System.out.println("4. Exit");
        System.out.println("\nPlease enter your option to generate report: ");
        String option = scanner.nextLine().trim();
        return option;
    }

    public void displayAllDonation(SortedListInterface<DonationInfo> donationList) {
        int no = 1;
        System.out.println("-------------------------------------------------------------------------------------------------------------------------------------------");
        System.out.println("|                                                    Donation List                                                                        |");
        System.out.println("-------------------------------------------------------------------------------------------------------------------------------------------");
        System.out.printf("| %s | %s | %s | %-16s | %s | %s | %s | %s | %s | %s |\n", "No.", "Donation ID", "Category", "Item Name", "Quantity", "Expire Date", "Expire Status", "Donation Status", "Donor Id", "Date Registered");
        System.out.println("-------------------------------------------------------------------------------------------------------------------------------------------");
        for (DonationInfo donations : donationList) {
            String donationId = donations.getDonationId();
            String category = donations.getCategories();
            String itemName = donations.getDonationName();
            String quantity = donations.getQuantity();
            String expDate = donations.getExpDate();
            if (expDate.equals("00-00-0000")) {
                expDate = "-";
            }
            String expStatus = donations.getExpStatus();
            String donationStatus = donations.getDonationStatus();
            String donorId = donations.getDonorId();
            String dateRegistered = donations.getDateRegistered();
            System.out.printf("| %-3d | %-11s | %-8s | %-16s | %-8s | %-11s | %-13s | %-15s | %-8s | %-15s |\n", no++, donationId, category, itemName, quantity, expDate, expStatus, donationStatus, donorId, dateRegistered);
        }
        System.out.println("-------------------------------------------------------------------------------------------------------------------------------------------");
    }

    public void displayADonation(DonationInfo donation) {
        System.out.println("-------------------------------------------------------------------------------------------------------------------------------------------");
        System.out.println("|                                                    Donation List                                                                        |");
        System.out.println("-------------------------------------------------------------------------------------------------------------------------------------------");
        System.out.printf("| %s | %s | %s | %-16s | %s | %s | %s | %s | %s | %s |\n", "No.", "Donation ID", "Category", "Item Name", "Quantity", "Expire Date", "Expire Status", "Donation Status", "Donor Id", "Date Registered");
        System.out.println("-------------------------------------------------------------------------------------------------------------------------------------------");
        System.out.println(donation);
        System.out.println("-------------------------------------------------------------------------------------------------------------------------------------------");

    }

    public String inputDonationId() {
        System.out.print("\nDonation ID (Please refer to the current Id): ");
        String donationId = scanner.nextLine().trim();
        return donationId;
    }

    public void displayADonor(Donor donor) {
        int count = 1;
        SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy");
        System.out.println("\n\n=====================================================================================================================================================================================================================================================");
        System.out.printf("%-4s %-10s %-25s %-40s %-20s %-30s %-20s %-20s \n", "No.", "Donor ID", "Donor Name", "Company Name", "Contact Number", "Address", "Category", "Registered Date");
        System.out.println("====================================================================================================================================================================================================================================================");
        String formattedDate = (donor.getRegistrationDate() != null) ? dateFormat.format(donor.getRegistrationDate()) : "N/A";
        System.out.printf("%-4d %-10s %-25s %-40s %-20s %-30s %-20s %-20s\n ", count, donor.getDonorID(), donor.getDonorName(), donor.getCompanyName(), donor.getContactNumber(), donor.getAddress(), donor.getCategory(), formattedDate);
        System.out.println("====================================================================================================================================================================================================================================================\n");
    }

    public void displayDonationSummaryReport(int[][] donationsByCategory, String year) {
        int[] cashDonations = donationsByCategory[0];
        int[] itemDonations = donationsByCategory[1];
        int[] foodDonations = donationsByCategory[2];

        System.out.println("\n\n-------------------------------------------------------------------------------");
        System.out.println("-------------------------------------------------------------------------------");
        System.out.printf("|                 Donation Summary Report of year %s                        |\n", year);
        System.out.println("-------------------------------------------------------------------------------");
        System.out.printf("| %s | %-5s | %-5s | %-5s |\n", "Month", "Cash", "Food", "Item");

        String[] monthNames = {"Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"};

        int totalCashDonations = 0;
        int totalItemDonations = 0;
        int totalFoodDonations = 0;

        for (int i = 0; i < 12; i++) {
            System.out.printf("| %-5s | %-5d | %-5d | %-5d |\n",
                    monthNames[i], cashDonations[i], itemDonations[i], foodDonations[i]);

            totalCashDonations += cashDonations[i];
            totalItemDonations += itemDonations[i];
            totalFoodDonations += foodDonations[i];
        }
        System.out.println("-------------------------------------------------------------------------------");
        System.out.println(" Total Cash Donations " + year + ": " + totalCashDonations);
    System.out.println(" Total Item Donations " + year + ": " + totalItemDonations);
    System.out.println(" Total Food Donations in " + year + ": " + totalFoodDonations);
        System.out.println("-------------------------------------------------------------------------------\n\n");
    }

    public void displayDonationChart(int[][] donationsByCategory) {
    int maxCount = 10;
    int increment = 500;
    System.out.println("(Donation Amount)");

    int[] cashDonations = donationsByCategory[0];
    int[] itemDonations = donationsByCategory[1];
    int[] foodDonations = donationsByCategory[2];

    for (int i = maxCount; i > 0; i--) {
        System.out.printf("   %4d|", i * increment);
        for (int j = 0; j < 12; j++) {
            if (cashDonations[j] >= i * increment) {
                System.out.print(" C ");
            } else {
                System.out.print("   ");
            }
            if (itemDonations[j] >= i * increment) {
                System.out.print(" I ");
            } else {
                System.out.print("   ");
            }
            if (foodDonations[j] >= i * increment) {
                System.out.print(" F ");
            } else {
                System.out.print("   ");
            }
        }
        System.out.println();  // New line after each row
    }

    System.out.println("\t  ---------------------------------------------------------------------------------------------------------------  (Month)");
    System.out.print("\t    ");
    for (int j = 0; j < 12; j++) {
        System.out.print("  " + (j + 1) + "    ");
    }
    System.out.println("\n\t\tJan    Feb    Mar    Apr    May    Jun    Jul    Aug    Sep    Oct     Nov     Dec");
}

    public String getGenerateSummaryYear() {
        System.out.print("\nPlease enter a year to generate the donation report: ");
        String year = scanner.nextLine().trim();
        return year;
    }

    public String confirmEditOption() {
        System.out.print("\nAre you sure you want to edit? (Y/N): ");
        String option = scanner.nextLine().trim().toUpperCase();
        return option;
    }

    public String deliveryStatus() {
        System.out.println("\n\n*Donation Status Menu*");
        System.out.println("1. Pending");
        System.out.println("2. Delivered");
        System.out.println("3. Exit");
        System.out.print("\nPlease choose a donation status: ");
        String option = scanner.nextLine().trim();
        return option;
    }

    public String inputCashQuantity() {
        System.out.print("\nQuantity(RM): ");
        String cashQuantity = scanner.nextLine().trim();
        return cashQuantity;
    }

    public String inputQuantity() {
        System.out.print("\nQuantity: ");
        String quantity = scanner.nextLine().trim();
        return quantity;
    }

    public String inputExpDate() {
        System.out.print("\nExpired Date(dd-MM-yyyy): ");
        String donationName = scanner.nextLine().trim();
        return donationName;
    }

    public String inputExpStatus() {
        System.out.print("\nExpire Status (Good/Expired): ");
        String expStatus = scanner.nextLine().trim();
        return expStatus;
    }

    public String getSearchInput() {
        System.out.print("\nEnter any related value: ");
        String value = scanner.nextLine().trim();
        return value;
    }

    public String getContinueOption() {
        System.out.print("\nDo you wish to continue (Y/N): ");
        String option = scanner.nextLine().trim();
        return option.toUpperCase();
    }

    public String getRemoveDonation() {
        System.out.print("\nEnter DonationID that you want to remove: ");
        String donationIdRemove = scanner.nextLine().trim();
        return donationIdRemove.toUpperCase();
    }

    public String getRemoveConfirmation() {
        System.out.print("\nAre you sure you want to remove? (Y/N): ");
        String removeConfirmation = scanner.nextLine().trim();
        return removeConfirmation.toUpperCase();
    }

    public String inputSearchDonationId() {
        System.out.print("\nEnter DonationID that you want to find: ");
        String donationIdFind = scanner.nextLine().trim();
        return donationIdFind.toUpperCase();
    }

    public String getBooleanContinueOption() {
        System.out.print("\nDo you wish to continue amend? (Y/N): ");
        String get = scanner.nextLine().trim();
        return get.toUpperCase();
    }

    public String getDonorId() {
        System.out.print("\nDonor Id: ");
        String donorId = scanner.nextLine().trim();
        return donorId.toUpperCase();
    }
}