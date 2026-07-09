public class UserDTO {

    private String userName;
    private String email;
    private String countryCode;
    private String mobileNumber;
    private String address;
    private String userId;
    private String password;
    private String preferences;
    private String role;

    public UserDTO(String customerName, String email, String countryCode,
                String mobileNumber, String address, String userId,
                String password, String preferences, String role) {

        this.userName = customerName;
        this.email = email;
        this.countryCode = countryCode;
        this.mobileNumber = mobileNumber;
        this.address = address;
        this.userId = userId;
        this.password = password;
        this.preferences = preferences;
        this.role = role;
    }

    public String getuserName() {
        return userName;
    }

    public String getEmail() {
        return email;
    }

    public String getCountryCode() {
        return countryCode;
    }

    public String getMobileNumber() {
        return mobileNumber;
    }

    public String getAddress() {
        return address;
    }

    public String getUserId() {
        return userId;
    }

    public String getPassword() {
        return password;
    }

    public String getPreferences() {
        return preferences;
    }
    public String getUserRole(){
        return role;
    }

}