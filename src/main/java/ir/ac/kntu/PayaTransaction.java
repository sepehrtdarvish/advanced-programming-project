package ir.ac.kntu;

import java.util.Date;

public class PayaTransaction {
    private double amount;
    private BankAccount bankAccount;
    private String destAccNo;
    private Date date;
    private boolean done;

    public PayaTransaction(double amount, BankAccount bankAccount, String destAccNo){
        this.amount = amount;
        this.bankAccount = bankAccount;
        this.destAccNo = destAccNo;
        this.date = new Date();
        this.done = false;
    }


    public String toString() {
        return ("amount: " + amount + "\n origin Account: "+ bankAccount.getAccountNumber() + " dest account: "+ destAccNo + "\n date: " + date + "\n\n---------------------------------------------------\n\n");
    }

    public Date getDate() {
        return date;
    }

    public boolean getDone() {
        return done;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public BankAccount getBankAccount() {
        return bankAccount;
    }

    public double getAmount() {
        return amount;
    }

    public String getDestAccNo() {
        return destAccNo;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public void setDestAccNo(String destAccNo) {
        this.destAccNo = destAccNo;
    }

    public void setBankAccount(BankAccount bankAccount) {
        this.bankAccount = bankAccount;
    }

    public void setDone(boolean done) {
        this.done = done;
    }


}
