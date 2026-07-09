import java.util.List;

public class Validation {


    public static boolean userIdCheck(String userId){
        if(userId.length() >= 5 && userId.length() <= 20){
            return true;
        }
        return false;
    }


    public static boolean emailCheck(String email) {
        return email.contains("@") && email.contains(".");
    }

    public static boolean mobileCheck(String mobileNumber) {
        if (mobileNumber.length() != 10) {
            return false;
        }
        for (int i = 0; i < mobileNumber.length(); i++) {
            if (!Character.isDigit(mobileNumber.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    public static String passwordCheck(String password ){
        boolean upperCase = false;
        boolean lowercase = false;
        boolean special = false;
        boolean number = false;
        boolean whiteSpace = false;
        String errorMessage = "";
        for(int i = 0;i<password.length();i++){
            char temp = password.charAt(i);
            if(Character.isDigit(temp)){
                number = true;
            }else if(Character.isUpperCase(temp)){
                upperCase = true;
            }else if(Character.isLowerCase(temp)){
                lowercase = true;
            }else if(Character.isWhitespace(temp)){
                whiteSpace = true;
            }
            else{
                special = true;
            }
        }
        if(upperCase==false){
            errorMessage=errorMessage+"Password has no upperCase";
        }else if(lowercase ==false){
            errorMessage = errorMessage+"Password has no lowercase";
        }else if(special==false){
            errorMessage = errorMessage+"Password has no special characters";
        }else if(number==false){
            errorMessage = errorMessage+"Password has no numbers";
        }else if(whiteSpace == true){
            errorMessage = errorMessage+"Password can't contain white space characters";
        }else if(password.length()>30){
            errorMessage = errorMessage+"Password exceeds 30 characters";
        }else if(password.length()<8){
            errorMessage = errorMessage+"password must have atleast 8 characters";
        }
        else{
            errorMessage = errorMessage+"";
        }
        if(errorMessage.isEmpty()){
            return null;
        }
        return errorMessage;
    }

    public static boolean checkPasswords(String password , String confirmPassword){
        return password.equals(confirmPassword);
    }

    public static boolean uniqueUserCheck(String userName , List<UserDTO> users){
        for(UserDTO user :users){
            if(user.getuserName().equalsIgnoreCase(userName)){
                return false;
            }
        }
        return true;
    }
}

