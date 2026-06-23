package entity;
import adt.*;
/**
 *
 * @author Barry
 */
public class DonationInfo implements Comparable<DonationInfo> {
    private String donationId;
    private String categories;
    private String donationName;
    private String quantity;
    private String expDate;
    private String expStatus;
    private String donationStatus;
    private String donorId;
    private String dateRegistered;
    private static int idCounter = 22;
    private SortedListInterface<DonationInfo> donationList = new SortedDoublyLinkedList<>();
    
    public DonationInfo() {
        this.donationList = new SortedDoublyLinkedList<>();
    }
    
    public DonationInfo(String donationId, String categories, String donationName,
            String quantity, String expDate, String expStatus, String donationStatus,
            String donorId, String dateRegistered) {
        this.donationId = donationId;
        this.categories = categories;
        this.donationName = donationName;
        this.quantity = quantity;
        this.expDate = expDate;
        this.expStatus = expStatus;
        this.donationStatus = donationStatus;
        this.donorId = donorId;
        this.dateRegistered = dateRegistered;
    }
    
    //Use for add new donation due to donationId is auto increment
    public static DonationInfo createNewDonation(String categories, String donationName,
            String quantity, String expDate, String expStatus, String donationStatus,
            String donorId, String dateRegistered) {
        String newId = generateDonationId();
        return new DonationInfo(newId, categories, donationName, quantity,
                expDate, expStatus, donationStatus, donorId, dateRegistered);
    }
    //Use for amend existing donation
    public static DonationInfo amendDonation(String donationId, String categories,
            String donationName, String quantity, String expDate, String expStatus,
            String donationStatus, String donorId, String dateRegistered) {
        return new DonationInfo(donationId, categories, donationName, quantity,
                expDate, expStatus, donationStatus, donorId, dateRegistered);
    }
    //Auto increment donationId
    public static String generateDonationId() {
        return "DI" + String.format("%04d", idCounter++);
    }

    public String getDonationId() {
        return donationId;
    }

    public String getCategories() {
        return categories;
    }

    public String getDonationName() {
        return donationName;
    }

    public String getQuantity() {
        return quantity;
    }

    public String getExpDate() {
        return expDate;
    }

    public String getExpStatus() {
        return expStatus;
    }

    public String getDonationStatus() {
        return donationStatus;
    }

    public String getDonorId() {
        return donorId;
    }

    public String getDateRegistered() {
        return dateRegistered;
    }

    public SortedListInterface<DonationInfo> getDonationList() {
        return donationList;
    }

    public void setDonationId(String donationId) {
        this.donationId = donationId;
    }

    public void setCategories(String categories) {
        this.categories = categories;
    }

    public void setDonationName(String donationName) {
        this.donationName = donationName;
    }

    public void setQuantity(String quantity) {
        this.quantity = quantity;
    }

    public void setExpDate(String expDate) {
        this.expDate = expDate;
    }

    public void setExpStatus(String expStatus) {
        this.expStatus = expStatus;
    }

    public void setDonorId(String donorId) {
        this.donorId = donorId;
    }

    public void setDateRegistered(String dateRegistered) {
        this.dateRegistered = dateRegistered;
    }
    @Override
    public int compareTo(DonationInfo other) {
        if (this.donationId == null && other.donationId == null) {
            return 0;
        } else if (this.donationId == null) {
            return -1;
        } else if (other.donationId == null) {
            return 1;
        }
        return this.donationId.compareTo(other.donationId);
    }

    
    
    
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        DonationInfo donation = (DonationInfo) obj;

        return (this.donationId == null ? donation.donationId == null
                : this.donationId.equals(donation.donationId))
                || (this.donationName == null ? donation.donationName == null
                        : this.donationName.equals(donation.donationName))
                || (this.categories == null ? donation.categories == null
                        : this.categories.equals(donation.categories))
                || (this.quantity == null ? donation.quantity == null
                        : this.quantity.equals(donation.quantity))
                || (this.expDate == null ? donation.expDate == null
                        : this.expDate.equals(donation.expDate))
                || (this.donorId == null ? donation.donorId == null
                        : this.donorId.equals(donation.donorId))
                || (this.expStatus == null ? donation.expStatus == null
                        : this.expStatus.equals(donation.expStatus))
                || (this.donationStatus == null ? donation.donationStatus == null
                        : this.donationStatus.equals(donation.donationStatus))
                || (this.dateRegistered == null ? donation.dateRegistered == null
                        : this.dateRegistered.equals(donation.dateRegistered));
    }

    
    
    
    
    
    
    @Override
    public String toString() {
        return String.format(
                "| %-3d | %-11s | %-8s | %-16s | %-8s | %-11s | %-13s | %-15s | %-8s | %-15s |\n",
                1, donationId, categories, donationName, quantity, 
                expDate, expStatus, donationStatus, donorId, dateRegistered);
    }

}