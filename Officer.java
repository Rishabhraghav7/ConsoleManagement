import java.util.Scanner;

public class Officer {

    public static void officerMenu(Scanner scannerObj) {

        int choice;

        do {
            System.out.println("1. Home");
            System.out.println("2. Tracking");
            System.out.println("3. Delivery Status");
            System.out.println("4. Pickup Scheduling");
            System.out.println("5. Previous Booking");
            System.out.println("6. Logout");

            System.out.print("Enter Choice : ");

            choice = scannerObj.nextInt();
            scannerObj.nextLine();

            switch (choice) {

                case 1:
                    break;

                case 2:
                    OfficerBookingService.bookService(scannerObj);
                    break;

                case 3:
                    OfficerBookingService.trackParcel(scannerObj);
                    break;

                case 4:
                    OfficerBookingService.updatePickupDrops(scannerObj);
                    break;

                case 5:
                    OfficerBookingService.updatePickupDrops(scannerObj);
                    break;

                case 6:
                    OfficerBookingService.previousBookings();
                    break;

                default:
                    System.out.println("Invalid Choice.");

            }

        } while (choice != 6);

    }

}