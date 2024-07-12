package ir.ac.kntu;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.util.Date;

public class ChargeSIMCard {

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
            if (amount > UserWorking.bankAccount.balance + BankSystem.calculateSavings(amount)){
                depositError.setText("more than balance");
            } else {
                double savingAmount = BankSystem.calculateSavings(amount);
                UserWorking.bankAccount.balance -= (amount + savingAmount);
                UserWorking.bankAccount.savingInvFund.setBalance(UserWorking.bankAccount.savingInvFund.getBalance() + BankSystem.calculateSavings(amount));
                Date date = new Date();
                Transaction transaction = new Transaction(amount, TransactionType.withdraw, "sim Card Charged", date, "", "", UserWorking.bankAccount.balance);
                UserWorking.bankAccount.addTransactions(transaction);
                UserWorking.bankAccount.plusSIMCard(amount);
            }
        }
    }
}
