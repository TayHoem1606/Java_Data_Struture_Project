/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Dao;

import entity.Donor;
import adt.SortedDoublyLinkedList;
import adt.SortedListInterface;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 *
 * @author Acer
 */
public class DonorInitializer {
    private static DonorInitializer instance;
    private static final SimpleDateFormat DATE_FORMAT = new SimpleDateFormat("dd-MM-yyyy");

    private DonorInitializer() {}

    public static DonorInitializer getInstance() {
        if (instance == null) {
            instance = new DonorInitializer();
        }
        return instance;
    }

    public SortedListInterface<Donor> getDonorList() {
        SortedListInterface<Donor> donorList = new SortedDoublyLinkedList<>();

        donorList.add(new Donor("D0001", "John Doe", "-", "012-3456789", "123 Elm Street", "Individual", "01-01-2023"));
        donorList.add(new Donor("D0002", "Jane Smith", "Tech Solutions PLC", "013-9876543", "456 Oak Avenue", "Organization", "15-01-2023"));
        donorList.add(new Donor("D0003", "Acme Corp", "Acme Corp", "014-1234567", "789 Pine Road", "Organization", "28-01-2023"));
        donorList.add(new Donor("D0004", "Alice Johnson", "-", "015-7654321", "321 Maple Drive", "Individual","05-01-2024"));
        donorList.add(new Donor("D0005", "Bob Brown", "Future Solutions PLC", "016-5432109", "654 Cedar Lane", "Organization", "15-02-2024"));
        donorList.add(new Donor("D0006", "Clara Davis", "-", "017-6543210", "987 Birch Avenue", "Individual", "10-03-2024"));
        donorList.add(new Donor("D0007", "David Wilson", "Global Ventures Ltd.", "018-5432109", "135 Oak Street", "Organization", "20-04-2024"));
        donorList.add(new Donor("D0008", "Eva Roberts", "-", "019-4321098", "246 Maple Drive", "Individual","30-05-2024"));
        donorList.add(new Donor("D0009", "Frank Taylor", "Elite Technologies Group", "020-3210987", "357 Pine Road", "Organization", "01-06-2024"));
        donorList.add(new Donor("D0010", "Grace Lewis", "-", "021-2109876", "468 Cedar Lane", "Individual", "15-07-2024"));
        donorList.add(new Donor("D0011", "Henry Clark", "Strategic Solutions Associates", "022-1098765", "579 Elm Street", "Organization", "28-08-2024"));
        donorList.add(new Donor("D0012", "Ivy Martinez", "-", "023-0987654", "680 Oak Avenue", "Individual", "10-09-2024"));
        donorList.add(new Donor("D0013", "Jack Young", "Visionary Technologies Associates", "024-9876543", "791 Maple Drive", "Organization", "20-10-2024"));
        donorList.add(new Donor("D0014", "Kathy Hall", "-", "025-8765432", "902 Pine Road", "Individual", "05-11-2024"));
        donorList.add(new Donor("D0015", "Larry Allen", "NextGen Services Inc.", "026-7654321", "113 Cedar Lane", "Organization", "15-12-2024"));
        donorList.add(new Donor("D0016", "Mia Scott", "-", "027-6543210", "224 Elm Street", "Individual","30-01-2025"));
        donorList.add(new Donor("D0017", "Nina Adams", "Visionary Solutions Inc.", "028-5432109", "335 Oak Avenue", "Organization", "10-02-2025"));
        donorList.add(new Donor("D0018", "Oscar Baker", "-", "029-4321098", "446 Maple Drive", "Individual", "20-03-2025"));
        donorList.add(new Donor("D0019", "Paula Nelson", "Global Ventures Ltd.", "030-3210987", "557 Pine Road", "Organization", "01-04-2025"));
        donorList.add(new Donor("D0020", "Quincy Hill", "-", "031-2109876", "668 Cedar Lane", "Individual", "15-05-2025"));

        return (SortedDoublyLinkedList<Donor>) donorList;
    }

    private Date parseDate(String dateString) {
        try {
            return DATE_FORMAT.parse(dateString);
        } catch (ParseException e) {
            e.printStackTrace();
            return null;
        }
    }
}
