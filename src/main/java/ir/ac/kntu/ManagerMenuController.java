package Bank;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.DialogPane;

public class ManagerMenuController {

    @FXML
    private void handleViewBankAccounts(ActionEvent event) {
            String bankAccsInStr = "";
            if (BankSystem.getBankAccounts().values().isEmpty()) {
                bankAccsInStr = "No bank accounts found!";
            }
            int i = 0;
            for (BankAccount bankAccount : BankSystem.getBankAccounts().values()) {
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
        if (UserWorking.admin.getAdminType() == AdminType.Manager) {
            SceneManager.getInstance().changeScene("AdminSignInForm.fxml");
        } else {
            showAlert("error", "you dont have access!");
        }
    }

    @FXML
    private void handleViewAdminAccounts(ActionEvent event) {
        if (UserWorking.admin.getAdminType() == AdminType.Manager) {
            StringBuilder adminInStr = new StringBuilder();
            int i = 1;
            for (Admin admin : BankSystem.getAdmins().values()) {
                adminInStr.append(i).append("- ").append(admin.toString()).append("\n");
                i += 1;
            }
            SceneManager.getInstance().changeScene("ShowAdminsPage.fxml");
            ShowAdminPageController controller = (ShowAdminPageController) SceneManager.getInstance().getCurrentController();
            controller.setVariable(adminInStr.toString());
        } else{
            showAlert("error", "you dont have access!");
        }
    }

    @FXML
    private void handleEditAdminsInfo(ActionEvent event) {
        if (UserWorking.admin.getAdminType() == AdminType.Manager) {
            StringBuilder adminInStr = new StringBuilder();
            int i = 1;
            for (Admin admin : BankSystem.getAdmins().values()) {
                adminInStr.append(i).append("- ").append(admin.toString()).append("\n");
                i += 1;
            }
            SceneManager.getInstance().changeScene("EditAdminInfo.fxml");
            EditAdminInfoController controller = (EditAdminInfoController) SceneManager.getInstance().getCurrentController();
            if (controller != null) {
                controller.setDynamicLabelText(adminInStr.toString());
            }
        } else{
            showAlert("error", "you dont have access!");
        }
    }

    @FXML
    private void handleEditBankAccountsInfo(ActionEvent event) {
        StringBuilder bankAccsInStr = new StringBuilder();
        int i = 1;
        for (BankAccount bankAccount: BankSystem.getBankAccounts().values()){
            bankAccsInStr.append(i).append("- ").append(bankAccount.toString()).append("\n");
            i += 1;
        }
        SceneManager.getInstance().changeScene("EditBankAccountInfo.fxml");
        EditBankAccountInfo controller = (EditBankAccountInfo) SceneManager.getInstance().getCurrentController();
        if (controller != null) {
            controller.setDynamicLabelText(bankAccsInStr.toString());
        }
    }

    @FXML
    private void handleViewSupportMessage(ActionEvent event) {
        StringBuilder bankAccsInStr = new StringBuilder();
        for (Support support : BankSystem.getSupportMessages()) {
            if (UserWorking.admin.getSupportTypeList().contains(support.getSupportType())) {
                bankAccsInStr.append(support.supportToString()).append("\n");
            }
        }
        SceneManager.getInstance().changeScene("ShowSupportMessages.fxml");
        ShowSupportMessagesController controller = (ShowSupportMessagesController) SceneManager.getInstance().getCurrentController();
        if (controller != null) {
            controller.setVariable(bankAccsInStr.toString());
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
    private void handleVerifyAccounts(ActionEvent event) {
        SceneManager.getInstance().changeScene("VerifyAccounts.fxml");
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

