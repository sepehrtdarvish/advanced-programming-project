package Bank;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;

import java.util.Date;

public class AnotherSIMCardCharge {

    @FXML
    private TextField inputField1;

    @FXML
    private TextField inputField2;

    @FXML
    private void handleSubmit() {
        String accountNumber = inputField1.getText();
        String number = inputField2.getText();
        if (!ValidDataCheck.isValidNumber(number)){
            //
        } else if (Double.parseDouble(number) > UserWorking.bankAccount.balance){
            //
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
            SceneManager.getInstance().changeScene("UserMenu.fxml");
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
