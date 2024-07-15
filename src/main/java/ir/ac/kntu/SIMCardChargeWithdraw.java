package Bank;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.util.Date;

public class SIMCardChargeWithdraw {

    @FXML
    private TextField numberInput;

    @FXML
    private Label depositError;

    @FXML
    private void handleSubmit() {
        String number = numberInput.getText();
        depositError.setText("");
        if (!ValidDataCheck.isValidNumber(number)){
            depositError.setText("invalid");
        } else if (Double.parseDouble(number) > UserWorking.bankAccount.balance){
            depositError.setText("More than your balance");
        }else {
            double amount = Double.parseDouble(number);
            double savingAmount = BankSystem.calculateSavings(amount);
            if (UserWorking.bankAccount.balance < amount + savingAmount){
                UserWorking.bankAccount.balance = 0;
            } else {
                UserWorking.bankAccount.balance -= (amount + savingAmount);
            }
            UserWorking.bankAccount.savingInvFund.setBalance(UserWorking.bankAccount.savingInvFund.getBalance() + BankSystem.calculateSavings(amount));
            Date date = new Date();
            Transaction transaction = new Transaction(amount, TransactionType.withdraw, "sim Card Charged", date, "", "", UserWorking.bankAccount.balance);
            UserWorking.bankAccount.addTransactions(transaction);
            UserWorking.bankAccount.plusSIMCard(amount);
            SceneManager.getInstance().changeScene("UserMenu.fxml");
        }
    }

    @FXML
    private void handleBack() {
        SceneManager.getInstance().changeScene("UserMenu.fxml");
    }
}
