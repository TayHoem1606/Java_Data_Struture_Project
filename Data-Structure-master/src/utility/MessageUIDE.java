/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package utility;

/**
 *
 * @author Tay Tem Hoe
 */
public class MessageUIDE {
    
    //constructor
    public MessageUIDE() {
    }
    
    //Message when Donee Add Success or Failure
    public void doneeAddMessage(boolean addSuccess){
        if(addSuccess)
            System.out.println("\n                Donee success ADD ^_^ !!!\n");
        else     
            System.out.println("\n                Donee ADD cancelled T_T !!!\n");
    }
    //Message when Donee Remove Success or Failure
    public void doneeRemoveMessage(boolean addSuccess){
        if(addSuccess)
            System.out.println("\n                Donee success ROMOVE ^_^ !!!\n");
        else     
            System.out.println("\n                Donee REMOVE cancelled T_T !!!\n");
    }
    // Inavlid Name error message
    public void invalidName(){
        System.out.println("       Invalid name. Please use only letters and spaces.\n");
    }
    //Invalid Phone Number Error Message
    public void invalidPhoneNumber(){
        System.out.println("   Invalid phone number format. Please use the format (XXX/XX)-XXXXXXXX.\n");
    }
    //Invalid Post code
    public void invalidPostcode(){
        System.out.println("   Invalid postcode format. Please enter a 5-digit postcode.\n");
    }
    
    public void invalidDoneeID(){
        System.out.println("Invalid Donee ID format. The correct format is 'DE' followed by three digits (e.g., DE001).");
    }
    //Invalid contact Number
    public void contactNumberExist(String contactNo){
        System.out.printf("\n      Contact Number: %s already existed...Please Enter Again!!!\n\n", contactNo);
    }
    //Invalid Category of Donee
    public void wrongCategory(){
        System.out.println("\n          Please enter O, I, and F only!");
    }
    //VALUE EMPTY
    public void noEmptyValue(){
        System.out.println("\n                VALUE Cannot EMPTY, Please enter again!!!");
    }

    //If enter not Y or N
    public void errorConfirm(){
        System.out.println("\n                Please enter Y or N only!");
    }
    //Invalid phone number format
    public void invalidDoneeTelFormat(){
        System.out.println("   Invalid phone number format. Please use the format XXXXXXXXXXX.\n");
    }
    //donee Record exists or not 
    public void doneeNotExist(boolean recordExist){
        if(recordExist)
            System.out.println("                Record success found !!!");
        else
            System.out.println("                Record not exist");
    }
    // Donee Update Success or FAIL
    public void doneeUpdateSuccess(boolean successUpdate, String doneeID){
        if(successUpdate)
            System.out.printf("                Donee %s edit SUCCESS!!!\n",doneeID);
        else
            System.out.printf("                Donee %s edit FAIL, please try again!!!\n",doneeID); 
    }
    //Donee Main Menu Error Message
    public void doneeWrongChoose(){
        System.out.println("              Please enter 1 to 8 !!!");
    }
    //Update Selection Wrong
    public void updateWrongChoose(){
        System.out.println("              Please enter 1 to 6 only !!!\n");
    }
    //Search Selction Wrong
    public void searchWrongChoose(){
        System.out.println("\n              Please enter 1 to 3 only !!!\n");
    }
    //Filter Selection Wrong
    public void filterWrongChoose(){
        System.out.println("\n              Please enter 1 to 4 only !!!\n");
    }
}

