/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package control;

import boundary.DonorMaintenanceUi;
import Dao.DonationInitializer;
import Dao.DonorInitializer;
import entity.Donor;
import entity.DonationInfo;
import adt.SortedDoublyLinkedList;
import adt.SortedListInterface;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.Scanner;
import utility.MessageUI;

/**
 *
 * @author Barry
 */
public class AddDonor {

    Scanner scanner = new Scanner(System.in);
    SortedListInterface<Donor> donors = new SortedDoublyLinkedList<>();
    SortedListInterface<DonationInfo> donations = new SortedDoublyLinkedList<>();
    DonorMaintenanceUi donorUi = new DonorMaintenanceUi();
    SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy");
    boolean found;

    public void runAddDonor() {
        int choice = 0;
        do {
            choice = donorUi.getMenuChoice();
            switch (choice) {
                case 1:
                    donorUi.listAllDonor(donors);
                    addDonor();
                    break;
                case 2:
                    donorUi.listAllDonor(donors);
                    removeDonor();
                    break;
                case 3:
                    donorUi.listAllDonorWithDonation(donors, donations);
                    break;
                case 4:
                    donorUi.listAllDonor(donors);
                    searchDonor(donorUi.inputSearchDonor());
                    break;
                case 5:
                    modifyDonor();
                    break;
                case 6:
                    filterDonor(donorUi.chooseFilterType());
                    break;
                case 7:
                    summaryReport(scanner);
                    break;
                case 8:
                    MessageUI.displayExitMessage();
                    break;
                default:
                    MessageUI.displayInvalidChoiceMessage();
                    break;
            }
        } while (choice >= 1 && choice < 8);
    }

    public void addDonor() {
        int donorID = 0;
        String donorName = "";
        String companyName = "";
        String contactNo = "";
        String address = "";
        String category = "";
        String registrationDate = "";

        // Validate and get donor category
        while (!category.equalsIgnoreCase("Individual")
                && !category.equalsIgnoreCase("Organization")) {
            category = donorUi.inputDonorCategory();
            if (!category.equalsIgnoreCase("Individual")
                    && !category.equalsIgnoreCase("Organization")) {
                MessageUI.displayEmptyError();
            }
        }

        // Validate and get donor name
        while (donorName.isEmpty()) {
            donorName = donorUi.inputDonorName();
            if (donorName.isEmpty()) {
                MessageUI.displayEmptyError();
            }
        }

        // Validate and get company name
        while (companyName.isEmpty()) {
            companyName = donorUi.inputCompanyName();
            if (companyName.isEmpty()) {
                MessageUI.displayEmptyError();
            }
        }

        // Validate and get contact number
        while (!contactNo.matches("\\d{10,15}")) {
            contactNo = donorUi.inputDonorContactNo();
            if (!contactNo.matches("\\d{10,15}")) {
                System.out.println("Error: Contact Number MUST be between 10 and 15 digits.");
            }
        }

        // Validate and get address
        while (address.isEmpty()) {
            address = donorUi.inputDonorAddress();
            if (address.isEmpty()) {
                MessageUI.displayEmptyError();
            }
        }

        // Get the current date and format it as a String
        SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy");
        registrationDate = dateFormat.format(new Date());

        donorID++;
        String convertToString = String.format("D004%d", donorID);
        System.out.printf("Your Donor ID: %s\n\n", convertToString);

        Donor newDonor = new Donor(convertToString, donorName, companyName, contactNo, address, category, registrationDate);
        donors.add(newDonor);

        System.out.println("\n");
        MessageUI.displayAddedSuccessfulMessage();
    }

    public void removeDonor() {
        String donorIDToRemove;
        boolean donorRemoved = false;
        while (!donorRemoved) {
            donorIDToRemove = donorUi.inputRemoved();
            for (Donor donor : donors) {
                String id = donor.getDonorID();
                if (id.equalsIgnoreCase(donorIDToRemove)) {
                    donorUi.confirmationDelete(donor.getDonorName());
                    donors.remove(donor);  // Remove the matching donor string
                    donorRemoved = true;
                    MessageUI.displayRemovedSuccessfulMessage();

                    break;
                }
            }

            if (!donorRemoved) {
                System.out.println("Invalid Donor ID.Re-enter again.");
            }
        }
        System.out.println("Donor List After Remove:");
        donorUi.listAllDonor(donors);
    }

    public void modifyDonor() {
        boolean continueEditing = true;

        while (continueEditing) {
            donorUi.listAllDonor(donors);
            String donorAmendID = donorUi.inputAmendDonor();
            int option = donorUi.amendOption();
            Donor oldDonor = findDonorById(donorAmendID);

            if (oldDonor == null) {
                System.out.println("Donor not found.");
            } else {
                Donor newDonor = createNewDonorBasedOnOption(oldDonor, option);
                if (newDonor != null) {
                    // Ensure oldDonor and newDonor are instances of Donor
                    boolean success = donors.amend(oldDonor, newDonor);

                    if (success) {
                        System.out.println("\n\nDonor details updated successfully.");
                        donorUi.listADonor();
                        System.out.println(newDonor);
                    } else {
                        System.out.println("\n\nFailed to update donor details.");
                    }
                } else {
                    System.out.println("\n\nNo changes were made.");
                }
            }

            System.out.print("\nDo you want to continue editing another donor? (y or enter any key):");
            char answer = scanner.next().trim().toLowerCase().charAt(0);

            if (answer != 'y' && answer != 'Y') {
                continueEditing = false; // Exit the loop
            }

            scanner.nextLine();
        }
        runAddDonor();
    }

    public Donor findDonorById(String donorAmendID) {
        for (Donor donor : donors) {
            if (donor.getDonorID().equals(donorAmendID)) {
                return donor;
            }
        }
        return null;
    }

    public Donor createNewDonorBasedOnOption(Donor oldDonor, int option) {
        String newName, newCompanyName, newContactNumber, newAddress;
        String newCategory = "";

        boolean validOption = false;

        while (!validOption) {
            switch (option) {
                case 1:
                    System.out.printf("Old Donor Name: %s \n", oldDonor.getDonorName());
                    System.out.print("Enter new Donor Name/Incharged Person: ");
                    newName = scanner.nextLine().trim();
                    validOption = true;
                    return new Donor(oldDonor.getDonorID(), newName, oldDonor.getCompanyName(),
                            oldDonor.getContactNumber(), oldDonor.getAddress(),
                            oldDonor.getCategory(), oldDonor.getRegistrationDate()
                    );

                case 2:
                    System.out.printf("Old Company Name: %s\n", oldDonor.getCompanyName());
                    System.out.print("Enter new Company Name: ");
                    newCompanyName = scanner.nextLine().trim();
                    validOption = true;
                    return new Donor(oldDonor.getDonorID(), oldDonor.getDonorName(), newCompanyName,
                            oldDonor.getContactNumber(), oldDonor.getAddress(),
                            oldDonor.getCategory(), oldDonor.getRegistrationDate()
                    );

                case 3:
                    System.out.printf("Old Contact Number: %s\n", oldDonor.getContactNumber());
                    System.out.print("Enter new Contact Number: ");
                    newContactNumber = scanner.nextLine().trim();
                    validOption = true;
                    return new Donor(oldDonor.getDonorID(), oldDonor.getDonorName(), oldDonor.getCompanyName(),
                            newContactNumber, oldDonor.getAddress(),
                            oldDonor.getCategory(), oldDonor.getRegistrationDate()
                    );

                case 4:
                    System.out.printf("Old Address: %s\n", oldDonor.getAddress());
                    System.out.print("Enter new Address: ");
                    newAddress = scanner.nextLine().trim();
                    validOption = true;
                    return new Donor(oldDonor.getDonorID(), oldDonor.getDonorName(), oldDonor.getCompanyName(),
                            oldDonor.getContactNumber(), newAddress,
                            oldDonor.getCategory(), oldDonor.getRegistrationDate()
                    );

                case 5:
                    System.out.printf("Old Category: %s\n", oldDonor.getCategory());
                    boolean validSelection = false;
                    while (!validSelection) {
                        int answer = donorUi.donorCategoryOption(); // Prompt user for category choice

                        switch (answer) {
                            case 1:
                                newCategory = "Individual";
                                validSelection = true;
                                break;
                            case 2:
                                newCategory = "Organization";
                                validSelection = true;
                                break;
                            case 3:
                                MessageUI.displayExitMessage();
                                donorUi.amendOption();
                                return null;
                            default:
                                MessageUI.displayInvalidChoiceMessage();
                        }

                        if (oldDonor.getCategory().equals(newCategory)) {
                            System.out.println("Same Category. Please select again.");
                            validSelection = false; // Continue loop to prompt again
                        }
                    }

                    validOption = true;
                    return new Donor(oldDonor.getDonorID(), oldDonor.getDonorName(), oldDonor.getCompanyName(),
                            oldDonor.getContactNumber(), oldDonor.getAddress(),
                            newCategory, oldDonor.getRegistrationDate()
                    );

                case 6:
                    runAddDonor();
                    return null; // Placeholder return statement

                default:
                    modifyDonor();

                    break;
            }
        }

        return null; // In case the loop exits without a valid option
    }

    public void filterDonor(int input) {

    }

    public void searchDonor(String input) {
        SortedListInterface<Donor> foundDonors = donors.search(new Donor(input, input, input, input, input, input, input));

        if (!foundDonors.isEmpty()) {
            donorUi.listAllDonor(foundDonors);
        } else {
            System.out.println("No Value Found In The Donor List.");
        }
    }

    public void summaryReport(Scanner scanner) {
        SortedListInterface<Donor> donorInfoForSummary = new SortedDoublyLinkedList<>();
        String inputYear;
        int[] countNumberOfMonth = new int[12];
        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");

        while (true) {
            System.out.print("Enter The Year You Want: ");
            inputYear = scanner.next();

            if (checkIsValid4DigitNumber(inputYear)) {
                break;  // Exit loop if input is valid
            } else {
                System.out.println("Invalid input! Please enter a 4-digit number as year.");
            }
        }

        for (Donor donor : donors) {
            String checkRegisteredDate = donor.getRegistrationDate();

            try {
                LocalDate date = LocalDate.parse(checkRegisteredDate, dateFormatter);
                int year = date.getYear();
                int month = date.getMonthValue();

                if (year == Integer.parseInt(inputYear)) {
                    donorInfoForSummary.add(donor);
                    countNumberOfMonth[month - 1]++;
                }
            } catch (Exception e) {
                System.out.println("Error parsing date for donor ID: " + donor.getDonorID());
                // Handle date parsing errors (if any)
            }
        }

        for (int num : countNumberOfMonth) {
            System.out.println(num);
        }

        donorUi.summaryReport(donorInfoForSummary, inputYear);
        donorUi.displayChart(countNumberOfMonth);
    }

    private static boolean checkIsValid4DigitNumber(String input) {
        return input.length() == 4 && input.chars().allMatch(Character::isDigit);
    }

    public void runDonor(SortedListInterface<Donor> donors, SortedListInterface<DonationInfo> donations) {
        this.donors = DonorInitializer.getInstance().getDonorList();
        this.donations = DonationInitializer.getInstance().getDonationList();
        AddDonor addDonor = new AddDonor();
        runAddDonor();

    }

}
