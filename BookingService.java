import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class BookingService {

    public static List<BookingDTO> bookings = new ArrayList<>();
    public static int bookingCounter = 1;

    public static void bookService(Scanner scannerObj) {

        UserDTO currentUser = Authentication.getLoginUserDetails();

        int bookingId = bookingCounter++;

        System.out.println("\n===== Book Service =====");

        System.out.println("Sender Name : " + currentUser.getuserName());
        System.out.println("Sender Address : " + currentUser.getAddress());
        System.out.println("Sender Mobile Number : " + currentUser.getMobileNumber());

        System.out.print("Enter Receiver Name : ");
        String receiverName = scannerObj.nextLine();

        System.out.print("Enter Receiver Address : ");
        String receiverAddress = scannerObj.nextLine();

        System.out.print("Enter Receiver PIN : ");
        String receiverPin = scannerObj.nextLine();

        System.out.print("Enter Receiver Mobile Number : ");
        String receiverMobileNumber = scannerObj.nextLine();

        System.out.print("Enter Parcel Weight (kg): ");
        double parcelWeight = scannerObj.nextDouble();
        scannerObj.nextLine();

        System.out.print("Enter Parcel Contents : ");
        String parcelContents = scannerObj.nextLine();

        System.out.println("\nSelect Delivery Type");
        System.out.println("1. Standard");
        System.out.println("2. Express");
        System.out.print("Choice : ");

        int deliveryChoice = scannerObj.nextInt();
        scannerObj.nextLine();

        String deliveryType;

        if (deliveryChoice == 1) {
            deliveryType = "Standard";
        } else {
            deliveryType = "Express";
        }

        System.out.println("\nSelect Packing Preference");
        System.out.println("1. Basic");
        System.out.println("2. Premium");
        System.out.print("Choice : ");

        int packingChoice = scannerObj.nextInt();
        scannerObj.nextLine();

        String packingPreference;

        if (packingChoice == 1) {
            packingPreference = "Basic";
        } else {
            packingPreference = "Premium";
        }
        LocalDateTime bookingDate = LocalDateTime.now();
        LocalDateTime pickupTime = LocalDateTime.now();

        Random random = new Random();
        LocalDateTime dropoffTime = pickupTime.plusDays(random.nextInt(3) + 3);

        LocalDateTime paymentTime = LocalDateTime.now();

        double serviceCost = 100;

        serviceCost += parcelWeight * 20;

        if (deliveryType.equals("Express")) {
            serviceCost += 50;
        }

        if (packingPreference.equals("Premium")) {
            serviceCost += 30;
        }
        String parcelStatus = "Booked";

        BookingDTO booking = new BookingDTO(
                bookingId,
                currentUser.getUserId(),
                currentUser.getuserName(),
                currentUser.getAddress(),
                currentUser.getMobileNumber(),
                receiverName,
                receiverAddress,
                receiverPin,
                receiverMobileNumber,
                (int) parcelWeight,
                parcelContents,
                deliveryType,
                packingPreference,
                bookingDate,
                pickupTime,
                dropoffTime,
                paymentTime,
                serviceCost,
                parcelStatus
        );

        bookings.add(booking);

        System.out.println("\nBooking Successful.");
        System.out.println("Booking ID : " + bookingId);
        System.out.println("Pickup Time : " + pickupTime);
        System.out.println("Expected Delivery : " + dropoffTime);
        System.out.println("Service Cost : ₹" + serviceCost);
    }

    public static void generateInvoice(Scanner scannerObj){
        System.out.println("Enter you booking id :");
        int bookingId = scannerObj.nextInt();
        scannerObj.nextLine();

        for(BookingDTO currentBooking : bookings){
            if(currentBooking.getBookingId()==bookingId)
            System.out.println("INvoice of your Booking");
            System.out.println("Booking ID : "+currentBooking.getBookingId());
            System.out.println("Sender Name : "+currentBooking.getSenderName());
            System.out.println("Reciver name : "+currentBooking.getReceiverName());
            System.out.println("Reciver Address : "+currentBooking.getReceiverAddress());
            System.out.println("Reciver Contact Details : "+currentBooking.getReceiverMobileNumber());
            System.out.println("Total Parcel Weight : "+currentBooking.getParcelWeight() );
            System.out.println("Parcel Item : "+currentBooking.getParcelContents());
            System.out.println("Delivey Type : "+currentBooking.getDeliveryType());
            System.out.println("Packing Preference : "+ currentBooking.getPackingPreference());
            System.out.println(("pickup time : "+currentBooking.getPickupTime()));
            System.out.println("Expected time to be delivered : "+currentBooking.getDropoffTime());
            System.out.println("total cost : "+currentBooking.getServiceCost());
            return;
        }
        System.out.println("No booking found with booking ID :"+bookingId);
    }

    public static void trackParcel(Scanner scannerObj , String userName){
        System.out.println("Enter Booking ID :");
        int bookingId = scannerObj.nextInt();
        scannerObj.nextLine();
        for(BookingDTO currentBooking : bookings){
            if(bookingId==currentBooking.getBookingId()){
                if(userName.equals(currentBooking.getSenderName())){
                System.out.println("Booking ID : " + currentBooking.getBookingId());
                System.out.println("Sender : " + currentBooking.getSenderName());
                System.out.println("Receiver : " + currentBooking.getReceiverName());
                System.out.println("Status : " + currentBooking.getParcelStatus());
                System.out.println("Pickup Time : " + currentBooking.getPickupTime());
                System.out.println("Expected Delivery : " + currentBooking.getDropoffTime());
                return;
            }

            }
        }
        System.out.println("No booking found with booking ID :"+bookingId);
    }


    public static void previousBookings(String userName) {
    boolean found = false;
    for (BookingDTO currentBooking : bookings) {
        if (currentBooking.getSenderName().equals(userName)) {
            found = true;
            System.out.println("Booking ID : " + currentBooking.getBookingId());
            System.out.println("Booking Date : " + currentBooking.getBookingDate());
            System.out.println("Receiver Name : " + currentBooking.getReceiverName());
            System.out.println("Receiver Address : " + currentBooking.getReceiverAddress());
            System.out.println("Parcel Weight : " + currentBooking.getParcelWeight());
            System.out.println("Status : " + currentBooking.getParcelStatus());
        }
    }
    if (!found) {
        System.out.println("No Previous Bookings Found.");
    }
}
}