/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package boundary;

import java.util.Scanner;

/**
 *
 * @author Acer
 */
public class MainSystemUI {
    
    Scanner sc = new Scanner(System.in);
    
    public int MainSystemMenu(){
        int mainOptions;
        
        System.out.println("                <<====================================>> ");
        System.out.println("                ||                Donee               ||");
        System.out.println("                <<====================================>> ");
        System.out.println("                || 1. Donor                           ||");
        System.out.println("                || 2. Donation                        ||");
        System.out.println("                || 3. Donation Distribution           ||");
        System.out.println("                || 4. Donee                           ||");
        System.out.println("                || 5. Event                           ||");
        System.out.println("                || 6. Exit                            ||");
        System.out.println("                ========================================");
        try {
                    System.out.print("              Enter (1 - 6): ");
                    mainOptions = sc.nextInt();
        } catch (Exception e) {
                    System.out.println("      Alphabets Are Not Acceptable...Please input an Integer\n");
                    sc.nextLine(); // Consume the invalid input to avoid an infinite loop
                    mainOptions = 0;
        }
            
        return mainOptions;
    }
    
    public void mainSystemEnd(){
        System.out.println("\n>>==^^==^^==^^==^^==^^=^^==^^=^^==^^=^^==^^=<<Main System End>>^^==^^=^^==^^=^^==^^==^^==*^^==^^==^^==^^==<<\n");
    }
}
