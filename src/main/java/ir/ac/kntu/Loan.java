package Bank;

import java.util.Date;

public class Loan {
    private double amount;
    private BankAccount bankAccount;
    private int months;
    private Date date;
    private boolean done;
    private double profit;

    public Loan(double amount, BankAccount bankAccount, int months) {
        this.amount = amount;
        this.bankAccount = bankAccount;
        this.date = new Date();
        this.done = false;
        this.months = months;
        this.profit = Math.pow(1.1, months);
    }

    public Date getDate() {
        return date;
    }

    public void setDone(boolean done) {
        this.done = done;
    }

    public double getAmount() {
        return amount;
    }

    public BankAccount getBankAccount() {
        return bankAccount;
    }

    public int getMonths() {
        return months;
    }

    public String loanToString(){
        return ("amount: " + amount + "\n date: " + date + "\nmonths: " + months + "\nprofit: " + profit + "\n\n---------------------------------------------------\n\n");
    }
}