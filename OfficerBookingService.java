import java.time.LocalDateTime;
import java.util.Random;
import java.util.Scanner;

public class OfficerBookingService {

    public static void bookService(Scanner scannerObj) {

        int bookingId = BookingService.bookingCounter++;

        System.out.println("\n===== Officer Booking Service =====");

        System.out.print("Enter Customer ID : ");
        String customerId = scannerObj.nextLine();

        System.out.print("Enter Sender Name : ");
        String senderName = scannerObj.nextLine();

        System.out.print("Enter Sender Address : ");
        String senderAddress = scannerObj.nextLine();

        System.out.print("Enter Sender Mobile Number : ");
        String senderMobileNumber = scannerObj.nextLine();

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
                customerId,
                senderName,
                senderAddress,
                senderMobileNumber,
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

        BookingService.bookings.add(booking);

        System.out.println("\nBooking Created Successfully.");
        System.out.println("Booking ID : " + bookingId);
        System.out.println("Pickup Time : " + pickupTime);
        System.out.println("Expected Delivery : " + dropoffTime);
        System.out.println("Service Cost : ₹" + serviceCost);
    }

    public static void trackParcel(Scanner scannerObj) {

    System.out.print("Enter Booking ID : ");
    int bookingId = scannerObj.nextInt();
    scannerObj.nextLine();

    for (BookingDTO currentBooking : BookingService.bookings) {

        if (currentBooking.getBookingId() == bookingId) {

            System.out.println("\n===== Parcel Tracking =====");
            System.out.println("Booking ID : " + currentBooking.getBookingId());
            System.out.println("Sender Name : " + currentBooking.getSenderName());
            System.out.println("Sender Address : " + currentBooking.getSenderAddress());
            System.out.println("Receiver Name : " + currentBooking.getReceiverName());
            System.out.println("Receiver Address : " + currentBooking.getReceiverAddress());
            System.out.println("Booking Date : " + currentBooking.getBookingDate());
            System.out.println("Parcel Status : " + currentBooking.getParcelStatus());

            return;
        }
    }

    System.out.println("No Booking Found with Booking ID : " + bookingId);
}
    public static void updatePickupDrops(Scanner scannerObj){
    System.out.print("Enter Booking ID : ");
    int bookingId = scannerObj.nextInt();
    scannerObj.nextLine();

    for (BookingDTO currentBooking : BookingService.bookings) {

        if (currentBooking.getBookingId() == bookingId) {
            System.out.println("Booking ID :"+currentBooking.getBookingId());
            System.out.println("Sender Name : "+currentBooking.getSenderName());
            System.out.println("Reciver Nmae :"+currentBooking.getReceiverName());
            System.out.println("pickup Time : "+currentBooking.getPickupTime());
            System.out.println(" Delivery Time : "+currentBooking.getDropoffTime());

            System.out.println("\n NOTE enter 0 if no postpone is required");
            System.out.print("\nEnter number of days to postpone Pickup : ");
            int pickupDays = scannerObj.nextInt();
            System.out.print("Enter number of days to postpone Dropoff : ");
            int dropoffDays = scannerObj.nextInt();
            scannerObj.nextLine();
            currentBooking.setPickupTime(currentBooking.getPickupTime().plusDays(pickupDays));
            currentBooking.setDropoffTime(currentBooking.getDropoffTime().plusDays(dropoffDays));
            return;
        }
    }
    System.out.println("No booking found with booking ID :"+bookingId);
}

    public static void updateDeliveryStatus(Scanner scannerObj){
        System.out.println("Enter Booking ID : ");
        int bookingId = scannerObj.nextInt();
        scannerObj.nextLine();

        for(BookingDTO currentBooking : BookingService.bookings){
            if(bookingId == currentBooking.getBookingId()){
                System.out.println("Booking ID : " +currentBooking.getBookingId());
                System.out.println("Sender Name : "+currentBooking.getSenderName());
                System.out.println("Receiver Name : "+currentBooking.getReceiverName());
                System.out.println("Current Status : "+currentBooking.getParcelStatus());

                System.out.println("Setnew Delivery status");
                System.out.println("1. Booked");
                System.out.println("2. Yet to deliver");
                System.out.println("3. Delivered");
                System.out.println("4. Returned");
                System.out.println("ENter 1-4 : ");
                int options = scannerObj.nextInt();
                scannerObj.nextLine();
                if(options==1){
                    currentBooking.setParcelStatus("Booked");
                }else if(options==2){
                    currentBooking.setParcelStatus("yet to deliver");
                }else if(options==3){
                    currentBooking.setParcelStatus("delivered");
                }else if(options==4){
                    currentBooking.setParcelStatus("returned");
                }else{
                    System.out.println("Invalid option");
                }
            }
            return;
        }
        System.out.println("No booking found with booking ID :"+bookingId);
    }

    public static void previousBookings() {

    if (BookingService.bookings.isEmpty()) {
        System.out.println("No Previous Bookings Found.");
        return;
    }
    for (BookingDTO currentBooking : BookingService.bookings) {
        System.out.println("Booking ID : " + currentBooking.getBookingId());
        System.out.println("Customer ID : " + currentBooking.getCustomerId());
        System.out.println("Sender Name : " + currentBooking.getSenderName());
        System.out.println("Receiver Name : " + currentBooking.getReceiverName());
        System.out.println("Booking Date : " + currentBooking.getBookingDate());
        System.out.println("Parcel Weight : " + currentBooking.getParcelWeight());
        System.out.println("Status : " + currentBooking.getParcelStatus());
    }
}
}