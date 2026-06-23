/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package control;


import boundary.MainSystemUI;
import utility.ConsoleScreenCleaner;
import adt.SortedDoublyLinkedList;
import adt.SortedListInterface;
import Dao.DoneeInitializer;
import Dao.DonorInitializer;
import Dao.DataForDonationDistribution;
import Dao.DataForEvent;
import Dao.DonationInitializer;
import entity.DonationInfo;
import entity.Donee;
import entity.Donor;
import entity.DonationDistribution;
import entity.EventInfo;
import entity.VolunteerInfo;


public class MainSystem {
    //Main System - combine all subsystem into a place for easy to call and link with each other

    SortedListInterface<Donor> donors = new SortedDoublyLinkedList<>();
    SortedListInterface<DonationInfo> donations = new SortedDoublyLinkedList<>();
    SortedListInterface<Donee> donees = new SortedDoublyLinkedList<>();
    SortedListInterface<DonationDistribution> donationDistributionsList = new SortedDoublyLinkedList<>();
    SortedListInterface<EventInfo> eventList = new SortedDoublyLinkedList<>();
    SortedListInterface<VolunteerInfo> valunteerList = new SortedDoublyLinkedList<>();
    DataForDonationDistribution distributionData = new DataForDonationDistribution();
    DataForEvent eventData = new DataForEvent();
    MainSystemUI mainUI = new MainSystemUI();

    public MainSystem() {
        donors = DonorInitializer.getInstance().getDonorList();
        donees = DoneeInitializer.initializeDonees();
        donations = DonationInitializer.getInstance().getDonationList();
        eventList = eventData.getEventList();
        donationDistributionsList = distributionData.getDonationDistributionList(eventList, donees);
    }

    public static void main(String[] args) {
        MainSystem mainSystem = new MainSystem();
        mainSystem.mainMenu(mainSystem.getDonors(), mainSystem.getDonees(), mainSystem.getDonations(), mainSystem.getDonationDistributions(), mainSystem.getEventInfoList());
    }

    public void mainMenu(SortedListInterface<Donor> donors, SortedListInterface<Donee> donees, SortedListInterface<DonationInfo> donations, SortedListInterface<DonationDistribution> donationDistributions, SortedListInterface<EventInfo> eventList) {
        int mainOptions;
        DoneeSystem doneeSystem = new DoneeSystem();
        EventSystem eventSytem = new EventSystem();
        DonationDistributionMenuDriver donationSystem = new DonationDistributionMenuDriver();
        AddDonor donorSystem = new AddDonor();
        DonationMaintenance donationMaintenance = new DonationMaintenance();
        
        
        do {
            mainOptions = mainUI.MainSystemMenu();
            switch (mainOptions) {
                case 1: //Donor
                {
                    ConsoleScreenCleaner.clearScreen();
                    donorSystem.runDonor(donors, donations);
                }
                break;
                case 2://Donations
                {
                    ConsoleScreenCleaner.clearScreen();
                    donationMaintenance.runDonation();
                }
                break;
                case 3://Donation Distribute
                {
                    ConsoleScreenCleaner.clearScreen();
                    donationSystem.runDistribution(donationDistributionsList, donations, eventList, donees);
                }
                break;
                case 4: //Donee
                {
                    ConsoleScreenCleaner.clearScreen();
                    doneeSystem.runDoneeSystem(doneeSystem, donees, donationDistributions);
                }
                break;
                case 5: //Event
                {
                    ConsoleScreenCleaner.clearScreen();
                    eventSytem.runEvent(eventList, donationDistributions);
                }
                break;
                case 6: //End
                {
                    mainUI.mainSystemEnd();
                }
                break;
                default:
                    System.out.println("              Please enter 1 to 6");
                    break;
            }
        } while (mainOptions != 6);
    }

    public SortedListInterface<Donor> getDonors() {
        return donors;
    }

    public SortedListInterface<DonationInfo> getDonations() {
        return donations;
    }

    public SortedListInterface<Donee> getDonees() {
        return donees;
    }

    public SortedListInterface<DonationDistribution> getDonationDistributions() {
        return donationDistributionsList;
    }

    public SortedListInterface<EventInfo> getEventInfoList() {
        return eventList;
    }

    public SortedListInterface<VolunteerInfo> getValunteerList() {
        return valunteerList;
    }

}
