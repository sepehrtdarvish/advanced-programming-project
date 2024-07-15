package Bank;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.DialogPane;

public class ContactOptions {

    @FXML
    private void handleShowContacts() {
        SceneManager.getInstance().changeScene("ShowContactsPage.fxml");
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
    private void handleAddContacts() {
        SceneManager.getInstance().changeScene("AddContacts.fxml");
    }


    @FXML
    private void handleBack() {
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
