package ir.ac.kntu;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.DialogPane;

public class AdminMenuController {

    @FXML
    private void handleViewBankAccounts(ActionEvent event) {
        String bankAccsInStr = "";
        for (BankAccount bankAccount: BankSystem.getBankAccounts().values()){
            bankAccsInStr += (bankAccount.toString() + "\n");
        }
        SceneManager.getInstance().changeScene("ShowBankAccounts.fxml");
        ShowBankAccountsController controller = (ShowBankAccountsController) SceneManager.getInstance().getCurrentController();
        if (controller != null) {
            controller.setVariable(bankAccsInStr);
        }

    }

    @FXML
    private void handleEditUserProfiles(ActionEvent event) {
        String bankAccsInStr = "";
        for (BankAccount bankAccount: BankSystem.getBankAccounts().values()){
            bankAccsInStr += (bankAccount.toString() + "\n");
        }
        SceneManager.getInstance().changeScene("ShowBankAccounts.fxml");
        ShowBankAccountsController controller = (ShowBankAccountsController) SceneManager.getInstance().getCurrentController();
        if (controller != null) {
            controller.setVariable(bankAccsInStr);
        }

    }

    @FXML
    private void handleViewSupportMessages(ActionEvent event) {
        String supports = "";
        for (Support support : BankSystem.getSupportMessages()) {
            if (UserWorking.admin.getSupportTypeList().contains(support.getSupportType())) {
                supports += (support.toString() + "\n");
            }
        }
        SceneManager.getInstance().changeScene("ShowSupportMessages.fxml");
        ShowSupportMessagesController controller = (ShowSupportMessagesController) SceneManager.getInstance().getCurrentController();
        if (controller != null) {
            controller.setVariable(supports);
        }
    }


    @FXML
    private void handleBankTreasury(ActionEvent event) {
        showAlert("Bank Treasury", "Navigating to bank treasury page.");
        String string = String.valueOf(BankSystem.getTreasury());
        BankTreasuryPageController controller = (BankTreasuryPageController) SceneManager.getInstance().getCurrentController();
        if (controller != null) {
            controller.setVariable(string);
        }

    }

    @FXML
    private void handleLogOut(ActionEvent event) {
        showAlert("Log out", "Logging out.");
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

}
