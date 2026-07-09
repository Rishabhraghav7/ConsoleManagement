import java.time.LocalDateTime;

public class BookingDTO {

    private int bookingId;
    private String customerId;

    private String senderName;
    private String senderAddress;
    private String senderMobileNumber;

    private String receiverName;
    private String receiverAddress;
    private String receiverPin;
    private String receiverMobileNumber;

    private int parcelWeight;
    private String parcelContents;
    private String deliveryType;
    private String packingPreference;

    private LocalDateTime bookingDate;
    private LocalDateTime pickupTime;
    private LocalDateTime dropoffTime;
    private LocalDateTime paymentTime;

    private double serviceCost;
    private String parcelStatus;

    public BookingDTO(
            int bookingId,
            String customerId,
            String senderName,
            String senderAddress,
            String senderMobileNumber,
            String receiverName,
            String receiverAddress,
            String receiverPin,
            String receiverMobileNumber,
            int parcelWeight,
            String parcelContents,
            String deliveryType,
            String packingPreference,
            LocalDateTime bookingDate,
            LocalDateTime pickupTime,
            LocalDateTime dropoffTime,
            LocalDateTime paymentTime,
            double serviceCost,
            String parcelStatus) {

        this.bookingId = bookingId;
        this.customerId = customerId;
        this.senderName = senderName;
        this.senderAddress = senderAddress;
        this.senderMobileNumber = senderMobileNumber;
        this.receiverName = receiverName;
        this.receiverAddress = receiverAddress;
        this.receiverPin = receiverPin;
        this.receiverMobileNumber = receiverMobileNumber;
        this.parcelWeight = parcelWeight;
        this.parcelContents = parcelContents;
        this.deliveryType = deliveryType;
        this.packingPreference = packingPreference;
        this.bookingDate = bookingDate;
        this.pickupTime = pickupTime;
        this.dropoffTime = dropoffTime;
        this.paymentTime = paymentTime;
        this.serviceCost = serviceCost;
        this.parcelStatus = parcelStatus;
    }

    public int getBookingId() {
        return bookingId;
    }

    public String getCustomerId() {
        return customerId;
    }

    public String getSenderName() {
        return senderName;
    }

    public String getSenderAddress() {
        return senderAddress;
    }

    public String getSenderMobileNumber() {
        return senderMobileNumber;
    }

    public String getReceiverName() {
        return receiverName;
    }

    public String getReceiverAddress() {
        return receiverAddress;
    }

    public String getReceiverPin() {
        return receiverPin;
    }

    public String getReceiverMobileNumber() {
        return receiverMobileNumber;
    }

    public int getParcelWeight() {
        return parcelWeight;
    }

    public String getParcelContents() {
        return parcelContents;
    }

    public String getDeliveryType() {
        return deliveryType;
    }

    public String getPackingPreference() {
        return packingPreference;
    }

    public LocalDateTime getBookingDate() {
        return bookingDate;
    }

    public LocalDateTime getPickupTime() {
        return pickupTime;
    }

    public LocalDateTime getDropoffTime() {
        return dropoffTime;
    }

    public LocalDateTime getPaymentTime() {
        return paymentTime;
    }

    public double getServiceCost() {
        return serviceCost;
    }
    public String getParcelStatus() {
        return parcelStatus;}
    public void setParcelStatus(String parcelStatus) {
        this.parcelStatus = parcelStatus;
    }
    public void setPickupTime(LocalDateTime pickupTime) {
    this.pickupTime = pickupTime;
    }
    public void setDropoffTime(LocalDateTime dropoffTime) {
    this.dropoffTime = dropoffTime;
    }

}