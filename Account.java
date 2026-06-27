public abstract class Account {
    private String firstName;
    private String lastName;
    private String nin;
    private String email;
    private String phoneNumber;
    private String dob;
    private String branch;

    public Account(String firstName, String lastName, String nin, String email, String phoneNumber, String dob, String branch) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.nin = nin;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.dob = dob;
        this.branch = branch;
    }

    public abstract double getMinimumOpeningDeposit();
    
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public String getNin() { return nin; }
    public String getEmail() { return email; }
    public String getPhoneNumber() { return phoneNumber; }
    public String getDob() { return dob; }
    public String getBranch() { return branch; }
}