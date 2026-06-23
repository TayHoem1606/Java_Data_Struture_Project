/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package control;

import boundary.DoneeUI;
import adt.SortedDoublyLinkedList;
import adt.SortedListInterface;
import entity.Donee;
import entity.DistributionLine;
import entity.DonationDistribution;
import utility.ConsoleScreenCleaner;
import utility.MessageUIDE;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 *
 * @author Tay Tem Hoe
 */
public class DoneeSystem {
    private DoneeUI doneeUI = new DoneeUI();
    private MessageUIDE messageUI = new MessageUIDE();
    
    public void runDoneeSystem(
            DoneeSystem doneeSystem,
            SortedListInterface<Donee> donees,
            SortedListInterface<DonationDistribution> donationDistributes
    ){
        int DEOptions;
        doneeSystem.setRecordEachDonee(donees, donationDistributes);
        doneeUI.displayDonees(donees);
        do {
            DEOptions = doneeUI.DoneeMainMenu();
            switch (DEOptions) {
                case 1 : //Add New Donee
                {
                    ConsoleScreenCleaner.clearScreen();
                    boolean doneeReturn = doneeSystem.addNewDonee(donees, doneeSystem);
                    messageUI.doneeAddMessage(doneeReturn);
                    doneeUI.displayDonees(donees);
                    DEOptions = 0;
                }
                break;
                case 2 ://remove module
                {
                    ConsoleScreenCleaner.clearScreen();
                    boolean doneeReturn = doneeSystem.removeDonee(donees,doneeSystem);
                    messageUI.doneeRemoveMessage(doneeReturn);
                    doneeUI.displayDonees(donees);
                    DEOptions = 0;
                }
                break;
                case 3 ://Update donee module
                {
                    ConsoleScreenCleaner.clearScreen();
                    doneeSystem.updateDonee(donees,doneeSystem);
                    doneeUI.doneeUpdateEnd();
                    doneeUI.displayDonees(donees);
                    DEOptions = 0;
                }
                    break;
                case 4 : //search module
                {
                    ConsoleScreenCleaner.clearScreen();
                    doneeSystem.searchDonee(donees,doneeSystem);
                    DEOptions = 0;
                }
                    break;
                case 5: //list donee with all donations
                {
                    ConsoleScreenCleaner.clearScreen();
                    doneeSystem.listDoneewithAllDonations(
                            donees,
                            donationDistributes,
                            doneeSystem);
                    DEOptions = 0;
                }
                break;
                case 6: //Donee Filter
                {
                    ConsoleScreenCleaner.clearScreen();
                    doneeSystem.filterDonee(donees, doneeSystem);
                    DEOptions = 0;
                }
                    break;
                case 7://Donee Summary Report
                {
                    ConsoleScreenCleaner.clearScreen();
                    doneeSystem.createDoneeReport(
                            donees,
                            donationDistributes,
                            doneeSystem);
                    DEOptions = 0;
                }
                    break;
                case 8: //Donee End
                {    doneeUI.doneeEnd();
                    ConsoleScreenCleaner.clearScreen();
                }
                    break;
                default ://Display when 
                    messageUI.doneeWrongChoose();
                    break;
            }
        }while (DEOptions == 0);
        
    }
    
    //Add Donee Main Function
    public boolean addNewDonee(SortedListInterface<Donee> donees,DoneeSystem doneeSystem){
        Donee donee = new Donee();
        String newDoneeId; String name; String contactNo;
        String address; String postcode;
        char doneeCategory; char confirmAdd;
        boolean nameCorrect; boolean contactNoCorrect; boolean correctPostCode;
        boolean valid; boolean xCateg;
        
        doneeUI.addDoneeUI();
        do {
            doneeUI.clearScLine();
            name = doneeUI.enterDoneeName();
            nameCorrect = doneeSystem.getValidName(name);   
        } while (!nameCorrect); // Enter Donee Name and Check valid format
        
        do {
            contactNo = doneeUI.enterDoneeContacNo();
            contactNoCorrect = doneeSystem.getValidPhoneNumber(contactNo);
            //check phone of offiece number format
            
            valid = doneeSystem.findDoneeContactNo(donees, contactNo); 
            //find do the contact number already exist?
        } while (!contactNoCorrect || valid); //Enter contactNO and check format and exist or not
     
        do{
            address = doneeUI.enterDoneeAddress();
            if(address.isBlank())
                messageUI.noEmptyValue();
        }while(address.isBlank());//Enter address and check empty
        
        //Enter Postcode and check format
        do{
            postcode = doneeUI.enterDoneePostcode();
            correctPostCode = doneeSystem.getValidPostcode(postcode);
        }while(!correctPostCode); 
        
        //Let user choose catgory
        doneeUI.categoryList();
        do{
            doneeCategory = doneeUI.enterDoneeCategory();
            
            switch(doneeCategory){
                case 'O' : xCateg = false;break;
                case 'I' : xCateg = false;break;
                case 'F' : xCateg = false;break;
                default: { 
                    messageUI.wrongCategory();
                    xCateg = true;
                }
                break;
            }
        }while(xCateg);
        
        // ask confirm?
        do{
            confirmAdd = doneeUI.confirmAddDonee();
                if(confirmAdd != 'Y' && confirmAdd != 'N'){
                    messageUI.errorConfirm();
                }
        }while(confirmAdd != 'Y' && confirmAdd != 'N');
        
        if(confirmAdd == 'Y'){
            newDoneeId = donee.generateNextDoneeId(donees);
            donees.add(new Donee(newDoneeId, name, contactNo,address,postcode,doneeCategory));
            doneeUI.displayDonee(new Donee(newDoneeId, 
                    name, contactNo,address,postcode,doneeCategory));
            return true; //after return true show new Donee success add
        }
        else
            return false;//after return false show new Donee cancel add
        
    }
    
    
    //remove Donee method
    public boolean removeDonee(SortedListInterface<Donee> donees,DoneeSystem doneesystem){
        String doneeID;
        char againSearch; char confirmRemove;
        boolean validID; 
        Donee doneeRemove = new Donee();
     
        doneeUI.removeDoneeUI();
        do{
            doneeUI.clearScLine();
            do{
                    doneeID = doneeUI.enterDoneeID();
                    validID = doneesystem.isValidDoneeID(doneeID);
            }while(!validID);//Check ID valid format
            
            doneeRemove = doneesystem.findDoneeId(donees,doneeID);//Find the donee that want to remove
            if(doneeRemove == null){
                do{
                        againSearch = doneeUI.askForContinue();
                        if(againSearch != 'Y' && againSearch != 'N'){
                                System.out.println("\n                Please enter Y or N only");
                        }
                }while(againSearch != 'Y' && againSearch != 'N');
                
                if(againSearch != 'Y')
                    return false;//if(againSearch != 'Y')
                    
            }//if(doneeRemove == null)
        }while(doneeRemove == null);
       
        doneeUI.displayDonee(doneeRemove);
            do{
                confirmRemove = doneeUI.confirmRemoveDonee(doneeRemove.getDoneeId());
                if(confirmRemove != 'Y' && confirmRemove != 'N'){
                            messageUI.errorConfirm();
               }
            }while(confirmRemove != 'Y' && confirmRemove != 'N');
            
        if(confirmRemove == 'Y'){
            donees.remove(doneeRemove);
            return true;
        }
        else
            return false;
    }
    
    //update donee
    public void updateDonee(SortedListInterface<Donee> donees,DoneeSystem doneeSystem){
        String doneeID = null;
        boolean validContinueEdit = false; boolean successUpdate; boolean doneeExist;
        boolean validID;
        String doneeName = null; String doneeContactNo = null; String doneeAddress = null;
        String postcode = null;
        char doneeCategory = 0; char againSearch = 'N'; char sureEdit = 'N'; char confirmEdit = 'N';
        char againEdit = 'N';
        int chooseEdit;
        Donee doneeUpdate = new Donee();
     
        do{
            doneeUI.updateDoneeUI();
            
            do{
                againSearch = 'N';
                do{
                    doneeUI.clearScLine();
                    doneeID = doneeUI.enterDoneeID();
                    validID = doneeSystem.isValidDoneeID(doneeID); 
                }while(!validID);
                
                doneeExist = doneeSystem.findDoneeIdExist(donees,doneeID);
                
                if(!doneeExist){
                    do{
                        againSearch = doneeUI.askForContinue();
                            if(againSearch != 'Y' && againSearch != 'N'){
                                    messageUI.errorConfirm();
                            }
                    }while(againSearch != 'Y' && againSearch != 'N');

                    if(againSearch == 'N'){
                       return;//End - if(againSearch == 'y')
                    }
                }//if(doneeUpdate == null)
            }while(againSearch == 'Y');

            doneeUpdate = doneeSystem.findDoneeId(donees,doneeID);
            doneeUI.displayDonee(doneeUpdate);//Display the Donee data that want update
            
            do{
                sureEdit = doneeUI.askConfirmEdit();
                if(sureEdit != 'Y' && sureEdit != 'N'){
                        messageUI.errorConfirm();
                }
            }while(sureEdit != 'Y' && sureEdit != 'N');

            if(sureEdit == 'Y'){  
                doneeName = doneeUpdate.getName();
                doneeContactNo = doneeUpdate.getContactNo();
                doneeAddress = doneeUpdate.getAddress();
                postcode = doneeUpdate.getPostcode();
                doneeCategory = doneeUpdate.getCategory();
                do{
                    doneeUI.updateDoneeSelectUI(doneeID);
                    
                        chooseEdit = doneeUI.updateType();

                        switch(chooseEdit){
                            case 1: {
                                doneeUI.clearScLine();
                                doneeName = doneeSystem.editDoneeName(doneeUpdate.getName(),doneeSystem);
                                chooseEdit = 0;
                            }
                                break;
                            case 2:{
                            doneeUI.clearScLine();
                            doneeContactNo = doneeSystem.editDoneeContactNo(donees,
                                    doneeUpdate.getContactNo(),doneeSystem);
                            chooseEdit = 0;
                            }
                                break;
                            case 3:{
                                doneeUI.clearScLine();
                                doneeAddress = doneeSystem.editDoneeAddress(doneeUpdate.getAddress());
                                chooseEdit = 0;
                            }
                                break;
                            case 4:{
                                doneeUI.clearScLine();
                                postcode = doneeSystem.editDoneePostcode(postcode, doneeSystem);
                                chooseEdit = 0;
                            }
                                break;
                            case 5:
                            {
                                doneeCategory = doneeSystem.editDoneeCategory(doneeUpdate.getCategory());
                                chooseEdit = 0;
                            }
                                break;
                            case 6:{
                                do{
                                    confirmEdit = doneeUI.askConfirmEdit();
                                        if(confirmEdit != 'Y' && confirmEdit != 'N'){
                                                messageUI.errorConfirm();
                                        }
                                }while(confirmEdit != 'Y' && confirmEdit != 'N');
                                
                                if(confirmEdit == 'Y'){
                                        Donee newDonee = new Donee(doneeID, doneeName,doneeContactNo,
                                                doneeAddress,postcode,doneeCategory);
                                        
                                        successUpdate = donees.amend(doneeUpdate, newDonee);
                                        messageUI.doneeUpdateSuccess(successUpdate, doneeID);
                                }
                                else
                                {
                                        doneeUI.editCancel();
                                }
                            }
                                break;
                            default:
                                messageUI.updateWrongChoose();
                                break;
                        }
                }while(chooseEdit == 0);
            }
            
            do{
                againEdit = doneeUI.askContinueEdit();
                    if(againEdit != 'Y' && againEdit != 'N'){
                            messageUI.errorConfirm();
                    }
            }while(againEdit != 'Y' && againEdit != 'N');
            
            validContinueEdit = againEdit == 'Y';
        }while(validContinueEdit);
        
        ConsoleScreenCleaner.clearScreen();
        
    }
    
    //Udpate done - End
    
    //function of search donee base on different condition
    public void searchDonee(SortedListInterface<Donee> donees,DoneeSystem doneeSystem){
        int waytoSearch;
        String doneeID;
        String doneeName;
        char continueSearch = 'N';
        boolean success;
        boolean validID;
        
            do{
                doneeUI.searchDoneeUI();
                waytoSearch = doneeUI.typeSearch();
                switch(waytoSearch){
                    case 1:{//Using Donee ID
                        do{
                            doneeUI.clearScLine();
                            do{
                                doneeID = doneeUI.enterDoneeID();
                                validID = doneeSystem.isValidDoneeID(doneeID);
                            }while(!validID);

                            success = doneeSystem.searchDoneeByID(donees,doneeID);
                            messageUI.doneeNotExist(success);
                            
                            do{
                                continueSearch = doneeUI.askContinueSearch();
                                if(continueSearch != 'Y' && continueSearch != 'N')
                                    messageUI.errorConfirm();
                                
                            }while(continueSearch != 'Y' && continueSearch != 'N');
                        }while(continueSearch ==  'Y');
                        waytoSearch = 0;
                    }
                    break;
                    case 2: {//search using name
                        do{
                            doneeUI.clearScLine();
                            do{
                                doneeName = doneeUI.enterDoneeName();

                                if(doneeName.isBlank())
                                    messageUI.noEmptyValue();
                                
                            }while(doneeName.isBlank());

                            success = doneeSystem.searchDoneeByName(donees,doneeName);
                            messageUI.doneeNotExist(success);

                            do{
                                continueSearch = doneeUI.askContinueSearch();
                                if(continueSearch != 'Y' && continueSearch != 'N')
                                    messageUI.errorConfirm();
                                
                            }while(continueSearch != 'Y' && continueSearch != 'N');
                        }while(continueSearch ==  'Y');
                        waytoSearch = 0;
                    }
                    break;
                    case 3 : {
                        doneeUI.doneeSearchEnd();
                    }
                    break;
                    default: {
                        messageUI.searchWrongChoose();
                        waytoSearch = 0;
                    }
                    break;
                }
            }while(waytoSearch == 0);

            ConsoleScreenCleaner.clearScreen();
    }
    
    public void listDoneewithAllDonations(SortedListInterface<Donee> donees,
        SortedListInterface<DonationDistribution> distributions,DoneeSystem doneeSystem){
        
        String doneeID;
        char continueSearch = 'N';
        boolean foundRecord;
        boolean validID;
       
        doneeUI.listDoneeDonationsUI();
        do{
                doneeUI.clearScLine();
                do{
                    doneeID = doneeUI.enterDoneeID();
                    validID = doneeSystem.isValidDoneeID(doneeID);
                }while(!validID);

                foundRecord = doneeSystem.doneeAllDonations(donees,distributions,doneeID);
                messageUI.doneeNotExist(foundRecord);
                            
                do{
                    continueSearch = doneeUI.askContinueSearch();
                    if(continueSearch != 'Y' && continueSearch != 'N'){
                        messageUI.errorConfirm();
                    }
               }while(continueSearch != 'Y' && continueSearch != 'N');
        }while(continueSearch ==  'Y');    
        ConsoleScreenCleaner.clearScreen();  
    }
    
    
    public void filterDonee(SortedListInterface<Donee> donees,DoneeSystem doneeSystem){
        int waytoSearch;
        String firstChar;
        String postcode;
        char doneeCategory;
        char continueSearch = 'N';
        boolean success;
       
            //Give user 4 ways to seacrh the donee
            do{
                doneeUI.filterDoneeUI();
                waytoSearch = doneeUI.typeFilter();
                switch(waytoSearch){
                    case 1 : {
                        do{
                            doneeUI.clearScLine();
                            do{
                                firstChar = doneeUI.enterDoneeFirstChar();

                                if(firstChar == null)
                                    messageUI.noEmptyValue();
                                
                            }while(firstChar == null);

                        success = doneeSystem.filterDoneeByNameFirstChar(donees,firstChar.toUpperCase().charAt(0));
                        messageUI.doneeNotExist(success);

                            do{
                                continueSearch = doneeUI.askContinueSearch();
                                if(continueSearch != 'Y' && continueSearch != 'N')
                                    messageUI.errorConfirm();
                                
                            }while(continueSearch != 'Y' && continueSearch != 'N');
                        }while(continueSearch ==  'Y');
                        waytoSearch = 0;
                    }
                    break;
                    case 2: {
                    System.out.printf("\n>>==^^==^^==^^==^^==^^=<<Filter Donee Category>>=^^==*^^==^^==^^==^^==<<\n");
                        doneeUI.categoryList();
                        do{
                            doneeUI.clearScLine();
                            do{
                                doneeUI.clearScLine();
                                doneeCategory = doneeUI.enterDoneeCategory();

                                if(doneeCategory != 'O' && doneeCategory !='I' && doneeCategory !='F')
                                    messageUI.wrongCategory();
                                
                            }while(doneeCategory != 'O' && doneeCategory != 'I' && doneeCategory !='F');

                            success = doneeSystem.filterDoneeByCategory(donees,doneeCategory);
                            messageUI.doneeNotExist(success);

                            do{
                                continueSearch = doneeUI.askContinueSearch();
                                if(continueSearch != 'Y' && continueSearch != 'N')
                                    messageUI.errorConfirm();
                                
                            }while(continueSearch != 'Y' && continueSearch != 'N');
                        }while(continueSearch ==  'Y');
                        waytoSearch = 0;
                    }
                    break;
                    case 3: {
                        do{
                           doneeUI.clearScLine();
                            do{
                                postcode = doneeUI.enterDoneePostcode();
                            }while(!doneeSystem.getValidPostcode(postcode));

                            success = doneeSystem.filterByPostcode(donees,postcode);
                            messageUI.doneeNotExist(success);

                            do{
                                continueSearch = doneeUI.askContinueSearch();
                                if(continueSearch != 'Y' && continueSearch != 'N')
                                    messageUI.errorConfirm();
                                
                            }while(continueSearch != 'Y' && continueSearch != 'N');
                        }while(continueSearch ==  'Y');
                        waytoSearch = 0;
                    }
                    break;
                    case 4:{
                         doneeUI.doneeFilterEnd();
                         
                    }
                    break;
                    default: {
                        messageUI.filterWrongChoose();
                        waytoSearch = 0;
                    }
                    break;
                }
            }while(waytoSearch == 0);
            ConsoleScreenCleaner.clearScreen();
    }
    
    //Donee Summary Report - Start
    public void createDoneeReport(SortedListInterface<Donee> donees,
            SortedListInterface<DonationDistribution> distributions,DoneeSystem doneeSystem){
        //Find the Total Percentage of Donee in each Category
        double oPercent = doneeSystem.findDoneeCategPercentage(donees,'O');
        double iPercent = doneeSystem.findDoneeCategPercentage(donees,'I');
        double fPercent = doneeSystem.findDoneeCategPercentage(donees,'F');
        //Find the Total Percentage of donations distribution in each Category
        int totalO = doneeSystem.getTotalRecordEachCateg(donees, distributions, 'O');
        int totalI = doneeSystem.getTotalRecordEachCateg(donees, distributions, 'I');
        int totalF = doneeSystem.getTotalRecordEachCateg(donees, distributions, 'F');
        int totalDonations = totalO + totalI + totalF;
        double oCategPercent = totalO * 100.0 / totalDonations;
        double iCategPercent = totalI * 100.0 / totalDonations;
        double fCategPercent = totalF * 100.0 / totalDonations;
        String todayDate = doneeSystem.getCurrentFormattedDate();
        
        doneeUI.doneesReportUI(oPercent, iPercent, fPercent,todayDate,oCategPercent,iCategPercent,fCategPercent);
        doneeSystem.compareDoneeCategoryPercentage(oCategPercent, iCategPercent, fCategPercent);
        // report 2 -> Find each donee number of donations distribution record , then find the highest and lowest
        doneeUI.doneesReport2();
        doneeSystem.displayChart2(donees, doneeSystem);
        doneeUI.report2End();
        doneeSystem.findDoneeWithMostDonations(donees, doneeSystem);
        doneeSystem.findDoneeWithLeastDonations(donees, doneeSystem);
        
        doneeUI.reportEnd();
        ConsoleScreenCleaner.clearScreen();
    }
    //End - Report
    
    
    //the method use to find values exists, find values valid, 
    //Checlk ID Format
    public boolean isValidDoneeID(String doneeID) {
        // Regular expression to match the format "DE001"
        String regex = "^DE\\d{3}$";

        // Check if the doneeID matches the regex pattern
        if (doneeID.matches(regex)) {
            return true;
        } else {
            messageUI.invalidDoneeID();
            return false;
        }
    }
    //Check name format
    public boolean getValidName(String name) {
        // Basic validation: Check if the name contains only letters and spaces
        if (name.matches("^[a-zA-Z\\s]+$")) {
            return true;
        } else {
            messageUI.invalidName();
        }
        return false;
    }
    
    //Check postcode format
    public boolean getValidPostcode(String postcode) {
        // Check if the postcode has exactly 5 digits
        if (postcode.matches("^\\d{5}$")) {
            return true;
        } else {
            messageUI.invalidPostcode();
        }
        return false;
    }
    
    //Check Phone Number Format
    public boolean getValidPhoneNumber(String phoneNumber) {
        // Basic phone number validation using a regular expression
        if (phoneNumber.matches("^\\d{2,3}-\\d{7,8}$")) {
            return true;
        } else {
            messageUI.invalidPhoneNumber();
        }
        return false;
    }
    
    //To find the contactNO exist or not
    public boolean findDoneeContactNo(SortedListInterface<Donee> donees, String doneeContactNo){
        for (int i = 0; i < donees.size(); i++) {
            Donee currentDonee = donees.get(i);
            
            if (currentDonee != null && currentDonee.getContactNo().equals(doneeContactNo)) {
                messageUI.contactNumberExist(doneeContactNo);
                return true;
            }
        }
        return false;
    }
    
    //function for remove donee
    public Donee findDoneeId(SortedListInterface<Donee> donees, String doneeID){
        for (int i = 0; i < donees.size(); i++) {
            Donee currentDonee = donees.get(i);
            
            if (currentDonee != null && currentDonee.getDoneeId().equals(doneeID)) {
                return currentDonee;
            }
        }
        return null;
    }
    
    //function for update donee
    public boolean findDoneeIdExist(SortedListInterface<Donee> donees, String doneeID){
        for (int i = 0; i < donees.size(); i++) {
            Donee currentDonee = donees.get(i);
            if (currentDonee != null &&  currentDonee.getDoneeId().equals(doneeID)) {
                return true;
            }
        }
        return false;
    }
    
    public String editDoneeName(String doneeName,DoneeSystem doneeSystem){
        String doneeNameEdit;
        boolean correctName = false;
        
        do{
            System.out.printf("             Donee Name: %s\n", doneeName);
            doneeNameEdit = doneeUI.enterDoneeName();
            correctName = doneeSystem.getValidName(doneeNameEdit);
        }while(!correctName);
        System.out.println("");
        
        return doneeNameEdit;
    }
    
    public String editDoneeContactNo(SortedListInterface<Donee> donees,String contactNo,DoneeSystem doneeSystem){
        String doneeTelEdit = null;
        boolean validTel;
        boolean contactNoCorrect;
       
        do {
            
            System.out.printf("             Donee Contact Number: %s\n", contactNo);
            doneeTelEdit = doneeUI.enterDoneeContacNo();
            contactNoCorrect = doneeSystem.getValidPhoneNumber(doneeTelEdit);//check phone of number format
            
                validTel = doneeSystem.findDoneeContactNo(donees, doneeTelEdit); 
                //find do the contact number already exist?
                if (validTel == true) {
                    messageUI.contactNumberExist(contactNo);
                    break;
                }
        } while (!contactNoCorrect || validTel);
        
        return doneeTelEdit;
    }
    
    public String editDoneeAddress(String doneeAddress){
        String addressEdit;
       
        do{
            System.out.printf("\n             Donee Address: %s\n", doneeAddress);
            addressEdit = doneeUI.enterDoneeAddress();
    
            if(addressEdit.isBlank()){
                messageUI.noEmptyValue();
            }
        }while(addressEdit.isBlank());
        
        return addressEdit;
    }
    
    public String editDoneePostcode(String postcode,DoneeSystem doneeSystem){
        String postcodeEdit;
        boolean correctPostcode;
       
        do{
            System.out.printf("\n             Donee Postcode: %s\n", postcode);
            postcodeEdit = doneeUI.enterDoneePostcode();
            correctPostcode = doneeSystem.getValidPostcode(postcodeEdit);
        }while(!correctPostcode);
        
        return postcodeEdit;
    }
    // edit Donee Category
    public char editDoneeCategory(char doneeCategory){
        char categoryEdit;
        boolean xCateg;
            System.out.printf("\n                Donee Category: %s\n", doneeCategory);
            doneeUI.categoryList();
            
            do{
                categoryEdit = doneeUI.enterDoneeCategory();
                switch(categoryEdit){
                    case 'O' : xCateg = false;break;
                    case 'I' : xCateg = false;break;
                    case 'F' : xCateg = false;break;
                    default : { 
                        messageUI.wrongCategory();
                        xCateg = true;
                    }
                    break;
                }
            }while(xCateg);
        
        return categoryEdit;
    }
    
    //method for search function-start
    public boolean searchDoneeByID(SortedListInterface<Donee> donees, String doneeID){
        for (int i = 0; i < donees.size(); i++) {
            Donee currentDonee = donees.get(i);
            if (currentDonee != null && currentDonee.getDoneeId().equals(doneeID)) {
                 doneeUI.displayDonee(donees.get(i));
                return true;
            }
        }
 
        return false;
    }
    // seacrh record using name
    public boolean searchDoneeByName(SortedListInterface<Donee> donees, String doneeName) {
        for (int i = 0; i < donees.size(); i++) {
            Donee currentDonee = donees.get(i);
            if (currentDonee != null && currentDonee.getName().equalsIgnoreCase(doneeName)) {
                doneeUI.displayDonee(donees.get(i));
                return true;
            }
        }
        
        return false;
    }
    //method for search function-end 
    
    //List donee with all donations
    public boolean doneeAllDonations(SortedListInterface<Donee> donees, 
            SortedListInterface<DonationDistribution> distributions, String doneeID) {
        boolean recordExist = false;
    
        for (int i = 0; i < donees.size(); i++) {
            Donee currentDonee = donees.get(i);

            // Check if the current Donee matches the provided doneeID
            if (currentDonee != null && currentDonee.getDoneeId().equals(doneeID)) {
                doneeUI.displayAllDonation1(currentDonee);

                for (int j = 0; j < distributions.size(); j++) {
                    DonationDistribution currentDonatDis = distributions.get(j); // Use j instead of i

                    for (int z = 0; z < currentDonatDis.getDistributionLines().size(); z++) {
                        DistributionLine donatDisLine = currentDonatDis.getDistributionLines().get(z);

                        // Check if the DistributionLine's Donee ID matches the provided doneeID
                        if (donatDisLine != null && donatDisLine.getDoneeID().equals(doneeID)) {
                            doneeUI.displayAllDonation2(currentDonatDis, donatDisLine);
                            recordExist = true;
                        }
                    }
                }
            }
        }

        doneeUI.displayAllDonation3();
        return recordExist;
    }
    
    //The donee filter 
    //Filter Donee with the Name First Character
    public boolean filterDoneeByNameFirstChar(SortedListInterface<Donee> donees, char firstCharacter){
        SortedListInterface<Donee> donees2 = new SortedDoublyLinkedList<>();
        for (int i = 0; i < donees.size(); i++) {
            Donee currentDonee = donees.get(i);
            if (currentDonee != null 
                && currentDonee.getName().toUpperCase().charAt(0) == firstCharacter) {
                donees2.add(currentDonee);
            }
        }
        
        boolean found = false;
        
            if (donees2 != null && donees2.size() != 0) {
                    doneeUI.displayDonees(donees2);
                    found = true;
            }
        return found;
    }
     
    //Filter Donee using Category
    public boolean filterDoneeByCategory(SortedListInterface<Donee> donees, char doneeCategory){
        SortedListInterface<Donee> donees2 = new SortedDoublyLinkedList<>();
        for (int i = 0; i < donees.size(); i++) {
            Donee currentDonee = donees.get(i);
            if (currentDonee != null &&  currentDonee.getCategory() == doneeCategory) {
                donees2.add(currentDonee);
            }
        }

        boolean found = false;
            if (donees2 != null && donees2.size() != 0) {
                    doneeUI.displayDonees(donees2);
                    found = true;
            }
        return found;
    }
    
    //Filter Donee Using postcode
    public boolean filterByPostcode(SortedListInterface<Donee> donees, String postcode){
        SortedListInterface<Donee> donees2 = new SortedDoublyLinkedList<>();
        for (int i = 0; i < donees.size(); i++) {
            Donee currentDonee = donees.get(i);
            if (currentDonee != null &&  currentDonee.getPostcode().equals(postcode)) {
                donees2.add(currentDonee);
            }
        }

        boolean found = false;
            if (donees2 != null && donees2.size() != 0) {
                    doneeUI.displayDonees(donees2);
                    found = true;
            }
        return found;
    }
    //Donee filter - End 
    //Find the percentage of Donee in each category
    public double findDoneeCategPercentage(SortedListInterface<Donee> donees, char category) {
         int totalI = 0;
         int totalDonees = donees.size();

         if (totalDonees == 0) {
             return 0.0; // To avoid division by zero if the list is empty
         }

         for (int i = 0; i < totalDonees; i++) {
             Donee currentDonee = donees.get(i);
             if (currentDonee != null && currentDonee.getCategory() == category) {
                 totalI++;
             }
         }

         return ((double) totalI / totalDonees) * 100.0;
    }
    //get the Date in formatted
    public String getCurrentFormattedDate() {
        // Create a date object representing the current date and time
        Date now = new Date();

        // Define the format for day of the week, date, and time
        SimpleDateFormat formatter = new SimpleDateFormat("EEEE dd-MM-yyyy HH:mm:ss");

        // Format the current date
        String formattedDate = formatter.format(now);

        // Return the formatted date with desired format
        return formattedDate;
    }
    // Get the total record of each categ
    public int getTotalRecordEachCateg(SortedListInterface<Donee> donees, 
            SortedListInterface<DonationDistribution> distributions, 
            char doneeCategory){
        // Count donations by category
        int totalRecord = 0;
        for (int i = 0; i < donees.size(); i++) {
            Donee currentDonee = donees.get(i);
                for (int j = 0; j < distributions.size(); j++) {
                    DonationDistribution currentDonatDis = distributions.get(j); // Use j instead of i
                    for (int z = 0; z < currentDonatDis.getDistributionLines().size(); z++) {
                        DistributionLine donatDisLine = currentDonatDis.getDistributionLines().get(z);
                    if (donatDisLine != null 
                            && donatDisLine.getDoneeID().equals(currentDonee.getDoneeId()) 
                            && currentDonee.getCategory() == doneeCategory){
                            totalRecord++;
                     }
                    }
                }
            
        }
        
        return totalRecord;
    }
    // Count each Donee number of donatios distribution
    public void setRecordEachDonee(SortedListInterface<Donee> donees, 
            SortedListInterface<DonationDistribution> distributions){
        // Step 2: Count donations by category
        for (int i = 0; i < donees.size(); i++) {
            Donee currentDonee = donees.get(i);
            if(currentDonee != null){
                for (int j = 0; j < distributions.size(); j++) {
                  DonationDistribution currentDonatDis = distributions.get(j); // Use j instead of i
                  if(currentDonatDis != null){
                    for (int z = 0; z < currentDonatDis.getDistributionLines().size(); z++) {
                        DistributionLine donatDisLine = currentDonatDis.getDistributionLines().get(z);
                        if (donatDisLine != null 
                                && donatDisLine.getDoneeID().equals(currentDonee.getDoneeId())){
                        currentDonee.setDonationRecord();
                        }
                    }
                  }
                }
            }
            
        }
    }

    //Use to find the percentage distribution of donations in each donee category
    public void compareDoneeCategoryPercentage(double oPercent, double iPercent, double fPercent) {
        String highestCategory = "";
        double highestPercentage = oPercent;

        // Determine the highest category
        if (iPercent > highestPercentage) {
            highestPercentage = iPercent;
            highestCategory = "Individu ('I')";
        }
        if (fPercent > highestPercentage) {
            highestPercentage = fPercent;
            highestCategory = "Family ('F')";
        }

        if (highestCategory.isEmpty()) {
            highestCategory = "Organization ('O')";
        }
        // Determine the lowest category
        String lowestCategory = "";
        double lowestPercentage = oPercent;

        if (iPercent < lowestPercentage) {
            lowestPercentage = iPercent;
            lowestCategory = "Individu ('I')";
        }
        if (fPercent < lowestPercentage) {
            lowestPercentage = fPercent;
            lowestCategory = "Family ('F')";
        }

        if (lowestCategory.isEmpty()) {
            lowestCategory = "Organization ('O')";
        }
        
        doneeUI.higherLowerCategPercent(highestCategory, lowestCategory, 
                highestPercentage, lowestPercentage);
    }
    
    //Display the chart of report 2
    public void displayChart2(SortedListInterface<Donee> donees, DoneeSystem doneeSystem){
        for (int i = 0; i < donees.size(); i++) {
            Donee currentDonee = donees.get(i);
            if(currentDonee != null && currentDonee.getDonationRecord() != 0){
                String recordStarts = doneeSystem.createChart2(currentDonee.getDonationRecord());
                doneeUI.report2Component(currentDonee.getDoneeId(), recordStarts);
            }
        }
    }
    //Create the chart
    public String createChart2(int numOfRecord) {
        int numOfStars = numOfRecord; // Assuming each '*' represents 2%
        StringBuilder chart = new StringBuilder();
        for (int i = 0; i < numOfStars; i++) {
            chart.append('*');
        }
        return chart.toString() + " (" + String.format("%d", numOfRecord) + ")";
    }
    
    //Find the donee with the highest of donations distributions
    public void findDoneeWithMostDonations(SortedListInterface<Donee> donees, DoneeSystem doneeSystem) {
        Donee topDonee = null;
        int maxDonations = 0;

        for (int i = 0; i < donees.size(); i++) {
            Donee currentDonee = donees.get(i);
            if (currentDonee != null) {
                int donationCount = currentDonee.getDonationRecord();
                if (donationCount > maxDonations) {
                    maxDonations = donationCount;
                    topDonee = currentDonee;
                }
            }
        }

        doneeUI.highestRecord(topDonee);
    }
    //Find the donee with least number of donations distributions
    public void findDoneeWithLeastDonations(SortedListInterface<Donee> donees, DoneeSystem doneeSystem) {
        Donee leastDonee  = null;
        int minDonations = Integer.MAX_VALUE;

        for (int i = 0; i < donees.size(); i++) {
            Donee currentDonee = donees.get(i);
            if (currentDonee != null) {
                int donationCount = currentDonee.getDonationRecord();
                if (donationCount < minDonations) {
                    minDonations = donationCount;
                    leastDonee = currentDonee;
                }
            }
        }

        doneeUI.lowestRecord(leastDonee);
    }
       
}