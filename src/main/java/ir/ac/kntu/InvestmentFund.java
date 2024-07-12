package ir.ac.kntu;

import java.util.Date;

enum FundType{
    SAVINGS,
    REMAINING,
    BONUS
}
public class InvestmentFund {
    private double balance;
    private FundType fundType;
    private Date accCreaDate;
    private String name;
    private boolean lock;

    public InvestmentFund(String name, FundType fundType, boolean lock){
        setName(name);
        balance = 0;
        setFundType(fundType);
        accCreaDate = new Date();
        lock = lock;
    }


    // setter
    public void setName(String name) {
        this.name = name;
    }

    public void setLock(boolean lock) {
        this.lock = lock;
    }

    public boolean getLock(){
        return lock;
    }

    public void setFundType(FundType fundType) {
        this.fundType = fundType;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public void setAccCreaDate(Date accCreaDate) {
        this.accCreaDate = accCreaDate;
    }


    // getter

    public Date getAccCreaDate() {
        return accCreaDate;
    }

    public double getBalance() {
        return balance;
    }

    public FundType getFundType() {
        return fundType;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString(){
        return "Investment Fund: {" +
                "name: " + getName() +
                " Type: " + getFundType() +
                ", Balance: " + getBalance() +
                ", Creation Date: " + getAccCreaDate() +
                "}";
    }
}
