package Bank;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import java.util.Map;

public class AddContactsController {

    @FXML
    private TextField inputField1;

    @FXML
    private void handleSubmit() {
        String phoneNumber = inputField1.getText();
        if (BankSystem.getBankAccounts().containsKey(phoneNumber)) {
            BankAccount bankAccount = getValueByKey(BankSystem.getBankAccounts(), phoneNumber);
            UserWorking.bankAccount.addContact(bankAccount);
            SceneManager.getInstance().changeScene("UserMenu.fxml");
        } else {
            showAlert("Error", "There is no bank account with this number!");
        }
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

    private BankAccount getValueByKey(Map<String, BankAccount> map, String key) {
        return map.get(key);
    }
}
