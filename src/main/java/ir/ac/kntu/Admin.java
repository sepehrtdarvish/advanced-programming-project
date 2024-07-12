package ir.ac.kntu;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;


public class Admin {
    private String firstName;
    private String lastName;
    private String phoneNumber;
    private String nationalCode;
    private String password;
    private String accountNumber;
    private AdminType adminType;
    private Date date;
    private List<SupportType> supportTypeList = new ArrayList<>();

    public Admin(String firstName, String lastName, String phoneNumber, String nationalCode, String password, AdminType adminType, List<SupportType> supportList) {
        setFirstName(firstName);
        setLastName(lastName);
        setPhoneNumber(phoneNumber);
        setNationalCode(nationalCode);
        setPassword(password);
        setAccountNumber(generateAccountNumber());
        setAdminType(adminType);
        setSupportTypeList(supportList);
        date = new Date();
    }
    private String generateAccountNumber() {
        int randomNumber = (int) (Math.random() * 1000000000);
        return String.format("AC%09d", randomNumber);
    }

    //setter
    public void setAdminType(AdminType adminType) {
        this.adminType = adminType;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public void setNationalCode(String nationalCode) {
        this.nationalCode = nationalCode;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public void setSupportTypeList(List<SupportType> supportTypeList) {
        this.supportTypeList = supportTypeList;
    }

    //getter
    public AdminType getAdminType(){
        return adminType;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getNationalCode() {
        return nationalCode;
    }

    public String getPassword() {
        return password;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public Date getDate() {
        return date;
    }

    public List<SupportType> getSupportTypeList(){
        return supportTypeList;
    }

    @Override
    public String toString() {
        return "{" +
                "Name: " + getFirstName() + " " + getLastName() +
                ", Phone Number: " + getPhoneNumber() +
                ", Account Number: " + getAccountNumber() +
                ", Account created in: " + getDate() +
                ", Supports: " + getSupportTypeList() +
                "}";
    }



}
