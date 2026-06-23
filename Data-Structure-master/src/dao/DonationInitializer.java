/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Dao;


import adt.SortedDoublyLinkedList;
import adt.SortedListInterface;
import entity.DonationInfo;
import entity.Donor;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 *
 * @author Barry
 */
public class DonationInitializer {

    private static DonationInitializer instance;
    private SortedListInterface<DonationInfo> donationList;
    private SortedListInterface<Donor> donorList;
    private static final SimpleDateFormat DATE_FORMAT = new SimpleDateFormat("dd-MM-yyyy");

    public DonationInitializer() {
        donationList = new SortedDoublyLinkedList<>();
    }

    public static DonationInitializer getInstance() {
        if (instance == null) {
            instance = new DonationInitializer();
        }
        return instance;
    }

        public SortedListInterface<DonationInfo> getDonationList() {
        
        
        donationList.add(new DonationInfo("DI0001", "Cash", "Cash", "RM10000", "00-00-0000", "0", "Delivered", "D0012", "10-09-2024"));
        donationList.add(new DonationInfo("DI0002", "Food", "Condiments", "100", "27-09-2024", "Valid", "Pending", "D0011", "28-08-2024"));
        donationList.add(new DonationInfo("DI0003", "Food", "Powered Milk", "100", "24-05-2025", "Valid", "Pending", "D0012", "10-09-2024"));
        donationList.add(new DonationInfo("DI0004", "Food", "Boxed Meal", "640", "27-09-2025", "Valid", "Delivered", "D0003", "28-01-2023"));
        donationList.add(new DonationInfo("DI0005", "Cash", "Cash", "RM100", "00-00-0000", "0", "Pending", "D0002", "15-02-2024"));
        donationList.add(new DonationInfo("DI0006", "Item", "Books", "20", "00-00-0000", "0", "Delivered", "D0019", "01-04-2025"));
        donationList.add(new DonationInfo("DI0007", "Item", "Clothes", "500", "00-00-0000", "0", "Pending", "D0009", "01-06-2024"));
        donationList.add(new DonationInfo("DI0008", "Food", "Canned Goods", "320", "15-08-2025", "Valid", "Delivered", "D0004", "05-01-2024"));
        donationList.add(new DonationInfo("DI0009", "Cash", "Cash", "RM60", "00-00-0000", "0", "Delivered", "D0007", "01-06-2024"));
        donationList.add(new DonationInfo("DI0010", "Food", "Boxed Meal", "RM1000", "08-12-2025", "Valid", "Pending", "D0008", "30-05-2024"));
        donationList.add(new DonationInfo("DI0011", "Cash", "Cash", "RM5", "00-00-0000", "0", "Delivered", "D0018", "20-03-2025"));
        donationList.add(new DonationInfo("DI0012", "Item", "Blankets", "1000", "00-00-0000", "0", "Pending", "D0020", "15-05-2025"));
        donationList.add(new DonationInfo("DI0013", "Item", "Toys", "100", "00-00-0000", "0", "Pending", "D0016", "30-01-2025"));
        donationList.add(new DonationInfo("DI0014", "Cash", "Cash", "RM10000", "00-00-0000", "0", "Pending", "D0017", "10-02-2025"));
        donationList.add(new DonationInfo("DI0015", "Food", "Dry Goods", "RM1000", "19-12-2028", "Valid", "Delivered", "D0006", "10-03-2024"));
        donationList.add(new DonationInfo("DI0016", "Item", "Furniture", "10", "00-00-0000", "0", "Delivered", "D0001", "01-01-2023"));
        donationList.add(new DonationInfo("DI0017", "Cash", "Cash", "RM500", "00-00-0000", "0", "Pending", "D0011", "10-02-2025"));
        donationList.add(new DonationInfo("DI0018", "Cash", "Cash", "RM30", "00-00-0000", "0", "Delivered", "D0012", "10-09-2024"));
        donationList.add(new DonationInfo("DI0019", "Food", "Snacks", "2000", "12-12-2030", "Valid", "Pending", "D0014", "05-11-2024"));
        donationList.add(new DonationInfo("DI0020", "Item", "Electronics", "20", "00-00-0000", "0", "Delivered", "D0001", "01-01-2023"));
        donationList.add(new DonationInfo("DI0021","Cash", "Cash", "RM1000", "00-00-0000", "0", "Delivered", "D0005", "15-02-2024"));
        return (SortedDoublyLinkedList<DonationInfo>) donationList;
    }
    
    private Date parseDate(String dateString) {
        try {
            return DATE_FORMAT.parse(dateString);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
}
