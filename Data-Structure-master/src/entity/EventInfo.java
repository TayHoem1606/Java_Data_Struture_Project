/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entity;

import adt.SortedDoublyLinkedList;
import adt.SortedListInterface;
import com.sun.java.accessibility.util.EventID;
import java.util.Comparator;
import java.util.Objects;

/**
 *
 * @author Loy Ying Zheng
 */
public class EventInfo implements Comparable<EventInfo> {

    private String eventId;
    private String name;
    private String date;
    private String dateRegistered;
    private String description;
    private String volunteer;
    private String distribution;
    private SortedListInterface<VolunteerInfo> volunteerList = new SortedDoublyLinkedList<>();//class
    private static SortedListInterface<DonationDistribution> donationDistribution = new SortedDoublyLinkedList<>();//class

    // Constructor
    public EventInfo(String eventId, String name, String date, String dateRegistered, String description, String volunteer, String distribution) {
        this.eventId = eventId;
        this.name = name;
        this.date = date;
        this.dateRegistered = dateRegistered;
        this.description = description;
        this.volunteer = volunteer;
        this.distribution = distribution;
    }

    public EventInfo() {
        this.eventId = null;
        this.name = null;
        this.date = null;
        this.dateRegistered = null;
        this.description = null;
        this.volunteer = null;
        this.distribution = null;
    }

    // Getters and setters
    public String getEventId() {
        return eventId;
    }

    public void setEventId(String eventId) {
        this.eventId = eventId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getDateRegistered() {
        return dateRegistered;
    }

    public void setDateRegistered(String dateRegistered) {
        this.dateRegistered = dateRegistered;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getVolunteer() {
        return volunteer;
    }

    public void setVolunteer(String volunteer) {
        this.volunteer = volunteer;
    }

    public String getDistribution() {
        return distribution;
    }

    public void setDistribution(String distribution) {
        this.distribution = distribution;
    }

    public static SortedListInterface<DonationDistribution> getDonationDistribution() {
        return donationDistribution;
    }

    public static void setDonationDistribution(SortedListInterface<DonationDistribution> donationDistribution) {
        EventInfo.donationDistribution = donationDistribution;
    }

    public SortedListInterface<VolunteerInfo> getVolunteerList() {
        return volunteerList;
    }

    public void setVolunteerList(SortedListInterface<VolunteerInfo> volunteerList) {
        this.volunteerList = volunteerList;
    }

    @Override
    public String toString() {
        if (eventId != null) {
            return "|EventID: " + eventId + "|Name: " + name + "|Date of Holding: " + date + "|Registered Date: " + dateRegistered + "|Description: " + description + "|Volunteer: " + volunteer + "|Distribution: " + distribution;
        } else {
            return null;
        }
    }

    @Override
    public int compareTo(EventInfo other) {
        // Default comparison logic: category first, then donorName

        int categoryComparison = this.eventId.compareTo(other.eventId);
        if (categoryComparison != 0) {
            return categoryComparison;
        }
        return this.date.compareTo(other.date);
    }

    public static Comparator<EventInfo> byCategoryAndName() {
        return Comparator
                .comparing(EventInfo::getEventId)
                .thenComparing(EventInfo::getDate);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        EventInfo other = (EventInfo) obj;

        //volunteer list check
        boolean volunteerChecker = false;
        if (volunteer != null && other.volunteer != null) {
            String[] volunteers = volunteer.split(",");
            String[] otherVolunteers = other.volunteer.split(",");
            for (String checkVolunteer : volunteers) {
                for (String checkOtherVolunteer : otherVolunteers) {
                    if (checkVolunteer.trim().equalsIgnoreCase(checkOtherVolunteer.trim())) {
                        volunteerChecker = true;
                        break;
                    }
                }
            }
        }

        return (eventId != null && eventId.equals(other.eventId))
                || (name != null && name.equals(other.name))
                || (date != null && date.equals(other.date))
                || (dateRegistered != null && dateRegistered.equals(other.dateRegistered))
                || (description != null && description.equals(other.description))
                || volunteerChecker
                || (distribution != null && distribution.equals(other.distribution));
    }

    @Override
    public int hashCode() {
        return Objects.hash(eventId, name, date, dateRegistered, description, volunteer, distribution);
    }

}
