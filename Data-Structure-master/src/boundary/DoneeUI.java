/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package boundary;

import java.util.Scanner;
import adt.SortedListInterface;
import entity.Donee;
import entity.DistributionLine;
import entity.DonationDistribution;

/**
 *
 * @author Tay Tem Hoe
 */
public class DoneeUI {
    
    Scanner sc = new Scanner(System.in);
    
    //Donee Main Menu
    public int DoneeMainMenu(){
            int DEOptions;
            System.out.println("                <<====================================>> ");
            System.out.println("                ||                Donee               ||");
            System.out.println("                <<====================================>> ");
            System.out.println("                | 1. Add new Donee                     |");
            System.out.println("                | 2. Delete Donee                      |");
            System.out.println("                | 3. Update Donee Details              |");
            System.out.println("                | 4. Search Donee Details              |");
            System.out.println("                | 5. List Donee Details with Donations |");
            System.out.println("                | 6. Filter Donee with Criteria        |");
            System.out.println("                | 7. Generate Report                   |");
            System.out.println("                | 8. Exit                              |");
            System.out.println("                ========================================");
            try {
                    System.out.print("              Enter (1 - 8): ");
                    DEOptions = sc.nextInt();
            } catch (Exception e) {
                    System.out.println("      Alphabets Are Not Acceptable...Please input an Integer\n");
                    sc.nextLine(); // Consume the invalid input to avoid an infinite loop
                    DEOptions = 0;
            }
            
            return DEOptions;
    }
    
    //add fucntion UI
    public void addDoneeUI(){
        System.out.println("\n\n                       >>Donee<< ");
        System.out.println("                >>===================<< ");
        System.out.println("                ||     ADD Module    ||");
        System.out.println("                >>===================<< ");
    }
    
    //remove function UI
    public void removeDoneeUI(){
        System.out.println("\n\n                          >>Donee<< ");
        System.out.println("                >>========================<< ");
        System.out.println("                ||      REMOVE Module     ||");
        System.out.println("                >>========================<< ");
    }
    
    //update function UI
    public void updateDoneeUI(){
            System.out.println("\n\n                              >>Donee<< ");
            System.out.println("                >>==================================<< ");
            System.out.println("                ||          Update Module           ||");
            System.out.println("                >>==================================<< ");
    }
    
    //update options UI
    public void updateDoneeSelectUI(String doneeID){
        System.out.println("\n                >>Update "+ doneeID +"<<");
        System.out.println("                >>====================================<< ");
        System.out.println("                ||    1. Edit Name                    ||");
        System.out.println("                ||    2. Edit Contact No              ||");
        System.out.println("                ||    3. Edit Address                 ||");
        System.out.println("                ||    4. Edit Postcode                ||");
        System.out.println("                ||    5. Edit Category                 ||");
        System.out.println("                ||    6. Confirm Edit                 ||");
        System.out.println("                >>====================================<< ");
    }
    
    //Searcj function UI
    public void searchDoneeUI(){
            //Give user 4 ways to seacrh the donee
            System.out.println("                               >>Donee<< ");
            System.out.println("                >>====================================<< ");
            System.out.println("                ||            Search Module           ||");
            System.out.println("                >>====================================<< ");
            System.out.println("                ||    1. Search ID                    ||");
            System.out.println("                ||    2. Search Name                  ||");
            System.out.println("                ||    3. Back Donee Main Menu         ||");
            System.out.println("                >>====================================<< ");
            
    }
    
    //List Donee with All Donations UI
    public void listDoneeDonationsUI(){
            //Give user 4 ways to seacrh the donee
            System.out.println("\n                               >>Donee<< ");
            System.out.println("                >>====================================<< ");
            System.out.println("                ||    List Donee with all donations   ||");
            System.out.println("                >>====================================<< "); 
    }
    
    //Filter Donee with Criteria UI
    public void filterDoneeUI(){
            //Give user 4 ways to seacrh the donee
            System.out.println("\n                               >>Donee<< ");
            System.out.println("                >>====================================<< ");
            System.out.println("                ||              Filter Donee          ||");
            System.out.println("                >>====================================<< ");
            System.out.println("                ||    1. Filter First Character       ||");
            System.out.println("                ||    2. Filter Category              ||");
            System.out.println("                ||    3. Filter Postcode              ||");
            System.out.println("                ||    4. Back Donee Main Menu         ||");
            System.out.println("                >>====================================<< ");
            
    }
    
    //Donee Summary Report UI 1
    public void doneesReportUI(double oPercent,double iPercent,double fPercent,
                                String todayDate,double oCategPercent, 
                                double iCategPercent,double fCategPercent){
            //Give user 4 ways to seacrh the donee
            System.out.println("\n                                   >>Donee<< ");
            System.out.println(">>==================================================================================<< ");
            System.out.println("||                            Donee Summary Report                                  ||");
            System.out.println("||                           ----------------------                                 ||");
            System.out.printf("||                    Generated at : %s                     ||\n",todayDate);
            System.out.println(">>==================================================================================<<"); 
            System.out.println("||                       Donee Each Category Percantage(%)                          ||"); 
            System.out.println("||                     ------------------------------------                         ||");
            System.out.printf("||                           Organization: %.2f %%                                  ||\n",oPercent);
            System.out.printf("||                           Individu    : %.2f %%                                  ||\n",iPercent);
            System.out.printf("||                           Family      : %.2f %%                                  ||\n",fPercent);
            System.out.println(">>==================================================================================<<"); 
            System.out.println("\n        <<Percentage(%) Distribution of Donations by Category>>\n");
            System.out.println("  Category ^  ");
            System.out.println("         O | " + createChart(oCategPercent));
            System.out.println("         I | " + createChart(iCategPercent));
            System.out.println("         F | " + createChart(fCategPercent));
            System.out.println("           -------------------------------------------->Percentage(%)");
    }
    
    //Donee Summary Report UI 2
    public void doneesReport2(){
            System.out.println("\n>>==================================================================================<<"); 
            System.out.println("\n           <<Total Record of Donations for Each Donee>>\n");
            System.out.println(" Donee ID ^  ");   
    }
    
    //Donee Summary Report UI 2
    public void report2Component(String doneeID, String starLine){
        System.out.println( "   "+ doneeID + "  | " + starLine);
        
    }
    //Donee Summary Report UI 2
    public void report2End(){
        System.out.println("           ----------------------------------------------------------------------------------------------->NumOfRecord");
    }
    //Donee Summary Report End UI
    public void reportEnd(){
            System.out.println("\n>>==================================================================================<< ");
            System.out.println("||                            Donee Summary Report End                              ||");
            System.out.println(">>==================================================================================<<");
    }
    
    //Create Cahrt Summary Report 1
    public String createChart(double percentage) {
        int numOfStars = (int) (percentage / 2); // Assuming each '*' represents 2%
        StringBuilder chart = new StringBuilder();
        for (int i = 0; i < numOfStars; i++) {
            chart.append('*');
        }
        return chart.toString() + " (" + String.format("%.2f", percentage) + "%)";
    }
    
    //Show the Highest and Lowest of donations distributions in each category
    public void higherLowerCategPercent(String highestCategory, String lowestCategory, double highestPercentage,double lowestPercentage) {
        // Display the results
        System.out.printf("\nCategory with the highest donation percentage: %s (%.2f%%)\n",highestCategory,highestPercentage);
        System.out.printf("Category with the lowest donation percentage: %s (%.2f%%)\n",lowestCategory,lowestPercentage);
    }
    
    //Show the Donee have Highest number of donations donee 
    public void highestRecord(Donee donee) {
        // Display the results
        System.out.printf("\n The Donee for highest number of donation record: %s (%d)\n",donee.getDoneeId(),donee.getDonationRecord());
    }
    
    //Show the Donee have the lowest Highest number
    public void lowestRecord(Donee donee) {
        // Display the results
        System.out.printf(" The Donee for lowest number of donation record: %s (%d)\n",donee.getDoneeId(),donee.getDonationRecord());
    }
    
    public String enterDoneeID(){
            System.out.printf("\n>>==^^==^^==^^==^^==^^=<<Donee ID>>=^^==*^^==^^==^^==^^==<<\n");
            System.out.print("                Enter Donee ID(E.g.DE001): ");
            String doneeID = sc.nextLine();
            return doneeID;
    }
    
    //enter Donee NAme
    public String enterDoneeName(){
        System.out.println(">>==^^==^^==^^==^^==^^=<<Donee Name>>=^^==*^^==^^==^^==^^==<<\n");
        System.out.print("          Enter donee name (Only Letter and Space): ");
        String doneeName = sc.nextLine();
        return doneeName;
    }
    
    //Clear the sc.nextLine
    public void clearScLine(){
        if (sc.hasNextLine()) {
            sc.nextLine();
        }
    }
    
    //Enter contact No
    public String enterDoneeContacNo(){
        System.out.println("\n>>==^^==^^==^^==^^==^^=<<Donee Contact No>>=^^==*^^==^^==^^==^^==<<\n");
        System.out.print("          Enter donee contact number(XXX/XX)-XXXXXXXX(Max 11 num): ");
        String contactNo = sc.nextLine();
        
        return contactNo;
    }
    //enter donee address
    public String enterDoneeAddress(){
        System.out.println("\n>>==^^==^^==^^==^^==^^=<<Donee Address>>=^^==*^^==^^==^^==^^==<<\n");
        System.out.print("          Enter donee address: ");
        String address = sc.nextLine();
        
        return address;
    }
    //enter Donee postcode
    public String enterDoneePostcode(){
        System.out.println("\n>>==^^==^^==^^==^^==^^=<<Donee Postcode>>=^^==*^^==^^==^^==^^==<<\n");
        System.out.print("          Enter donee postcode(xxxxx): ");
        String postcode = sc.nextLine();
        
        return postcode;
    }
    //donee category list
    public void categoryList(){
        System.out.println("                <<=======================>>");
        System.out.println("                |     O - Organization    |");
        System.out.println("                |     I - Individu        |");
        System.out.println("                |     F - Family          |");
        System.out.println("                <<=======================>>");
    }
    //enter donee category
    public char enterDoneeCategory(){
        System.out.printf("\n>>==^^==^^==^^==^^==^^=<<Donee Catgory>>=^^==*^^==^^==^^==^^==<<\n");
        System.out.print("          Choose donee catgory (O, I or F): ");
        char doneeCategory = sc.next().toUpperCase().charAt(0);

        return doneeCategory;
    }
    //enter the first Character
    public String enterDoneeFirstChar(){
        System.out.print("\n                Enter donee Name FIrst Character(Eg.A): ");
        String firstChar = sc.next().toUpperCase();
        
        return firstChar;
    }
    //confirm add new donee 
    public char confirmAddDonee(){
        System.out.print("\n                Do you confirm want to add new donee (Y-Yes , N-NO):");
        char confirmAdd = sc.next().toUpperCase().charAt(0);
        
        return confirmAdd;
    }
    //confirm remove donee
    public char confirmRemoveDonee(String doneeID){
        System.out.printf("                Do you confirm want to delete %S record (Y-Yes , N-NO):",doneeID);
        char confirmRemove = sc.next().toUpperCase().charAt(0);
        
        return confirmRemove;
    }
    //ask for continue a new search or not when record not found 
    public char askForContinue(){
        System.out.println("\n                Donee ID not exist please enter again");
        System.out.print("                Do you want to continue (Y-Yes or N-ON):");
        char tryAgain = sc.next().toUpperCase().charAt(0);
        
        return tryAgain;
    }
    //ask yo continue the search with same ways
    public char askContinueSearch(){
        System.out.print("                Do you want to continue search (Y-Yes or N-ON):");
        char continueSearch = sc.next().toUpperCase().charAt(0);
        
        return continueSearch;
    }
    //ask to do user need to edit other donee
    public char askContinueEdit(){
        System.out.print("                Do you want to continue edit other (Y-Yes or N-ON):");
        char continueSearch = sc.next().toUpperCase().charAt(0);
        
        return continueSearch;
    }
    //ask to confirm user want to edit the donee that found out 
    public char askConfirmEdit(){
        System.out.print("                Do you want to edit this Donee (Y-Yes or N-ON):");
        char sureEdit = sc.next().toUpperCase().charAt(0);
        return sureEdit;
    }
    //display a donee
    public void displayDonee(Donee donee){
        System.out.println("\n\n                                        <<Donee>>");
        System.out.println("<<================================================================================================>>");
        System.out.printf("|%-6s| %-25s| %-16s| %-35s| %-8s|\n","ID","Donee Name","Contact No", "Address","Category");
        System.out.println("<<================================================================================================>>");
        System.out.println(donee);
        System.out.println("<<================================================================================================>>");
    }
    //display doneees
    public void displayDonees(SortedListInterface<Donee> donees){
        System.out.println("\n\n                                        <<Donee>>");
        System.out.println("<<================================================================================================>>");
        System.out.printf("|%-6s| %-25s| %-16s| %-35s| %-8s|\n","ID","Donee Name","Contact No", "Address","Category");
        System.out.println("<<================================================================================================>>");
        System.out.println(donees);
        System.out.println("<<================================================================================================>>");
    }
    //Display donee with all donations 1
    public void displayAllDonation1(Donee donee){
        System.out.println("\n\n                                        <<Donee>>");
        System.out.println("<<================================================================================================>>");
        System.out.printf("|%-6s| %-25s| %-16s| %-35s| %-8s|\n","ID","Donee Name","Contact No", "Address","Category");
        System.out.println(donee);
        System.out.println("<<================================================================================================>>");
        System.out.println("             ||                       [Donations]                         ||");
        System.out.println("             <<===========================================================>>");
        System.out.printf("             || %-10s | %-10s| %-20s| %-10s ||\n", "Distrib ID", "Category", "Item Name", "Quantity");
        System.out.println("             <<===========================================================>>");
    }
    //Display donee with all donations 2
    public void displayAllDonation2(DonationDistribution donationDistribution, DistributionLine disLine){
        System.out.printf("             || %-11s| %-10s| %-20s| %-10s ||\n",donationDistribution.getDistributionID(),
                                                                                  donationDistribution.getDistributeCategory(),
                                                                                  donationDistribution.getDistributionItemName(),
                                                                                  disLine.getQuantityOrAmount());
        
    }
    //Display donee with all donations 3
    public void displayAllDonation3(){
        System.out.println("             <<===========================================================>>");
    }

    //update UI End
    public void doneeUpdateEnd(){
        System.out.println("\n\n>>==^^==^^==^^==^^==^^=<<End Update>>=^^==*^^==^^==^^==^^==<<\n\n");
    }
    // update cancel
    public void editCancel(){
        System.out.println("\n>>==^^==^^==^^==^^==^^=<<Edit Cancel>>=^^==*^^==^^==^^==^^==<<\n");
    }
    
    //Choose want update what
    public int updateType(){
        int chooseEdit;
        try {
            System.out.print("                Enter (1 - 6): ");
            chooseEdit = sc.nextInt();
        } catch (Exception e) {
            System.out.println("      Alphabets Are Not Acceptable...Please input an Integer\n");
            sc.nextLine(); // Consume the invalid input to avoid an infinite loop
            chooseEdit = 0;
        }
        return chooseEdit;
    }
    
    //enter search type
    public int typeSearch(){
        int wayToSearch;
        try{
            System.out.print("                Enter (1 to 2, 3 Back Main Menu): ");
            wayToSearch = sc.nextInt();
        } catch (Exception e) {
            System.out.println("      Alphabets Are Not Acceptable...Please input an Integer\n");
            sc.nextLine(); // Consume the invalid input to avoid an infinite loop
            wayToSearch = 0;
        }
        return wayToSearch;
    }
    //donee Search End UI
    public void doneeSearchEnd(){
        System.out.println("\n>>==^^==^^==^^==^^==^^=<<End Search>>=^^==*^^==^^==^^==^^==<<\n");
    }
    
    //end filter type
    public int typeFilter(){
        int wayToSearch;
        try{
            System.out.print("                Enter (1 to 4): ");
            wayToSearch = sc.nextInt();
        } catch (Exception e) {
            System.out.println("      Alphabets Are Not Acceptable...Please input an Integer\n");
            sc.nextLine(); // Consume the invalid input to avoid an infinite loop
            wayToSearch = 0;
        }
        return wayToSearch;
    }
    
    public void doneeFilterEnd(){
        System.out.println("\n>>==^^==^^==^^==^^==^^=<<End Filter>>=^^==*^^==^^==^^==^^==<<\n");
    }
    
    public void doneeEnd(){
        System.out.println("\n>>==^^==^^==^^==^^==^^=<<End Donee>>=^^==*^^==^^==^^==^^==<<\n");
    }
}