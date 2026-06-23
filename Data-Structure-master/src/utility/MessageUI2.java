/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package utility;

/**
 *
 * @author User
 */
public class MessageUI2 {
    public static void displayDonationIDNotFoundErrorMessage() {
        System.out.println("\nDonation ID not found! Please enter again... ");
    } 
    
    public static void displayErrorInputAlphabetMessage() {
        System.out.println("\nAlphabets Are Not Acceptable! Please enter again... ");
    }
    
    public static void displayQuantityStockNotEnoughErrorMessage() {
        System.out.println("\nQuantity entered cannot be distributed! Please enter again... ");
    }
    
    public static void displayNotRecognizedSendingMessage() {
        System.out.println("\nThe system cannot recognized what you have entered! Your status will be set to sending state...");
    }
    
    public static void displayNotRecognizedPendingMessage() {
        System.out.println("\nThe system cannot recognized what you have entered! Your status will be set to pending state...");
    }
    
    public static void displayNotRecognizedUnchangeStatusMessage() {
        System.out.println("\nThe system cannot recognized what you have entered! Your status will be remain the same");
    }
    
    public static void displayDistributionIdNotFoundMessage() {
        System.out.println("\nDistribution ID not exist!! Please try again... ");
    }
    
    public static void cancelUpdateMessage() {
        System.out.println("\nUpdate cancelled... ");
    }
}
