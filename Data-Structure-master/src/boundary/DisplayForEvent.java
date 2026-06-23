/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package boundary;

import entity.EventInfo;
import entity.VolunteerInfo;
import java.util.Scanner;
import adt.SortedListInterface;
import entity.DonationDistribution;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 *
 * @author Loy Ying Zheng
 */
public class DisplayForEvent {

    private static Scanner scanner = new Scanner(System.in);

    public static void displayEventMenu() {
        System.out.println("** Welcome To Event System **");
        System.out.println("1.Add");
        System.out.println("2.Remove");
        System.out.println("3.Search");
        System.out.println("4.Edit");
        System.out.println("5.Display");
        System.out.println("6.Filter");
        System.out.println("7.Summary Report");
        System.out.println("8.Exit");
        System.out.print("Entry your choice : ");
    }

    public static void displayEditMenu() {
        System.out.println("1.Name Of Event");
        System.out.println("2.Date For Event");
        System.out.println("3.Volunteer Attend To The Event");
        System.out.println("4.Distribution");

        System.out.print("Entry your choice : ");
    }

    public static void displayEventInfo(SortedListInterface<EventInfo> eventList) {
        int number = 1;
        System.out.println("Event List");
        System.out.println("======================================================================================================================");
        System.out.printf("%-4s %-10s %-20s %-15s %-20s %-30s %-12s%n", "No.", "EventID", "EventName", "Date", "RegisteredDate", "Volunteer", "Distribution");
        System.out.println("======================================================================================================================");

        for (EventInfo event : eventList) {
            String Name = event.getName();
            String Date = event.getDate();
            String RegisteredDate = event.getDateRegistered();
            String Volunteer = event.getVolunteer();
            String EventID = event.getEventId();
            String Distribution = event.getDistribution();
            System.out.printf("%-4d %-10s %-20s %-15s %-20s %-30s %-12s%n", number++, EventID, Name, Date, RegisteredDate, Volunteer, Distribution);
        }
        System.out.println("======================================================================================================================");

        System.out.println();

    }

    public static void displayEventDetail(SortedListInterface<EventInfo> eventList) {
        for (EventInfo event : eventList) {
            System.out.println("+------------------------------------------------------------------------------------+");
            System.out.println("|                                                                                    |");
            System.out.println("|   *** Event Details ***                                                            |");
            System.out.println("|                                                                                    |");
            System.out.printf("|   EventID           : *** %-52s *** |\n", event.getEventId());
            System.out.printf("|   Event Name        : *** %-52s *** |\n", event.getName());
            System.out.printf("|   Date              : %-60s |\n", event.getDate());
            System.out.printf("|   Registered Date   : %-60s |\n", event.getDateRegistered());
            System.out.printf("|   Volunteer(s)      : %-60s |\n", event.getVolunteer());
            System.out.printf("|   Distribution      : %-60s |\n", event.getDistribution());
            System.out.printf("|   Discription       : %-60s |\n", event.getDescription());
            System.out.println("|                                                                                    |");
            System.out.println("+------------------------------------------------------------------------------------+");
        }
    }

    public static void displayVolunteerInfo(SortedListInterface<VolunteerInfo> volunteerList, SortedListInterface<EventInfo> eventList, String date) {
        int number = 1;
        System.out.println("                                    Volunteer List");
        System.out.println("=============================================================================================");
        System.out.printf("                      %-4s %-20s %n", "No.", "VolunteerName");
        System.out.println("=============================================================================================");
        for (VolunteerInfo volunteer : volunteerList) {
            String Name = volunteer.getName();
            String id = volunteer.getVolunteerId();
            boolean print = true;
            for (EventInfo event : eventList) {
                if (event.getDate().equalsIgnoreCase(date)) {
                    if (event.getVolunteer().equalsIgnoreCase(Name)) {
                        print = false;
                    }
                }

            }
            if (print) {
                System.out.printf("                     %-4d %-15s %n", number++, Name);
            }
        }

        System.out.println("==============================================================================================");
        System.out.println();
    }

   public static void displayDistributionInfo(SortedListInterface<DonationDistribution> distributionList) {
    int number = 1;
    System.out.println("                                    Distribution List");
    System.out.println("=============================================================================================");
    System.out.printf("                      %-4s %-15s %-30s %n", "No.", "DistributionID", "Distribution Item Name");
    System.out.println("=============================================================================================");
    
    for (DonationDistribution distribution : distributionList) {
        // Check if the distribution has not been distributed yet
        if (distribution.getDateDistributed().equalsIgnoreCase("-")) {
            String id = distribution.getDistributionID();
            String name = distribution.getDistributionItemName();
            System.out.printf("                      %-4d %-15s %-30s %n", number++, id, name);
        }
    }

    System.out.println("==============================================================================================");
    System.out.println();
    System.out.println("Enter DistributionID For Distribution: ");
}
    public static void displayAskForFilter() {
        System.out.println("1.Date");
        System.out.println("2.Volunteer");
        System.out.println("3.Distribution");
        System.out.print("What You Want To Filter :");

    }

    public static void displayFilter(SortedListInterface<EventInfo> events, String title) {
        // Header of the table
        System.out.println("+--------------------------------------------------------------------+");
        System.out.printf("|   *** Filtered Results For %-15s ***                     |\n", title);
        System.out.println("+----------------------+----------------------+----------------------+----------------------+----------------------+----------------------+----------------------+----------------------+");

        // Table headers
        System.out.printf("| %-20s | %-20s | %-20s | %-20s | %-44s | %-20s | %-20s |\n", "EventID", "Event Name", "Date", "Registered Date", "Volunteer(s)", "Distribution", "Description");

        System.out.println("+----------------------+----------------------+----------------------+----------------------+----------------------+----------------------+----------------------+----------------------+");
        System.out.println("+----------------------+----------------------+----------------------+----------------------+----------------------+----------------------+----------------------+----------------------+");

        // Check if there are events to display
        if (events.isEmpty()) {
            System.out.println("| No events found matching the criteria.                                              |");
        } else {
            for (EventInfo event : events) {
                System.out.printf("| %-20s | %-20s | %-20s | %-20s | %-44s | %-20s | %-20s |\n", event.getEventId(),
                        event.getName(),
                        event.getDate(),
                        event.getDateRegistered(),
                        event.getVolunteer(),
                        event.getDistribution(),
                        event.getDescription());
                System.out.println("+----------------------+----------------------+----------------------+----------------------+----------------------+----------------------+----------------------+----------------------+");
            }
        }
    }

    public static String displayAskForSearch() {
        System.out.print("Enter Anyting You Want Too Search In The List :");
        String ItemToSearch = scanner.nextLine().trim();
        return ItemToSearch;
    }

    public static void displayAskForReportType() {
        System.out.println("1. Event Report Without Distribution Detail");
        System.out.println("2. Event Report With Distribution Detail");
        System.out.print("Enter Your Choice : ");

    }

    public void displaySummaryReportWithoutDistribution(SortedListInterface<EventInfo> eventList, String year, String highestMonth, String lowestMonth) {
        LocalDateTime now = LocalDateTime.now();
        int number = 1;
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("EEEE, MMMM dd, yyyy HH:mm:ss");
        String formattedDateTime = now.format(formatter);
        System.out.println("======================================================================================================================");
        System.out.println("\t\t\t\t\t      CHARITY DONATION SYSTEM");
        System.out.println("\t\t\t\t\t\t    DONOR SUBSYSTEM");
        System.out.println("======================================================================================================================");
        System.out.println("\t\t\t\t\t    DONOR MONTHLY ANALYSIS REPORT");
        System.out.println("----------------------------------------------------------------------------------------------------------------------");
        System.out.println("\t\t\t\t    Generated at: " + formattedDateTime);
        System.out.println("======================================================================================================================");
        System.out.println();
        for (EventInfo event : eventList) {

            String Name = event.getName();
            String Date = event.getDate();
            String RegisteredDate = event.getDateRegistered();
            String Volunteer = event.getVolunteer();
            String EventID = event.getEventId();
            String Distribution = event.getDistribution();
            System.out.printf("%-4d %-10s %-20s %-15s %-20s %-30s \n", number++, EventID, Name, Date, RegisteredDate, Volunteer);
        }
        System.out.println("======================================================================================================================");
        System.out.println();
        System.out.println("Number Of Event On " + year + " : " + number);
        System.out.println("Highest Number Hold Event On Month  " + highestMonth);
        System.out.println("Lowest Number Hold Event On Month " + lowestMonth);
        System.out.println();

    }

    public void displaySummaryReportWithDistribution(SortedListInterface<EventInfo> eventList, int numberOfFood, int numberOfItem, int numberOfCash) {
        LocalDateTime now = LocalDateTime.now();
        int number = 1;
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("EEEE, MMMM dd, yyyy HH:mm:ss");
        String formattedDateTime = now.format(formatter);
        System.out.println("======================================================================================================================");
        System.out.println("\t\t\t\t\t      CHARITY DONATION SYSTEM");
        System.out.println("\t\t\t\t\t\t    DONOR SUBSYSTEM");
        System.out.println("======================================================================================================================");
        System.out.println("\t\t\t\t\t    DONOR MONTHLY ANALYSIS REPORT");
        System.out.println("----------------------------------------------------------------------------------------------------------------------");
        System.out.println("\t\t\t\t    Generated at: " + formattedDateTime);
        System.out.println("======================================================================================================================");
        System.out.println();
        for (EventInfo event : eventList) {

            String Name = event.getName();
            String Date = event.getDate();
            String RegisteredDate = event.getDateRegistered();
            String Volunteer = event.getVolunteer();
            String EventID = event.getEventId();
            String Distribution = event.getDistribution();
            System.out.printf("%-4d %-10s %-20s %-15s %-20s %-30s %-10s\n", number++, EventID, Name, Date, RegisteredDate, Volunteer, Distribution);
        }
        System.out.println("======================================================================================================================");
        System.out.println();
        System.out.println("Total Number Of Food : " + numberOfFood);
        System.out.println("Total Number Of Item : " + numberOfItem);
        System.out.println("Total Number Of Cash : " + numberOfCash);

        System.out.println();

    }

    public static void displayChart(int[] summaryOfEventInEachMonth) {
        int maxCount = 10;
        System.out.println("(Number Of Event)");//print head label

        for (int i = 0; i < maxCount; i++) {
            System.out.printf("\t%2d|", -(i * 2 - 20));
            for (int j = 0; j < summaryOfEventInEachMonth.length; j++) {
                // Print a bar ('*') if the count is greater than the current row number
                if ((summaryOfEventInEachMonth[j] / 2) >= maxCount - i) {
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

    public static void displayBarChart(int[] countNumberOfMonthItem, int[] countNumberOfMonthFood, int[] countNumberOfMonthCash) {
        // Determine the maximum value for scaling the vertical bar chart
        int maxCount = 11; // You can adjust this to fit your data
        // Display the vertical bars from top to bottom with counts on the left
        for (int count = maxCount; count >= 1; count--) {
            System.out.printf("%3d|", count);
            for (int i = 0; i < 12; i++) {

                // Display each category for the current month
                char foodChar = countNumberOfMonthFood[i] >= count ? '*' : ' ';
                char itemChar = countNumberOfMonthItem[i] >= count ? '*' : ' ';
                char cashChar = countNumberOfMonthCash[i] >= count ? '*' : ' ';

                // Print the values with spacing
                System.out.printf("  %c  %c  %c  ", foodChar, itemChar, cashChar);
            }
            System.out.println();  // Move to the next line for the next count
        }

        // Print the bottom axis with month labels
        System.out.println("    -------------------------------------------------------------------------------------------------------------------------------------------");
        System.out.println("      F  I  C    F  I  C    F  I  C    F  I  C    F  I  C    F  I  C    F  I  C    F  I  C    F  I  C    F  I  C    F  I  C    F  I  C");
        System.out.println("        Jan        Feb        Mar        Apr        May        Jun        Jul        Aug        Sep        Oct        Nov        Dec  (Months)");

        System.out.println("      (F = Food, I = Item, C = Cash)");
    }

    public static void displayBar(String label, int count) {
        System.out.printf("%-12s: ", label);
        for (int i = 0; i < count; i++) {
            System.out.print(" * ");
        }
        System.out.println("   " + count); // Show the count at the end of the bar
    }

    public static String determinMonth(int monthIndex) {
        String[] months = {"January", "February", "March", "April", "May", "June",
            "July", "August", "September", "October", "November", "December"};
        return months[monthIndex];
    }

}
