/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Dao;

import entity.EventInfo;
import adt.SortedDoublyLinkedList;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import adt.SortedListInterface;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

/**
 *
 * @author Loy Ying Zheng
 */
public class DataForEvent {

    public static SortedListInterface<EventInfo> eventList;

    public static void DataForEvent() {
        // Initialize the event list
        eventList = new SortedDoublyLinkedList<>();

        // Get the current date and time
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");

        // Add 20 EventInfo objects to the list
        eventList.add(new EventInfo("E0000", "Event1", "05-01-2025", now.format(formatter), null, "Ali", "item"));
        eventList.add(new EventInfo("E0001", "Event2", "15-01-2025", now.format(formatter), null, "Sara", "food"));
        eventList.add(new EventInfo("E0002", "Event3", "25-01-2025", now.format(formatter), null, "John", "cash"));
        eventList.add(new EventInfo("E0003", "Event4", "01-02-2025", now.format(formatter), null, "Lina", "item"));
        eventList.add(new EventInfo("E0004", "Event5", "10-02-2025", now.format(formatter), null, "Omar", "food"));
        eventList.add(new EventInfo("E0005", "Event6", "18-02-2025", now.format(formatter), null, "Zara", "cash"));
        eventList.add(new EventInfo("E0006", "Event7", "28-02-2025", now.format(formatter), null, "David", "item"));
        eventList.add(new EventInfo("E0007", "Event8", "03-03-2025", now.format(formatter), null, "Nina", "food"));
        eventList.add(new EventInfo("E0008", "Event9", "10-03-2025", now.format(formatter), null, "Sam", "cash"));
        eventList.add(new EventInfo("E0009", "Event10", "15-03-2025", now.format(formatter), null, "Emma", "item"));
        eventList.add(new EventInfo("E0010", "Event11", "22-03-2025", now.format(formatter), null, "Liam", "food"));
        eventList.add(new EventInfo("E0011", "Event12", "28-03-2025", now.format(formatter), null, "Noah", "cash"));
        eventList.add(new EventInfo("E0012", "Event13", "02-04-2025", now.format(formatter), null, "Sophia", "item"));
        eventList.add(new EventInfo("E0013", "Event14", "09-04-2025", now.format(formatter), null, "Isabella", "food"));
        eventList.add(new EventInfo("E0014", "Event15", "15-04-2025", now.format(formatter), null, "Mason", "cash"));
        eventList.add(new EventInfo("E0015", "Event16", "20-04-2025", now.format(formatter), null, "Ethan", "item"));
        eventList.add(new EventInfo("E0016", "Event17", "25-04-2025", now.format(formatter), null, "Olivia", "food"));
        eventList.add(new EventInfo("E0017", "Event18", "29-04-2025", now.format(formatter), null, "Ava", "cash"));
        eventList.add(new EventInfo("E0018", "Event19", "05-01-2025", now.format(formatter), null, "James", "item"));
        eventList.add(new EventInfo("E0019", "Event20", "10-01-2025", now.format(formatter), null, "Benjamin", "food"));

        List<String> names = Arrays.asList("Ali", "Sara", "John", "Lina", "Omar", "Zara", "David", "Nina", "Sam", "Emma", "Liam", "Noah", "Sophia", "Isabella", "Mason", "Ethan", "Olivia", "Ava", "James", "Benjamin");
        List<String> itemTypes = Arrays.asList("Item", "Food", "Cash");

        Random random = new Random();

        // Adding 80 more events with random names, dates, and item types
        for (int i = 20; i < 100; i++) {
            String eventId = String.format("E%04d", i);
            String eventName = "Event" + (i + 1);
            String eventDate = now.plusDays(random.nextInt(1000)).format(formatter);
            int numberOfNames = 1 + random.nextInt(4);  // Random number of names between 1 and 4

            StringBuilder eventNames = new StringBuilder();
            for (int j = 0; j < numberOfNames; j++) {
                if (j > 0) {
                    eventNames.append(", ");
                }
                eventNames.append(names.get(random.nextInt(names.size())));
            }

            // Randomly select an item type
            String itemType = itemTypes.get(random.nextInt(itemTypes.size()));

            // Create a new EventInfo object and add it to the list
            eventList.add(new EventInfo(eventId, eventName, eventDate, now.format(formatter), null, eventNames.toString(), itemType));
        }

    }

    public SortedListInterface<EventInfo> getEventList() {
        DataForEvent();
        return eventList;
    }
}
