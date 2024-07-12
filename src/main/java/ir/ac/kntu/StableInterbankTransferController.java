package ir.ac.kntu;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;

import java.util.Date;

public class StableInterbankTransferController {

    @FXML
    private TextField inputField1;

    @FXML
    private TextField inputField2;

    @FXML
    private void handleSubmit() {
        String accountNumber = inputField1.getText();
        String number = inputField2.getText();
        // Handle submit action here
        double amount = Double.parseDouble(number);
        if (amount > UserWorking.bankAccount.balance) {
            showAlert("error", "The withdrawal amount exceeds the balance.");
        } else if (amount > 500000) {
            showAlert("error", "The withdrawal amount must be lower than 100,000.");
        } else {
            PayaTransaction payaTransaction = new PayaTransaction(amount, UserWorking.bankAccount, accountNumber);
            BankSystem.addPayaTransaction(payaTransaction);
            showAlert("Alright!", "your request has been submitted!");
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

    private void processTransferForeginCardInterBank(double amount, String destAccNo){
        double taxAmount = amount + BankSystem.getCommissionInterbankBridge()*amount;
        if (UserWorking.bankAccount.balance < amount + (BankSystem.getCommissionInterbankBridge()*amount)){
            showAlert("error", "not enough money");
        } else {
            UserWorking.bankAccount.easyWithdraw(taxAmount);
            BankSystem.setTreasury(BankSystem.getCommissionInterbankBridge()*amount);
        }
        if (UserWorking.bankAccount.balance > BankSystem.calculateSavings(taxAmount)){
            UserWorking.bankAccount.balance -= BankSystem.calculateSavings(taxAmount);
            UserWorking.bankAccount.savingInvFund.setBalance(UserWorking.bankAccount.savingInvFund.getBalance() + BankSystem.calculateSavings(taxAmount));
        } else {
            UserWorking.bankAccount.balance = 0;
            UserWorking.bankAccount.savingInvFund.setBalance(UserWorking.bankAccount.savingInvFund.getBalance() + (UserWorking.bankAccount.balance - taxAmount));
        }
        Date date = new Date();
        Transaction transaction = new Transaction(amount, TransactionType.transferWithdraw, "", date, "", destAccNo, UserWorking.bankAccount.balance);
        UserWorking.bankAccount.addTransactions(transaction);
        transaction.transferWithdrawToString();
    }



}
