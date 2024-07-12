package ir.ac.kntu;

import java.util.Date;
import java.util.Objects;

enum TransactionType {
    deposit,
    withdraw,
    transferDeposit,
    transferWithdraw
}

class Transaction {
    private TransactionType transactionType;
    private double amount;
    private String description;
    private Date date;
    private String originAccNo;
    private String destAccNo;
    private double balanceAfterTxn;
    private String transactionId;

    public Transaction(double amount, TransactionType transactionType, String description, Date date, String originAccNo, String destAccNo, double balanceAfterTxn) {
        this.amount = amount;
        this.transactionType = transactionType;
        this.description = description;
        this.date = date;
        this.originAccNo = originAccNo;
        this.destAccNo = destAccNo;
        this.balanceAfterTxn = balanceAfterTxn;
        this.transactionId = generateTransactionId();
    }

    public TransactionType getTransactionType() {
        return transactionType;
    }

    public void setTransactionType(TransactionType transactionType) {
        this.transactionType = transactionType;
    }

    public double getAmount() {
        return amount;
    }

    public String getDescription() {
        return description;
    }

    public Date getDate() {
        return date;
    }

    public String getOriginAccNo() {
        return originAccNo;
    }

    public String getDestAccNo() {
        return destAccNo;
    }

    public String transferDepositToString() {
        String string = "";
        string += "------------------------------------------------------------------------\nTransaction Id: "+ transactionId + "\nYou have received " + amount + "$ From: " + destAccNo + "\n Your current balance: " + balanceAfterTxn + "\nDate: " + date;
        if (!"".equals(description)) {
            string += "\nDescription:" + description;
        }

        return string;
    }


    public String depositToString() {
        String string = "";
        string += "------------------------------------------------------------------------\nTransaction Id: "+ transactionId + "\nYou have received " + amount + "$\nYour current balance: " + balanceAfterTxn + "\nDate: " + date;
        if (!"".equals(description)) {
            string += "\nDescription:" + description;
        }
        return string;
    }


    public String withdrawToString() {
        String string = "";
        string += "------------------------------------------------------------------------\nTransaction Id: "+ transactionId + "\n" + amount + "$ has been deducted from your account. \nYour current balance: " + balanceAfterTxn + "\nDate: " + date;
        if (!"".equals(description)) {
            string += "\nDescription:" + description;
        }
        return string;
    }

    public String transferWithdrawToString() {
        String string = "";
        string += "------------------------------------------------------------------------\nTransaction Id: "+ transactionId + "\nYou have transferred " + amount + "$ to " + destAccNo + "\nYour current balance: " + balanceAfterTxn + "\nDate: " + date;
        if (!"".equals(description)) {
            string += "\nDescription:" + description;
        }
        return string;
    }

    private String generateTransactionId() {
        long number = (long)(Math.random() * 1_000_000_000_000_0000L);
        return String.format("%016d", number);
    }

    @Override
    public String toString() {
        switch (Objects.requireNonNull(this.transactionType)) {
            case deposit:
                return this.depositToString();
            case transferDeposit:
                return this.transferDepositToString();
            case transferWithdraw:
                return this.transferWithdrawToString();
            case withdraw:
                return this.withdrawToString();
            default:
                return "";
        }
    }
}
