package Bank;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.util.*;

public class TransferToContact {

    @FXML
    private Label dynamicLabel;

    @FXML
    private TextField inputField;

    @FXML
    private TextField inputField2;


    @FXML
    private void handleBackButtonAction(){
        SceneManager.getInstance().changeScene("UserMenu.fxml");
    }

    @FXML
    private void handleSubmitButtonAction() {
        int index = Integer.parseInt(inputField.getText());
        double amount = Double.parseDouble(inputField2.getText());
        BankAccount bankAccount = UserWorking.bankAccount.getContacts().get(index - 1);
        // Handle submit action here
        if (amount > UserWorking.bankAccount.balance) {
            showAlert("error", "The withdrawal amount exceeds the balance.");
        } else if (amount > 100000) {
            showAlert("error", "The withdrawal amount must be lower than 100,000.");
        } else {
            processTransferCard(amount, bankAccount);
        }
    }


    public void setDynamicLabelText(String text) {
        dynamicLabel.setText(text);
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
        SceneManager.getInstance().changeScene("UserMenu.fxml");


    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

}

