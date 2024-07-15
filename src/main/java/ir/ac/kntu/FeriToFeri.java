package Bank;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.DialogPane;
import javafx.scene.control.TextField;

import java.util.Date;

public class FeriToFeri {

    @FXML
    private TextField inputField1;

    @FXML
    private TextField inputField2;

    @FXML
    private void handleSubmit() {
        String accountNumber = inputField1.getText();
        String number = inputField2.getText();
        BankAccount theBankAccount = null;
        // Handle submit action here
        double amount = Double.parseDouble(number);
        if (amount > UserWorking.bankAccount.balance) {
            showAlert("error", "The withdrawal amount exceeds the balance.");
        } else if (amount > 100000) {
            showAlert("error", "The withdrawal amount must be lower than 100,000.");
        }
        for (BankAccount bankAccount : BankSystem.getBankAccounts().values()) {
            if (bankAccount.getAccountNumber().equals(accountNumber)) {
                theBankAccount = bankAccount;
            }
        }
        if (theBankAccount == null){
            showAlert("error", "no bank accounts found");
        } else {
            processTransferCard(amount, theBankAccount);
        }

    }
    @FXML
    private void handleBack () {
        SceneManager.getInstance().changeScene("UserMenu.fxml");
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }


    private void processTransferCard(double amount, BankAccount destBankAccount){
        double taxAmount = amount + BankSystem.getCommissionCardToCard();
        if (UserWorking.bankAccount.balance < amount + BankSystem.getCommissionCardToCard()){
            showAlert("error", "not enough money");
        } else {
            UserWorking.bankAccount.easyWithdraw(taxAmount);
            BankSystem.setTreasury(BankSystem.getCommissionCardToCard());
        }
        if (UserWorking.bankAccount.balance > BankSystem.calculateSavings(taxAmount)){
            UserWorking.bankAccount.balance -= BankSystem.calculateSavings(taxAmount);
            UserWorking.bankAccount.savingInvFund.setBalance(UserWorking.bankAccount.savingInvFund.getBalance() + BankSystem.calculateSavings(taxAmount));
        } else {
            UserWorking.bankAccount.balance = 0;
            UserWorking.bankAccount.savingInvFund.setBalance(UserWorking.bankAccount.savingInvFund.getBalance() + (UserWorking.bankAccount.balance - taxAmount));
        }
        destBankAccount.easyDeposit(amount);
        Date date = new Date();
        Transaction transaction = new Transaction(amount, TransactionType.transferWithdraw, "", date, "", destBankAccount.getAccountNumber(), UserWorking.bankAccount.balance);
        UserWorking.bankAccount.addTransactions(transaction);
        Transaction transactionDes = new Transaction(amount, TransactionType.transferDeposit, "", date, "", destBankAccount.getAccountNumber(), destBankAccount.balance);
        destBankAccount.addTransactions(transactionDes);

    }



}
