import java.util.*;
public class Authentication {

    private static List<UserDTO> users = new ArrayList<>();
    private static UserDTO loginUserDetails; 

    public static UserDTO getLoginUserDetails(){
        return loginUserDetails;
    }

    public static void register(Scanner scannerObj){
        System.out.println("Enter user name :");
        String userName= scannerObj.nextLine();
        System.out.println("Enter your Email Address");
        String userEmail = scannerObj.nextLine();
        System.out.print("Enter Country Code: ");
        String countryCode = scannerObj.nextLine();
        System.out.print("Enter Mobile Number: ");
        String mobileNumber = scannerObj.nextLine();
        System.out.print("Enter Address: ");
        String address = scannerObj.nextLine();
        System.out.print("Enter User ID: ");
        String userId = scannerObj.nextLine();
        System.out.print("Enter Password: ");
        String password = scannerObj.nextLine();
        System.out.print("Confirm Password: ");
        String confirmPassword = scannerObj.nextLine();
        System.out.print("Enter Preferences: ");
        String preferences = scannerObj.nextLine();
        System.out.println("Are you a customer or an Officer");
        String role = scannerObj.nextLine();
        // System.out.println("hi"+userName);

        boolean validUserDetails = true;

        if (!Validation.uniqueUserCheck(userName, users)) {
        System.out.println("Username already exists");
        validUserDetails = false;
        }
        if(!Validation.userIdCheck(userId)){
            System.out.println("User id must be within 5 and 20 characters");
            validUserDetails = false;
        }
        if(!Validation.emailCheck(userEmail)){
            System.out.println("Porvide a valid Emailid");
            validUserDetails = false;
        }
        if(!Validation.mobileCheck(mobileNumber)){
            System.out.println("Mobile number must contain 10 numbers");
            validUserDetails = false;
        }
        String passwordError = Validation.passwordCheck(password);
        if(passwordError!=null){
            System.out.println(passwordError);
            validUserDetails = false;
        }
        if(!Validation.checkPasswords(password, confirmPassword)){
            System.out.println("Passwords do not match");
            validUserDetails = false;
        }

        if(validUserDetails){
        UserDTO userDetails = new UserDTO(userName,userEmail,countryCode,mobileNumber,address,userId,password,preferences,role);
        users.add(userDetails);
        System.out.println("user Creted");
    }else{
        System.out.println("invalid user credentials");
    }
 
    }

    public static void login(Scanner scannerObj){
        System.out.println("Enter user Nmae");
        String userName = scannerObj.nextLine();
        System.out.println("enter password");
        String password = scannerObj.nextLine();

        for (UserDTO user : users){
            if(userName.equals(user.getuserName())&& password.equals(user.getPassword())){
                loginUserDetails = user;

                System.out.println("Hi"+loginUserDetails.getuserName()+"Login is successful");

                if(loginUserDetails.getUserRole().equalsIgnoreCase("customer")){
                Customer.customerMenu(scannerObj);
                return;
                }else{
                    Officer.officerMenu(scannerObj);
                }
            }
        }
                System.out.println("Invalid User credentials ");

    }
}
