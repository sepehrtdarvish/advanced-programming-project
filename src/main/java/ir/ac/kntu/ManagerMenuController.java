package ir.ac.kntu;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.DialogPane;

public class ManagerMenuController {

    @FXML
    private void handleViewBankAccounts(ActionEvent event) {
        String bankAccsInStr = "" ;
        if (BankSystem.getBankAccounts().values().isEmpty()){
            bankAccsInStr = "No bank accounts found!";
        }
        int i = 0;
        for (BankAccount bankAccount: BankSystem.getBankAccounts().values()){
            bankAccsInStr += (i + "- " + bankAccount.toString() + "\n");
            i += 1;
        }
        SceneManager.getInstance().changeScene("ShowBankAccounts.fxml");
        ShowBankAccountsController controller = (ShowBankAccountsController) SceneManager.getInstance().getCurrentController();
        if (controller != null) {
            controller.setVariable(bankAccsInStr);
        }
    }

    @FXML
    private void handleAddAdmin(ActionEvent event) {
        SceneManager.getInstance().changeScene("AdminSignInForm.fxml");
    }

    @FXML
    private void handleViewAdminAccounts(ActionEvent event) {
        StringBuilder adminInStr = new StringBuilder();
        int i = 1;
        for (Admin admin: BankSystem.getAdmins().values()){
            adminInStr.append(i).append("- ").append(admin.toString()).append("\n");
            i += 1;
        }
        SceneManager.getInstance().changeScene("ShowAdminsPage.fxml");
        ShowAdminPageController controller = (ShowAdminPageController) SceneManager.getInstance().getCurrentController();
        controller.setVariable(adminInStr.toString());
    }

    @FXML
    private void handleEditAdminsInfo(ActionEvent event) {
        StringBuilder adminInStr = new StringBuilder();
        int i = 1;
        for (Admin admin: BankSystem.getAdmins().values()){
            adminInStr.append(i).append("- ").append(admin.toString()).append("\n");
            i += 1;
        }
        SceneManager.getInstance().changeScene("EditAdminInfo.fxml");
        EditAdminInfoController controller = (EditAdminInfoController) SceneManager.getInstance().getCurrentController();
        if (controller != null) {
            controller.setDynamicLabelText(adminInStr.toString());
        }
    }

    @FXML
    private void handleEditBankAccountsInfo(ActionEvent event) {
        String bankAccsInStr = "" ;
        if (BankSystem.getBankAccounts().values().isEmpty()){
            bankAccsInStr = "No bank accounts found!";
        }
        int i = 0;
        for (BankAccount bankAccount: BankSystem.getBankAccounts().values()){
            bankAccsInStr += (i + "- " + bankAccount.toString() + "\n");
            i += 1;
        }
        SceneManager.getInstance().changeScene("ShowBankAccounts.fxml");
        ShowBankAccountsController controller = (ShowBankAccountsController) SceneManager.getInstance().getCurrentController();
        if (controller != null) {
            controller.setVariable(bankAccsInStr);
        }    }

    @FXML
    private void handleViewSupportMessage(ActionEvent event) {
        String bankAccsInStr = "";
        for (Support support : BankSystem.getSupportMessages()) {
            bankAccsInStr += (support.toString() + "\n");
        }
        SceneManager.getInstance().changeScene("ShowSupportMessages.fxml");
        ShowSupportMessagesController controller = (ShowSupportMessagesController) SceneManager.getInstance().getCurrentController();
        if (controller != null) {
            controller.setVariable(bankAccsInStr);
        }
    }

    @FXML
    private void handleBankTreasury(ActionEvent event) {
        SceneManager.getInstance().changeScene("ShowBankTreasury.fxml");
        ShowBankTreasury controller = (ShowBankTreasury) SceneManager.getInstance().getCurrentController();
        if (controller != null) {
            controller.setVariable(String.valueOf(BankSystem.getTreasury()));
        }
    }

    @FXML
    private void handleSettings(ActionEvent event) {
        SceneManager.getInstance().changeScene("SettingPage.fxml");
        SettingPageController controller = (SettingPageController) SceneManager.getInstance().getCurrentController();
        if (controller != null) {
            controller.setVariable1("commission CardToCard");
            controller.setVariable2("commission InterbankBridge");
            controller.setVariable3("commission paya");
        }
    }

    @FXML
    private void handlePayaTransactions(ActionEvent event) {
        SceneManager.getInstance().changeScene("PayaTransactionOptions.fxml");
    }

    @FXML
    private void handleBonusFunds(ActionEvent event) {
        //showAlert("Bonus Funds");
    }

    @FXML
    private void handleLogOut(ActionEvent event) {
        UserWorking.admin = null;
        SceneManager.getInstance().changeScene("StartPage.fxml");
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

}

