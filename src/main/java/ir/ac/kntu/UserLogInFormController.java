package Bank;

import javafx.fxml.FXML;
import javafx.scene.control.*;

public class UserLogInFormController {

    @FXML
    private TextField phoneNumberField;

    @FXML
    private PasswordField passwordField;

    @FXML
    private Label phoneNumberError;

    @FXML
    private Label passwordError;

    @FXML
    private Button backButton;

    @FXML
    private void handleBackButtonAction() {
        SceneManager.getInstance().changeScene("StartPage.fxml");
    }

    @FXML
    private void handleSubmitButtonAction() {
        String phoneNumber = phoneNumberField.getText();
        String password = passwordField.getText();

        BankAccount bankAccount = BankSystem.getBankAccounts().get(phoneNumber);
        if (bankAccount.getPassword().equals(password)) {
            if(bankAccount.getIsVerified()) {
                SceneManager.getInstance().changeScene("UserMenu.fxml");
                UserWorking.bankAccount = bankAccount;
            } else{
                showAlert("error", "not Verified yet");
            }
        } else {
            passwordError.setText("invalid");
        }

    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
