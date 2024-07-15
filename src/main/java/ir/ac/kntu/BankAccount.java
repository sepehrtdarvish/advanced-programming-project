package Bank;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Scanner;

public class BankAccount extends User {
    double balance;
    private Date date;
    private double simCard;
    private List<Transaction> transactions = new ArrayList<>();
    private List<BankAccount> contacts = new ArrayList<>();
    private List<InvestmentFund> investmentFunds = new ArrayList<>();
    InvestmentFund savingInvFund = new InvestmentFund("REMAINING", FundType.REMAINING, false);
    private static List<Loan> loans = new ArrayList<>();




    public BankAccount(String firstName, String lastName, String phoneNumber, String nationalCode, String password, boolean isVerified) {
        super(firstName, lastName, phoneNumber, nationalCode, password, isVerified);
        this.balance = 0.0;
        this.simCard = 0.0;
        this.date = new Date();
        investmentFunds.add(savingInvFund);
    }

    public static void addLoan(Loan loan){
        loans.add(loan);
    }

    public double getSimCard() {
        return simCard;
    }

    public List<Loan> getLoans(){
        return loans;
    }
    public List<Transaction> getTransactions(){
        return transactions;
    }

    public List<BankAccount> getContacts(){
        return contacts;
    }

    public List<InvestmentFund> getInvestmentFund(){
        return investmentFunds;
    }

    public void addContact(BankAccount bankAccount){
        contacts.add(bankAccount);
    }

    public void addInvestmentFund(InvestmentFund investmentFund){
        investmentFunds.add(investmentFund);
    }

    public Date getDate() {
        return date;
    }

    public void addTransactions(Transaction transaction){
        transactions.add(transaction);
    }

    public void easyDeposit(double amount) {
        balance += amount;
    }

    public void easyWithdraw(double amount) {
        balance -= amount;
    }

    public void plusSIMCard(double amount){
        simCard += amount;
    }

    @Override
    public String toString() {
        return "BankAccount {" +
                "Name: " + getFirstName() + " " + getLastName() +
                ", Phone Number: " + getPhoneNumber() +
                ", National Number: " + getNationalCode() +
                ", Account Number: " + getAccountNumber() +
                ", Account created in: " + getDate() +
                "}";
    }

}
