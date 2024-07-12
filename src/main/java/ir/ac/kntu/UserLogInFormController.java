package ir.ac.kntu;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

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
            SceneManager.getInstance().changeScene("UserMenu.fxml");
            UserWorking.bankAccount = bankAccount;
        } else {
            passwordError.setText("invalid");
        }

            // Assume the validation passes and proceed
    }
}
