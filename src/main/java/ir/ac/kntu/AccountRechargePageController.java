package ir.ac.kntu;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.util.Date;

public class AccountRechargePageController {

    @FXML
    private TextField numberInput;

    @FXML
    private Label depositError;

    @FXML
    private void handleSubmit() {
        String amountStr = numberInput.getText();
        depositError.setText("");
        if (!ValidDataCheck.isValidNumber(amountStr)){
            depositError.setText("invalid");
        } else {
            double amount = Double.parseDouble(amountStr);
            SceneManager.getInstance().changeScene("UserMenu.fxml");
            double savingAmount = amount - BankSystem.calculateSavings(amount);
            UserWorking.bankAccount.balance += savingAmount;
            UserWorking.bankAccount.savingInvFund.setBalance(UserWorking.bankAccount.savingInvFund.getBalance() + BankSystem.calculateSavings(amount));
            Date date = new Date();
            Transaction transaction = new Transaction(amount, TransactionType.deposit, "", date, "", "", UserWorking.bankAccount.balance);
            UserWorking.bankAccount.addTransactions(transaction);
        }
    }

    @FXML
    private void handleBack() {
        SceneManager.getInstance().changeScene("UserMenu.fxml");
    }
}
