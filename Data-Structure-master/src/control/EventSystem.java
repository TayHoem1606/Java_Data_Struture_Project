/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package control;

import static control.DonationDistributionMenuDriver.getDistributionList;
import entity.DonationDistribution;
import entity.EventInfo;
import adt.SortedDoublyLinkedList;
import boundary.DisplayForEvent;
import static boundary.DisplayForEvent.displayEventInfo;
import static boundary.DisplayForEvent.displayEventMenu;
import static boundary.DisplayForEvent.displayVolunteerInfo;
import entity.VolunteerInfo;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;
import adt.SortedListInterface;
import Dao.DataForEvent;
import Dao.DataForVounteer;
import entity.Donee;

/**
 *
 * @author Loy Ying Zheng
 */
public class EventSystem {

    private static SortedListInterface<EventInfo> eventList = new SortedDoublyLinkedList<>();
    private static SortedListInterface<VolunteerInfo> volunteerList = new SortedDoublyLinkedList<>();
    private static Scanner scanner = new Scanner(System.in);
    private static DisplayForEvent display = new DisplayForEvent();
    private static EventInfo eventInfo = new EventInfo();
    private static SortedListInterface<Donee> donees = new SortedDoublyLinkedList<>();
    private static SortedListInterface<DonationDistribution> donationDistribution = getDistributionList();
    //get system date time
    private static LocalDateTime now = LocalDateTime.now();
    // Format the date-time to a readable string
    private static DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
    private static String date;
    private static int eventId = 1;

    public void runEvent(SortedListInterface<EventInfo> eventList, SortedListInterface<DonationDistribution> donationDistribution) {
        DataForEvent eventData = new DataForEvent();
        DataForVounteer volunteerData = new DataForVounteer();

        this.eventList = eventList;
        volunteerList = volunteerData.getVolunteerList();
        this.donationDistribution = donationDistribution;
        boolean continueSystem = true;

        while (continueSystem) {
            int choose;

            while (true) {
                displayEventMenu();
                String input = scanner.nextLine();
                if (checkIsValidDigitNumber(input)) {
                    choose = Integer.parseInt(input);
                    if (choose > 0 && choose <= 8) {
                        break;  // If successful, break the loop
                    } else {
                        System.out.println("Invalid input! Please enter a valid integer. Re-enter : ");
                    }
                } else {
                    System.out.println("Please Enter A Valid Integer !!");
                }
            }

            switch (choose) {
                case 1:
                    addEvent(scanner, formatter, now.format(formatter));
                    break;
                case 2:
                    removeEvent(eventList);
                    break;
                case 3:
                    searchEvent(display.displayAskForSearch());
                    break;
                case 4:
                    editEvent();
                    break;
                case 5:
                    display.displayEventInfo(eventList);
                    break;
                case 6:
                    filterEvent();
                    break;
                case 7:
                    summaryReport();
                    break;
                case 8:
                    break;

            }//switch

            // Prompt the user
            System.out.print("Do You Want To End ?(Press 'Y' to End/Else will continue) :");
            String input = scanner.nextLine();
            continueSystem = !checkInputCharacter(input);

        }//while 
    }

    public static void addEvent(Scanner scanner, DateTimeFormatter formatter, String registerDate) {
        String decription = null;
        boolean isMerge = false;

        ///////////Get Event Name
        eventInfo.setName(getNameForEvent());

        ///////////Get Date
        getDateForEvent();

        ///////////Get Description
        while (true) {
            System.out.print("Enter Description For the Event (max 50 characters): ");
            decription = scanner.nextLine();

            if (checkInputlenght(decription, 50)) {
                eventInfo.setDescription(date);
                break;
            } else {
                System.out.println("Over length !");
            }
        }

        ///////////Get Volunteer 5
        eventInfo.setVolunteer(getVolunteerInTheEvent());

        ///////////Get Distribution
        eventInfo.setDistribution(getDistribution());

        String formatedEventID = String.format("E%04d", eventId);
        //format the Event Id 
        while (checkEventId(formatedEventID)) {
            eventId++;
            formatedEventID = String.format("E%04d", eventId);
        }

        eventInfo.setEventId(formatedEventID);
        eventInfo.setDateRegistered(registerDate);

        checkIfMerge(eventInfo.getDate(), eventInfo.getDistribution());
        eventList.add(eventInfo);
        System.out.println();
        display.displayEventInfo(eventList);
    }

    public static void removeEvent(SortedListInterface<EventInfo> eventList) {
        displayEventInfo(eventList);
        System.out.print("Enter The EventID You Want To Remove :");
        String idToRemove = scanner.nextLine();

        boolean removeEvent = eventList.remove(new EventInfo(idToRemove, null, null, null, null, null, null));

        if (!removeEvent) {
            System.out.println("Event In The List After Remove :\nNo Record In The List ->>>>");
        } else {
            System.out.println("Event In The List After Remove :");
            displayEventInfo(eventList);
        }
    }

    private static void editEvent() {
        String input;
        String eventId;
        EventInfo oldEventList;

        boolean editFinish = false;
        String newInput;

        display.displayEventInfo(eventList);
        while (true) {
            System.out.print("Enter The Id You Edit : ");
            eventId = scanner.nextLine();

            for (EventInfo event : eventList) {
                if (event.getEventId().equalsIgnoreCase(eventId)) {
                    oldEventList = event;
                    display.displayEditMenu();
                    String choose = scanner.nextLine();
                    if (checkIsValidDigitNumber(choose) && choose.length() == 1) {

                        switch (Integer.parseInt(choose)) {
                            case 1:
                                newInput = getNameForEvent();
                                event.setName(newInput);
                                break;
                            case 2:
                                getDateForEvent();
                                event.setDate(date);
                                break;
                            case 3:
                                newInput = getVolunteerInTheEvent();
                                event.setVolunteer(newInput);
                                break;
                            case 4:
                                newInput = getDistribution();
                                event.setVolunteer(newInput);
                                break;
                            default:
                                throw new AssertionError();
                        }
                        if (!editFinish) {
                            System.out.println("Sure To Edit ? (Y/other will cancel) : ");
                            String confirmation = scanner.nextLine();
                            if (confirmation.length() == 1 && confirmation.equalsIgnoreCase("y")) {
                                editFinish = true;
                                eventList.amend(oldEventList, event);
                            } else {
                                System.out.println("Cancel Edition ... ");
                            }
                        }

                    } else {
                        System.out.println("Please Enter Within The Range. Re-enter : ");

                    }
                }
            }
            if (editFinish) {
                System.out.println("Edited To : ");
                display.displayEventInfo(eventList);
                break;
            }

        }

    }

    public static void searchEvent(String input) {
        SortedListInterface<EventInfo> foundEvent = eventList.search(new EventInfo(input, input, input, input, input, input, input));

        if (!foundEvent.isEmpty()) {
            display.displayEventDetail(foundEvent);
        } else {
            System.out.println("No Value Found In The List ->>>");
        }
    }

    public static void filterEvent() {
        display.displayAskForFilter();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        String title = "";
        SortedListInterface<EventInfo> info = new SortedDoublyLinkedList<>();

        while (true) {
            String category = scanner.nextLine();

            if (checkIsValidDigitNumber(category)) {
                switch (category) {
                    case "1":
                        // Date
                        while (true) {
                            System.out.print("Enter The Year You Want: ");
                            String input = scanner.nextLine();

                            if (checkIsValidDigitNumber(input) && input.length() == 4) {
                                int inputYear = Integer.parseInt(input);
                                boolean found = false;
                                info.clear();  // Clear previous results

                                for (EventInfo event : eventList) {
                                    LocalDate eventDate = LocalDate.parse(event.getDate(), formatter);
                                    int eventYear = eventDate.getYear();
                                    if (eventYear == inputYear) {
                                        info.add(event);
                                        found = true;
                                    }
                                }

                                if (!found) {
                                    System.out.println("No events found for the year " + input);
                                } else {
                                    title = "Year " + input;
                                }

                                break;  // Exit loop if input is valid
                            } else {
                                System.out.println("Invalid input! Please enter a 4-digit number as year.");
                            }
                        }
                        break;

                    case "2":
                        // Volunteer
                        System.out.print("Enter Volunteer You Want: ");
                        String volunteerInput = scanner.nextLine();
                        info.clear();  // Clear previous results

                        if (checkVolunteerDuplicate(volunteerInput, volunteerList)) {
                            boolean found = false;

                            for (EventInfo event : eventList) {
                                String[] volunteers = event.getVolunteer().split(",");
                                for (String checkVolunteer : volunteers) {
                                    if (checkVolunteer.trim().equalsIgnoreCase(volunteerInput.trim())) {
                                        info.add(event);
                                        found = true;
                                    }
                                }
                            }

                            if (!found) {
                                System.out.println("No events found for volunteer " + volunteerInput);
                            } else {
                                title = "Volunteer " + volunteerInput;
                            }
                        }
                        break;

                    case "3":
                        // Distribution
                        System.out.print("Enter Distribution You Want: ");
                        String distributionInput = scanner.nextLine();
                        info.clear();  // Clear previous results

                        boolean found = false;
                        for (EventInfo event : eventList) {
                            if (event.getDistribution().equalsIgnoreCase(distributionInput)) {
                                info.add(event);
                                found = true;
                            }
                        }

                        if (!found) {
                            System.out.println("No events found for distribution " + distributionInput);
                        } else {
                            title = "Distribution " + distributionInput;
                        }
                        break;

                    default:
                        System.out.println("Invalid category. Please enter 1, 2, or 3.");
                        continue;  // Prompt user again for a valid category
                }

                // After processing, display filtered results
                display.displayFilter(info, title);
                break;  // Exit outer loop after processing
            } else {
                System.out.println("Invalid category! Please enter a valid digit number.");
            }
        }
    }

    public static void summaryReport() {
        int[] countNumberOfMonthFood = new int[12];
        int[] countNumberOfMonthItem = new int[12];
        int[] countNumberOfMonthCash = new int[12];
        String reportType = "";
        while (true) {
            display.displayAskForReportType();
            reportType = scanner.nextLine();
            if (!checkIsValidDigitNumber(reportType)) {
                System.out.println("Please Enter An Integer Number !");
            } else {
                break;
            }
        }

        SortedListInterface<EventInfo> eventInfoForSummary = new SortedDoublyLinkedList<>();
        String inputYear;
        int[] countNumberOfMonth = new int[12];
        while (true) {
            System.out.print("Enter The Year You Want : ");
            inputYear = scanner.nextLine();

            if (checkIsValidDigitNumber(inputYear) && inputYear.length() == 4) {
                break;  // Exit loop if input is valid
            } else {
                System.out.print("Invalid input! Please enter a 4-digit number as year.");
            }
        }

        for (EventInfo event : eventList) {
            String checkEventDate = event.getDate();
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
            LocalDate date = LocalDate.parse(checkEventDate, formatter);
            int year = date.getYear();
            int month = date.getMonthValue();

            if (year == Integer.parseInt(inputYear)) {
                eventInfoForSummary.add(event);
                for (int i = 0; i < month; i++) {
                    if (i == month - 1) {
                        countNumberOfMonth[i]++;
                        switch (event.getDistribution().toLowerCase()) {
                            case "item":
                                countNumberOfMonthItem[i]++;
                                break;
                            case "cash":
                                countNumberOfMonthCash[i]++;
                                break;
                            case "food":
                                countNumberOfMonthFood[i]++;
                                break;
                            default:
                                // Handle cases where the distribution type is not recognized, if needed
                                break;
                        }
                    }
                }
            }

        }
        int report = Integer.parseInt(reportType);
        if (report > 0 && report <= 2) {
            switch (report) {
                case 1:
                    summaryWithoutDistribution(countNumberOfMonth, eventList, inputYear);
                    break;
                case 2:
                    summaryWithDistribution(countNumberOfMonthFood, countNumberOfMonthItem, countNumberOfMonthCash, eventList, inputYear);
                    break;
            }
        }

    }

    public static void summaryWithoutDistribution(int[] countNumberOfMonth, SortedListInterface<EventInfo> eventInfoForSummary, String inputYear) {

        // Initialize variables to find lowest and highest months
        int lowestMonth = 0; // To store the index of the month with the lowest events
        int highestMonth = 0; // To store the index of the month with the highest events
        int lowestMonthCount = Integer.MAX_VALUE; // To track the lowest event count
        int highestMonthCount = Integer.MIN_VALUE; // To track the highest event count

        // Determine the highest and lowest months
        for (int i = 0; i < countNumberOfMonth.length; i++) {
            int numberOfEvents = countNumberOfMonth[i];
            if (numberOfEvents > highestMonthCount) {
                highestMonthCount = numberOfEvents;
                highestMonth = i; // Store the index of the month
            }
            if (numberOfEvents < lowestMonthCount) {
                lowestMonthCount = numberOfEvents;
                lowestMonth = i; // Store the index of the month
            }
        }

        display.displaySummaryReportWithoutDistribution(eventInfoForSummary, inputYear, determinMonth(highestMonth), determinMonth(lowestMonth));
        display.displayChart(countNumberOfMonth);
    }

    public static void summaryWithDistribution(int[] countNumberOfMonthFood, int[] countNumberOfMonthItem, int[] countNumberOfMonthCash, SortedListInterface<EventInfo> eventInfoForSummary, String inputYear) {
        // Display the vertical bar chart
        System.out.println("Monthly Summary for " + inputYear);

        //Calulate total for food, item and cash
        int totalFood = 0;
        int totalItem = 0;
        int totalCash = 0;

        for (int count : countNumberOfMonthFood) {
            totalFood += count;
        }
        for (int count : countNumberOfMonthItem) {
            totalItem += count;
        }
        for (int count : countNumberOfMonthCash) {
            totalCash += count;
        }
        display.displaySummaryReportWithDistribution(eventList, totalFood, totalItem, totalCash);
        display.displayBarChart(countNumberOfMonthItem, countNumberOfMonthFood, countNumberOfMonthCash);
    }

    public static boolean checkInputCharacter(String input) {
        // Check if the input has exactly one character
        if (input.length() == 1) {
            if (input.equals("y") || input.equals("Y")) {
                return true;
            }
        }
        return false;
    }

    public static boolean checkInputlenght(String input, int inputLenght) {
        // Check if the input has exactly one character
        if (input.length() <= inputLenght) {
            return true;
        }
        System.out.println("Input too long. Please enter up to " + inputLenght + " characters.");
        return false;
    }

    public static boolean checkEventId(String eventId) {
        boolean found = false;
        for (EventInfo event : eventList) {
            if (event.getEventId().equalsIgnoreCase(eventId)) {
                found = true;
            }
        }
        return found;
    }

    public static boolean checkVolunteerDuplicate(String newVolunteer, SortedListInterface<VolunteerInfo> volunteerInTheEvent) {
        boolean isDuplicate = false;

        for (VolunteerInfo volunteer : volunteerInTheEvent) {
            if (volunteer.getName().equalsIgnoreCase(newVolunteer)) {
                isDuplicate = true;
            }
        }

        return isDuplicate;
    }

    public static boolean checkVolunteerOverlap(String dateForEvent, String newVolunteer) {
        boolean volunteerOverlap = false;

        for (EventInfo event : eventList) {
            if (event.getDate().equalsIgnoreCase(dateForEvent)) {
                String[] volunteer = event.getVolunteer().split(",");
                for (String checkVolunteer : volunteer) {
                    if (checkVolunteer.equalsIgnoreCase(newVolunteer)) {
                        System.out.println();
                        System.out.println(event);
                        System.out.println();
                        volunteerOverlap = true;
                    }
                }
            }
        }

        return volunteerOverlap;
    }

    public static boolean checkDateBefore(String newDateEntry, LocalDate currentDate) {
        try {
            // Parse the String into a LocalDate
            LocalDate date = LocalDate.parse(newDateEntry, DateTimeFormatter.ofPattern("dd-MM-yyyy"));

            // Return true if the date is before the current date, otherwise false
            return date.isBefore(currentDate);
        } catch (DateTimeParseException e) {
            // Handle the case where the date string is not in the expected format
            System.out.println("Invalid date format. Please use 'dd-MM-yyyy'.");
            return false;
        }
    }

    private static boolean checkIsValidDigitNumber(String input) {
        return input.chars().allMatch(Character::isDigit);
    }

    private static void checkIfMerge(String dateForEvent, String distribution) {
        boolean isMerge = false;
        for (EventInfo event : eventList) {
            if (event.getDate().equalsIgnoreCase(dateForEvent)) {
                if (event.getDistribution().equalsIgnoreCase(distribution)) {
                    System.out.println(event);
                    System.out.println("Do You Want To Merge The Event? (Y/Other Will Be No): ");
                    String input = scanner.nextLine();
                    if (checkInputCharacter(input)) {
                        // Update eventInfo fields to prepare for merging
                        eventInfo.setName(eventInfo.getName() + " & " + event.getName());
                        eventInfo.setDateRegistered(eventInfo.getDateRegistered() != null ? eventInfo.getDateRegistered() : event.getDateRegistered());
                        eventInfo.setDescription(eventInfo.getDescription() + " " + event.getDescription());
                        eventInfo.setVolunteer(eventInfo.getVolunteer() + "," + event.getVolunteer());

                        isMerge = eventList.merge(event, eventInfo);
                        break;
                    }
                }
            }
        }
    }

    public static String getDistribution() {
        boolean found = false;
        String distribution="";
        while (true) {

            display.displayDistributionInfo(donationDistribution);
            String choice = scanner.nextLine();

            for (DonationDistribution checkDistributionId : donationDistribution) {
                if (checkDistributionId.getDistributionID().equalsIgnoreCase(choice)) {
                    distribution= checkDistributionId.getDistributeCategory();
                    checkDistributionId.setDateDistributed(date);
                    found = true;
                }
            }
            if (!found) {
                System.out.println("Please Enter Valid Distribution Id !!!");
            } else {
                System.out.println("Found Distribution Id.");
                break;
            }
        }
        
        return distribution;
    }

    private static String getVolunteerInTheEvent() {
        String volunteerName = null;
        int numberOfVolunteer = 0;
        displayVolunteerInfo(volunteerList, eventList, date);
        String volunteerNameListInTheEvent = "";
        SortedListInterface<VolunteerInfo> volunteerInTheEvent = new SortedDoublyLinkedList<>();

        while (true) {
            boolean correctInput = false;
            while (!correctInput) {
                System.out.print("Enter Name For the Volunteer Participating In The Event: ");
                volunteerName = scanner.nextLine().trim();
                boolean volunteerFound = false;

                if (volunteerList.isEmpty()) {
                    System.out.println("No volunteers are currently in the list.");
                } else if (!checkVolunteerOverlap(date, volunteerName)) {
                    if (!checkVolunteerDuplicate(volunteerName, volunteerInTheEvent)) {
                        for (VolunteerInfo volunteer : volunteerList) {
                            if (volunteer.getName().equalsIgnoreCase(volunteerName)) {  // Assuming `getName()` exists in `VolunteerInfo`
                                System.out.print("Volunteer " + volunteerName + " is in the list. Have Any More Volunteers To Add? (Y to Continue): ");
                                volunteerFound = true;
                                volunteerInTheEvent.add(new VolunteerInfo("", volunteerName));  // Assuming the constructor takes an empty string and name
                                numberOfVolunteer++;
                                correctInput = true;
                                break;  // Exit the loop since we've found the volunteer
                            }
                        }
                        if (!volunteerFound) {
                            System.out.println("Volunteer Not Found. Please Re-Enter Again.");
                        }
                    } else {
                        System.out.println("Volunteer Duplicate In The List !!");
                    }
                } else {
                    System.out.println("Volunteer Have Attend Other Event At The Same Day");
                }
            }//while
            String input = scanner.nextLine();
            if (!checkInputCharacter(input)) { // exit the loop 
                int counter = 1;
                for (VolunteerInfo convertToString : volunteerInTheEvent) {
                    if (!convertToString.toString().isBlank() && counter < numberOfVolunteer) {
                        volunteerNameListInTheEvent += convertToString + ",";
                        counter++;
                    } else {
                        volunteerNameListInTheEvent += convertToString;
                    }
                }//for
                System.out.println(volunteerNameListInTheEvent);

                break;
            }//if
        }//while

        return volunteerNameListInTheEvent;
    }

    private static void getDateForEvent() {
        while (true) {
            System.out.print("Enter a date (dd-MM-yyyy) : ");
            date = scanner.nextLine();
            try {
                LocalDate dateChecker = LocalDate.parse(date, formatter);
                if (!checkDateBefore(date, LocalDate.now())) {
                    System.out.println("You entered: " + dateChecker);
                    eventInfo.setDate(date);
                    break;
                } else {
                    System.out.println("No Before Date Is Allow ! !");
                }
            } catch (DateTimeParseException e) {
                System.out.println("Invalid date format. Please try again.");
            }

        }
    }

    private static String getNameForEvent() {
        String name;
        while (true) {
            System.out.print("Enter The Event Name You Want To Add(max 20 characters) :");
            name = scanner.nextLine();

            if (checkInputlenght(name, 20)&&!name.isBlank()) {
                break;
            }
        }

        return name;
    }

    private static String determinMonth(int month) {
        switch (month + 1) {
            case 1:
                return "January";

            case 2:
                return "February";

            case 3:
                return "March";

            case 4:
                return "April";

            case 5:
                return "May";

            case 6:
                return "June";

            case 7:
                return "July";

            case 8:
                return "August";

            case 9:
                return "September";

            case 10:
                return "October";

            case 11:
                return "November";

            case 12:
                return "December";

            default:
                return "Invalid month";

        }
    }

}
