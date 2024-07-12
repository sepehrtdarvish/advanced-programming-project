package ir.ac.kntu;

import java.util.*;

public class BankSystem {
    private static Map<String, BankAccount> bankAccounts =  new HashMap<>();
    private static List<BankAccount> verifyRequests = new ArrayList<>();
    private static List<Support> supportMessages = new ArrayList<>();
    private static List<PayaTransaction> payaTransactions = new ArrayList<>();
    private static List<BonusFundTransaction> bonusTransactions = new ArrayList<>();
    private static double treasury;
    private static Map<String, Admin> admins =  new HashMap<>();
    private static double commCaToCa;
    private static int commIntbankBri;
    private static int commissionPaya;
    private double simCard;
    private static double bonusFundPlus;

    static {
        commCaToCa = 2 / 100.0;
        commIntbankBri = 300;
        commissionPaya = 2000;
        bonusFundPlus = 1 / 10.0;
    }



    public static void addBankAccount(BankAccount bankAccount) {
        bankAccounts.put(bankAccount.getPhoneNumber(), bankAccount);
    }

    public static void addAdmin(Admin admin) {
        admins.put(admin.getPhoneNumber(), admin);
    }

    public static double getBonusFundPlus() {
        return bonusFundPlus;
    }

    public static void addVerifyRequest(BankAccount bankAccount) {
        verifyRequests.add(bankAccount);
    }

    public static void addSupportMessage(Support support) {
        supportMessages.add(support);
    }

    public static void addPayaTransaction(PayaTransaction payaTransaction){
        payaTransactions.add(payaTransaction);
    }

    public static Map<String, BankAccount> getBankAccounts() {
        return bankAccounts;
    }

    public static List<BonusFundTransaction> getBonusTransactions() {
        return bonusTransactions;
    }

    public static List<PayaTransaction> getPayaTransactions(){
        return payaTransactions;
    }

    public static List<Support> getSupportMessages() {
        return supportMessages;
    }

    public static double getTreasury() {
        return treasury;
    }

    public static Map<String, Admin> getAdmins() {
        return admins;
    }

    public static Double getCommissionCardToCard() {
        return commCaToCa;
    }

    public static void setCommissionCardToCard(double commission) {
        commCaToCa = commission;
    }

    public static int getCommissionInterbankBridge() {
        return commIntbankBri;
    }

    public static void setCommissionInterbankBridge(int commission) {
        commIntbankBri = commission;
    }

    public static int getCommissionPaya() {
        return commissionPaya;
    }

    public static void setCommissionPaya(int commission) {
        commissionPaya = commission;
    }

    public static void setTreasury(double amount){
        treasury += amount;
    }


    public static double calculateSavings(double transactionAmount) {
        int length = 0;
        double tempTrnactAmo = transactionAmount;
        do {
            length++;
            tempTrnactAmo /= 10;
        } while (tempTrnactAmo >= 1);
        double num = (length / 4.0) * 3;
        int ragham = (int) num;
        double savingsAmount = Math.pow(10, ragham) - (transactionAmount % Math.pow(10, ragham));
        return savingsAmount;
    }

    public static void doPayaTransaction(PayaTransaction payaTransaction) {
        payaTransaction.setDone(true);
        double taxAmount = payaTransaction.getAmount() + BankSystem.commissionPaya;
        BankSystem.setTreasury(BankSystem.commissionPaya);
        double texSavingAmount = taxAmount + (BankSystem.calculateSavings(taxAmount));
        payaTransaction.getBankAccount().easyWithdraw(texSavingAmount);
        Date date = new Date();
        Transaction transaction = new Transaction(payaTransaction.getAmount(), TransactionType.transferWithdraw, "", date, "", payaTransaction.getDestAccNo(), payaTransaction.getBankAccount().balance);
        payaTransaction.getBankAccount().getTransactions().add(transaction);
    }
}
