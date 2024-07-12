package ir.ac.kntu;

import java.util.Date;

public class User {
    private String firstName;
    private String lastName;
    private String phoneNumber;
    private String nationalCode;
    private String password;
    private boolean isVerified;
    private String accountNumber;
    private Date creationDate;

    public User(String firstName, String lastName, String phoneNumber, String nationalCode, String password, boolean isVerified) {
        setFirstName(firstName);
        setLastName(lastName);
        setPhoneNumber(phoneNumber);
        setNationalCode(nationalCode);
        setPassword(password);
        setAccountNumber(generateAccountNumber());
        setVerified(isVerified);
        setCreationDate(newDate());
    }
    // getter


    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setNationalCode(String nationalCode) {
        this.nationalCode = nationalCode;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public void setVerified(boolean verified) {
        isVerified = verified;
    }

    public void setCreationDate(Date creationDate) {
        this.creationDate = creationDate;
    }

    public Date newDate() {
        return new Date();
    }
    // verify
    public void verify() {
        this.isVerified = true;
    }

    // generate accountNumber
    private String generateAccountNumber() {
        long number = (long)(Math.random() * 1_000_000_000_000_0000L);
        return String.format("%016d", number);
    }

    public String getAccountNumber(){
        return accountNumber;
    }

    public String getFirstName(){
        return firstName;
    }

    public String getLastName(){
        return lastName;
    }

    public String getPhoneNumber(){
        return phoneNumber;
    }

    public String getPassword(){
        return password;
    }

    public boolean getIsVerified(){
        return isVerified;
    }

    public String getNationalCode() {
        return nationalCode;
    }

    public Date getCreationDate() {
        return creationDate;
    }
}