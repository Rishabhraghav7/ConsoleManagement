import java.util.*;

public class Customer {

    public static void customerMenu(Scanner scannerObj) {

        int choice;

        do {

            System.out.println("\n===== Customer Dashboard =====");
            System.out.println("1. Home");
            System.out.println("2. Book Service");
            System.out.println("3. Tracking");
            System.out.println("4. Previous Booking");
            System.out.println("5. Contact Support");
            System.out.println("6. Logout");
            System.out.print("Enter your choice: ");

            choice = scannerObj.nextInt();
            scannerObj.nextLine();

            switch (choice) {

                case 1:
                    System.out.println("Home");
                    break;

                case 2:
                    BookingService.bookService(scannerObj);
                    break;

                case 3:
                    BookingService.generateInvoice(scannerObj);
                    break;

                case 4:
                    UserDTO currentUser = Authentication.getLoginUserDetails();
                    BookingService.trackParcel(scannerObj,currentUser.getuserName());
                    break;

                case 5:
                    BookingService.previousBookings(Authentication.getLoginUserDetails().getuserName());
                    break;

                case 6:
                    System.out.println("Logged out successfully.");
                    break;

                default:
                    System.out.println("Invalid Choice.");
            }

        } while (choice != 6);

    }

}