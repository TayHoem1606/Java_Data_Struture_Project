/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package utility;

/**
 *
 * @author User
 */
public class MessageUI {
    public static void displayInvalidChoiceMessage() {
    System.out.println("\nInvalid choice.Please Re-enter Again.");
  }

 public static void displayAddedSuccessfulMessage() {
  System.out.print("Added successfully!");
  }
 
 public static void displayRemovedSuccessfulMessage() {
  System.out.print("Removed successfully!");
  }
  public static void displayExitMessage() {
    System.out.println("\nExiting system");
  }
   public static void displayEmptyError() {
     System.out.println("Error:Do Not Leave Empty!!Invalid Input!");
  }
   public static void displayContactNumberError() {
    System.out.println("Error:Contact Number MUST between 10 and 15 digits.");
  }
   /*Barry*/
   
    public static void displayInvalidInputMsg() {
        System.out.println("\n**Invalid Input! Please enter again...");
    }

    public static void displayInvalidDateMsg() {
        System.out.println("\n**Invalid date input! Please enter again... (dd-MM-yyyy)");
    }

    public static void displayInvalidStatusMsg() {
        System.out.println("\n**Please enter Good/Expired! Please enter agaian...");
    }
    
    public static void displayInvalidDonationIdMsg(){
        System.out.println("\n**Invalid ID Input! Please enter again... (DI****)");
    }
    
    public static void displayInvalidDonerIdMsg(){
        System.out.println("\n**Invalid ID Input! Please enter again... (D****)");
    }

    public static void displayExitMsg() {
        System.out.println("\n**System End...");
    }

    public static void displayListEmptyMsg() {
        System.out.println("\n**List is empty.");
    }

    public static void displayAfterRemoveMsg() {
        System.out.println("\n**Donation List After Remove: ");
    }

    public static void displayInvalidConfirmationMsg() {
        System.out.println("\n**Invalid Input! Please enter (Y/N)...");
    }

    public static void successAdd() {
        System.out.println("\n**Successful to add New Donation!!!");
    }

    public static void successRemove() {
        System.out.println("\n**Successful to remove a Donation!!!");
    }

    public static void displayInvalidBeforeDate() {
        System.out.println("\n**Input must before today date! Please enter again...");
    }
    
    public static void displayQuantityChecking() {
        System.out.println("\n**Quantity must be greater than 0 and less than 10,000! Please enter again...");
    }
    
    public static void displayAmendSuccess(String donationId) {
        System.out.printf("\n**%s Amend successful!\n", donationId);
    }
}
