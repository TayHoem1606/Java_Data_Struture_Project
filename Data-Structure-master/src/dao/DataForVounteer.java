/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Dao;

import adt.SortedDoublyLinkedList;
import entity.VolunteerInfo;
import adt.SortedListInterface;

/**
 *
 * @author Loy Ying Zheng
 */
public class DataForVounteer{
     public static SortedListInterface<VolunteerInfo> volunteerList;
     
      public static void DataForVounteer()  {
              // Initialize the volunteer list
        volunteerList = new SortedDoublyLinkedList<>();

        // Add 20 VolunteerInfo objects to the list
        volunteerList.add(new VolunteerInfo("V0000", "Ali"));
        volunteerList.add(new VolunteerInfo("V0001", "Sara"));
        volunteerList.add(new VolunteerInfo("V0002", "John"));
        volunteerList.add(new VolunteerInfo("V0003", "Lina"));
        volunteerList.add(new VolunteerInfo("V0004", "Omar"));
        volunteerList.add(new VolunteerInfo("V0005", "Zara"));
        volunteerList.add(new VolunteerInfo("V0006", "David"));
        volunteerList.add(new VolunteerInfo("V0007", "Nina"));
        volunteerList.add(new VolunteerInfo("V0008", "Sam"));
        volunteerList.add(new VolunteerInfo("V0009", "Emma"));
        volunteerList.add(new VolunteerInfo("V0010", "Liam"));
        volunteerList.add(new VolunteerInfo("V0011", "Noah"));
        volunteerList.add(new VolunteerInfo("V0012", "Sophia"));
        volunteerList.add(new VolunteerInfo("V0013", "Isabella"));
        volunteerList.add(new VolunteerInfo("V0014", "Mason"));
        volunteerList.add(new VolunteerInfo("V0015", "Ethan"));
        volunteerList.add(new VolunteerInfo("V0016", "Olivia"));
        volunteerList.add(new VolunteerInfo("V0017", "Ava"));
        volunteerList.add(new VolunteerInfo("V0018", "James"));
        volunteerList.add(new VolunteerInfo("V0019", "Benjamin"));
    }

    public SortedListInterface<VolunteerInfo> getVolunteerList() {
        DataForVounteer();
        return volunteerList;
    }
}

