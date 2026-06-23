/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package boundary;

import entity.DonationInfo;
import entity.Donor;
import adt.SortedListInterface;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;
import utility.ConsoleScreenCleaner;
import utility.MessageUI;

/**
 *
 * @author User
 */
public class DonorMaintenanceUi {
   Scanner scanner = new Scanner(System.in);
   private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("dd-MM-yyyy");
  
   public int getMainMenuChoice(){
       while (true) {
    System.out.println("\t\t\t\t============================================");
        System.out.println("\t\t\t\t         Welcome to the Charity System        ");
        System.out.println("\t\t\t\t============================================");
        System.out.println("\t\t\t\t1. Donor Subsystem");
        System.out.println("\t\t\t\t2. Donation Subsystem");
        System.out.println("\t\t\t\t3. Exit");
        System.out.println("\t\t\t\t============================================");
        System.out.print("Please choose an option (1-3): ");
    String input = scanner.nextLine().trim(); // Read input as a string
        
        try {
            int choice = Integer.parseInt(input); // Parse the input as an integer
            
            if (choice >= 1 && choice <= 3) {
                return choice; // Valid option
            } else {
                System.out.println("Invalid choice. Please select a number between 1 and 3.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Please enter a valid number.");
        }
    }
}
   
   
   
    public int getMenuChoice() {
    while (true) {
        System.out.println("\t\t\t\t============================================");
        System.out.println("\t\t\t\t         Welcome to the Donor System        ");
        System.out.println("\t\t\t\t============================================");
        System.out.println("\t\t\t\t1. Add a New Donor");
        System.out.println("\t\t\t\t2. Remove Existing Donor");
        System.out.println("\t\t\t\t3. Display All Donor With Donations");
        System.out.println("\t\t\t\t4. Search Donor");
        System.out.println("\t\t\t\t5. Update Donor");
        System.out.println("\t\t\t\t6. Filter Donor");
        System.out.println("\t\t\t\t7. Generate Summary Report");
        System.out.println("\t\t\t\t8. Exit");
        System.out.println("\t\t\t\t============================================");
        System.out.print("Please choose an option (1-8): ");
        
        String input = scanner.nextLine().trim(); // Read input as a string
        
        try {
            int choice = Integer.parseInt(input); // Parse the input as an integer
            
            if (choice >= 1 && choice <= 8) {
                return choice; // Valid option
            } else {
                System.out.println("Invalid choice. Please select a number between 1 and 8.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Please enter a valid number.");
        }
    }
}

     
    public void listAllDonor(SortedListInterface<Donor> donorList) {
    int count = 1;
    System.out.println("=====================================================================================================================================================================================================================================================");
    System.out.printf("%-4s %-10s %-25s %-40s %-20s %-30s %-20s %-20s \n", 
        "No.", "Donor ID", "Donor Name", "Company Name", "Contact Number", "Address", "Category", 
        "Registered Date");
    System.out.println("=====================================================================================================================================================================================================================================================");
    
    for (Donor donor : donorList) {
        String donorID = donor.getDonorID();
        String donorName = donor.getDonorName();
        String companyName = donor.getCompanyName();
        String contactNumber = donor.getContactNumber();
        String address = donor.getAddress();
        String category = donor.getCategory();
        String registrationDate = donor.getRegistrationDate();
  
        System.out.printf("%-4d %-10s %-25s %-40s %-20s %-30s %-20s %-20s\n", count++, donorID, donorName, companyName, contactNumber, address, category, registrationDate);

}
            System.out.println("=====================================================================================================================================================================================================================================================");
    }

     public void summaryReport(SortedListInterface<Donor> donorList,String year){
         int number=0;
         LocalDateTime now = LocalDateTime.now();
         DateTimeFormatter formatter = DateTimeFormatter.ofPattern("EEEE, MMMM dd, yyyy HH:mm:ss");
         String formattedDateTime = now.format(formatter);
         System.out.println("========================================================================================================================================================================================================================================");
         System.out.println("\t\t\t\t\t\t\t\t\t\t\t\t  CHARITY DONATION SYSTEM");
         System.out.println("\t\t\t\t\t\t\t\t\t\t\t\t\tDONOR SUBSYSTEM");
         System.out.println("========================================================================================================================================================================================================================================");
         System.out.println("\t\t\t\t\t\t\t\t\t\t\t\tDONOR MONTHLY ANALYSIS REPORT");
         System.out.println("----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------");
         System.out.println("\t\t\t\t\t\t\t\t\t\t\tGenerated at: " + formattedDateTime);
         System.out.println();
         for (Donor donor : donorList) {
             String donorID=donor.getDonorID();
            String donorName = donor.getDonorName();
            String registeredDate = donor.getRegistrationDate();
            System.out.printf("%-4d %-10s %-20s %-15s \n", number++, donorID, donorName, registeredDate);
        }
        System.out.println();
        System.out.println("Number Of Donor On " + year + " : " + number);
        System.out.println();
     
     
     
     }
     
   
    public void listAllDonorWithDonation(SortedListInterface<Donor> donorList, SortedListInterface<DonationInfo> donationList) {
    int count = 1;
    boolean found=false;
    System.out.println("=====================================================================================================================================================================================================================================================");
    System.out.printf("%-4s %-10s %-25s %-40s %-20s %-30s %-20s %-20s %-20s %-15s %-15s \n",
        "No.", "Donor ID", "Donor Name", "Company Name", "Contact Number", "Address", "Category", "Registered Date", "Donation Name", "Categories", "Quantity");
    System.out.println("=====================================================================================================================================================================================================================================================");
    for (Donor donor : donorList) {
        String donorID = donor.getDonorID();
        String donorName = donor.getDonorName();
        String companyName = donor.getCompanyName();
        String contactNumber = donor.getContactNumber();
        String address = donor.getAddress();
        String category = donor.getCategory();
        String registrationDate = donor.getRegistrationDate();
        
 
        for (DonationInfo donation : donationList) {
            if (donation.getDonorId().trim().equals(donorID.trim())) {
                System.out.printf("%-4d %-10s %-25s %-40s %-20s %-30s %-20s %-20s %-20s %-15s %-10s \n",
                    count++, donorID, donorName, companyName, contactNumber, address, category, registrationDate,
                    donation.getDonationName(), donation.getCategories(), donation.getQuantity());
                found=true;
            }
        }
         if (!found) {
            System.out.println("No donations found for Donor ID: " + donorID); // Debug line
        }
    }
    System.out.println("=====================================================================================================================================================================================================================================================");
}


     
     public void listADonor(){
       System.out.println("=====================================================================================================================================================================================================================================================");
        System.out.printf("%-4s %-10s %-25s %-40s %-20s %-30s %-20s %-20s \n","No.","Donor ID","Donor Name","Company Name", "Contact Number", "Address", "Category","Registered Date");
        System.out.println("===================================================================================================================================================================================================================================================="); 
     }
     
     public int chooseFilterType(){
         ConsoleScreenCleaner.clearScreen();
         while (true) {
        System.out.println("\t\t\t\t============================================");
        System.out.println("\t\t\t\t         Fillter       ");
        System.out.println("\t\t\t\t============================================");
        System.out.println("\t\t\t\t1. Filter By Donor Category");
        System.out.println("\t\t\t\t2. Filter By Registered Date");
        System.out.println("\t\t\t\t3. Back To Menu");
        System.out.println("\t\t\t\t============================================");
        System.out.print("Choose filter type(1-3):");
         int choice = scanner.nextInt();
        scanner.nextLine(); 
          
          switch(choice){
              case 1: 
                 donorCategoryOption();
                 break;
              case 2:
                System.out.print("Enter start date (dd-MM-yyyy): ");
                String startDate = scanner.nextLine();
                System.out.print("Enter end date (dd-MM-yyyy): ");
                String endDate = scanner.nextLine();
                break;
              default:
                  MessageUI.displayInvalidChoiceMessage();
          
          }
    }
        
     }
     
     
     
     public String inputAmendDonor(){
     System.out.print("Enter The Donor ID You Want To Edit:");
     String donorAmendID= scanner.nextLine().trim();
     return donorAmendID;
     }
     
     
    public int amendOption() {
    while (true) {
        System.out.println("\t\t\t\t========== Criteria ==================");
        System.out.println("\t\t\t\t1. Donor Name/Incharged Person");
        System.out.println("\t\t\t\t2. Company Name");
        System.out.println("\t\t\t\t3. Contact Number");
        System.out.println("\t\t\t\t4. Address");
        System.out.println("\t\t\t\t5. Category");
        System.out.println("\t\t\t\t6. Back To Select Option");
        System.out.println("\t\t\t\t======================================");
        System.out.print("Enter Your Option (1-6): ");

        String input = scanner.nextLine().trim(); // Read input as a string

        try {
            int option = Integer.parseInt(input); // Parse the input as an integer

            if (option >= 1 && option <= 6) {
                return option; // Valid option
            } else {
                System.out.println("Invalid option. Please select a number between 1 and 6.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Please enter a valid number.");
        }
    }
}

     
      public int donorCategoryOption() {
    while (true) {
        System.out.println("\t\t\t\t========== Donor Category ==================");
        System.out.println("1. Individual");
        System.out.println("2. Organization");
        System.out.println("3. Back To Select Option");
        System.out.print("Enter your choice: ");
        System.out.println("\t\t\t\t============================================");

        String input = scanner.nextLine().trim(); // Read input as a string

        try {
            int option = Integer.parseInt(input); // Parse the input as an integer

            if (option >= 1 && option <= 3) {
                return option; // Valid option
            } else {
                System.out.println("Invalid option. Please select a number between 1 and 3.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Please enter a valid number.");
        }
    }
}
      
      
    
     public String inputSearchDonor(){
      System.out.print("Enter any criteria to search donor: ");
        String donorName = scanner.nextLine().trim();  // Get the donor name and trim whitespace
        return donorName;
     
     
     }
    
     public char confirmationDelete(String donor){
         char answer=' ';
         while(answer!='Y'&&answer!='N'&&answer!='y'&&answer!='n'){
        System.out.print("Are you sure to delete this donor\t" + "\033[1m" + donor + "\033[0m" + "\t(y/n)?:");
         String input=scanner.nextLine();
         if (input.length() == 1) { // Ensure only a single character is considered
            answer = input.charAt(0);
        } 
         }
       return answer;
     }
     
      public  void displayChart(int[] summaryOfDonorInEachMonth) {
        int maxCount = 10;
        System.out.println("(Number Of Event)");//print head label
        
        for (int i = 0; i < maxCount; i++) {
            System.out.printf("\t%2d|",-(i*2-20));
            for (int j = 0; j < summaryOfDonorInEachMonth.length; j++) {
                // Print a bar ('*') if the count is greater than the current row number
                if ((summaryOfDonorInEachMonth[j]/2) >= maxCount - i) {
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

      
  
    public String inputDonorName() {      
        System.out.print("Donor Name:");
        String donorName=scanner.nextLine();
        return donorName; 
     }
    public String inputCompanyName() {      
        System.out.print("Company Name (If Individual,Put (-)):");
        String companyName=scanner.nextLine();
        return companyName; 
     }
    public String inputDonorContactNo() {
        System.out.print("Contact No:");
        String contactNo = scanner.nextLine();
        return contactNo;

    }
    public  String inputDonorAddress() {
        System.out.print("Address:");
        String address = scanner.nextLine();
        return address;
    }

    public  String inputDonorCategory() {
        System.out.print("Category (Individual/Organisation): ");
        String category = scanner.nextLine().trim();
        return category;
        }
    public String inputDonation(){
        System.out.print("Donation(Cash/Food/Items):");
        String donation = scanner.nextLine();
        return donation;
    }
    
    public String inputRemoved(){
     System.out.print("Enter the Donor ID to remove:");
     String donorID = scanner.nextLine().trim();
        return donorID;
    
    }
    
     public String DisplayRegistrationDate() {
        LocalDate currentDate = LocalDate.now();
        String formattedDate = currentDate.format(DATE_FORMATTER);
        System.out.println("Your Registration Date: " + formattedDate);
        return formattedDate;
    }
    public String inputDonationDetails(){
     System.out.print("Donation Details:");
     String donationDetails = scanner.nextLine().trim();
        return donationDetails;
    
    }
    public String compareCorrect(){
        
    System.out.println("Comparing with: ");  // Print nameInList for debugging
    String nameInList=scanner.nextLine().trim();
    return nameInList;
    }




}
