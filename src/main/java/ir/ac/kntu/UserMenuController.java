package ir.ac.kntu;


import javafx.fxml.FXML;

public class UserMenuController {

    @FXML
    private void handleAccountRecharge() {
        SceneManager.getInstance().changeScene("AccountRechargePage.fxml");
    }

    @FXML
    private void handleTransferToAnotherCard() {
        SceneManager.getInstance().changeScene("TransferMoneyOptions.fxml");
    }

    @FXML
    private void handleWithdrawalFromAccount() {
        SceneManager.getInstance().changeScene("WithdrawPage.fxml");
    }

    @FXML
    private void handleAccountBalance() {
        SceneManager.getInstance().changeScene("AccountBalancePage.fxml");
        AccountBalancePageController controller = (AccountBalancePageController) SceneManager.getInstance().getCurrentController();
        if (controller != null) {
            controller.setVariable(String.valueOf(UserWorking.bankAccount.balance));
        }

    }

    @FXML
    private void handleGetTransactions() {
        SceneManager.getInstance().changeScene("ShowTransactionPage.fxml");
        String trnxInString = "";
        for (Transaction transaction: UserWorking.bankAccount.getTransactions()){
            switch (transaction.getTransactionType()) {
                case deposit:
                    trnxInString += "\n" + transaction.depositToString();
                    break;
                case withdraw:
                    trnxInString += "\n" + transaction.withdrawToString();
                    break;
                case transferDeposit:
                    trnxInString += "\n" + transaction.transferDepositToString();
                    break;
                case transferWithdraw:
                    trnxInString += "\n" + transaction.transferWithdrawToString();
                    break;
                default:
                    //
            }
        }
        ShowTransactionsPageController controller = (ShowTransactionsPageController) SceneManager.getInstance().getCurrentController();
        if (controller != null) {
            controller.setVariable(trnxInString);
        }

    }

    @FXML
    private void handleContacts() {
        SceneManager.getInstance().changeScene("ShowTransactionPage.fxml");
        String string = "";
        int index = 0;
        for (BankAccount bankAccount: UserWorking.bankAccount.getContacts()){
            index += 1;
            string += ("-------------------------------------------------  " + index + "\nAccount Number: " + bankAccount.getAccountNumber() + "\nName: " + bankAccount.getFirstName() + " " + bankAccount.getLastName() + "\nPhone Number: " + bankAccount.getPhoneNumber() + "\n-------------------------------------------------");
        }
        ShowContactsPageController controller = (ShowContactsPageController) SceneManager.getInstance().getCurrentController();
        if (controller != null) {
            controller.setVariable(string);
        }

    }

    @FXML
    private void handleGetSupport() {
        SceneManager.getInstance().changeScene("SupportOptionsPage.fxml");
    }

    @FXML
    private void handleInvestmentFunds() {
        SceneManager.getInstance().changeScene("InvestmentFundOptionsPage.fxml");
    }

    @FXML
    private void handlePhoneCredit() {
        // منطق مربوط به Phone Credit را اینجا بنویسید
    }

    @FXML
    private void handleLogOut() {
        UserWorking.bankAccount = null;
        SceneManager.getInstance().changeScene("StartPage.fxml");
    }
}
