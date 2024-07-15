package Bank;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.util.Objects;

public class UserSignInFormController {

    @FXML
    private TextField firstNameField;

    @FXML
    private TextField lastNameField;

    @FXML
    private TextField phoneNumberField;

    @FXML
    private TextField nationalCodeField;

    @FXML
    private PasswordField passwordField;

    @FXML
    private Label firstNameError;

    @FXML
    private Label lastNameError;

    @FXML
    private Label phoneNumberError;

    @FXML
    private Label nationalCodeError;

    @FXML
    private Label passwordError;

    private Stage stage;

    public void setStage(Stage stage) {
        this.stage = stage;
    }

    @FXML
    private void handleBack() {
        SceneManager.getInstance().changeScene("StartPage.fxml");
    }

    @FXML
    private void handleSubmitButtonAction() {

        boolean isValid = true;

        String firstName = firstNameField.getText();
        String lastName = lastNameField.getText();
        String phoneNumber = phoneNumberField.getText();
        String nationalCode = nationalCodeField.getText();
        String password = passwordField.getText();

        // Reset error messages
        firstNameError.setText("");
        lastNameError.setText("");
        phoneNumberError.setText("");
        nationalCodeError.setText("");
        passwordError.setText("");

        if (!ValidDataCheck.isValidName(firstName)) {
            firstNameError.setText("invalid");
            isValid = false;
        }
        if (!ValidDataCheck.isValidName(lastName)) {
            lastNameError.setText("invalid");
            isValid = false;
        }
        if (!ValidDataCheck.isValidNumber(phoneNumber)) {
            phoneNumberError.setText("invalid");
            isValid = false;
        }
        if (!ValidDataCheck.isValidNumber(nationalCode)) {
            nationalCodeError.setText("invalid");
            isValid = false;
        }
        if (!ValidDataCheck.isValidPassword(password)) {
            passwordError.setText("invalid");
            isValid = false;
        }
        boolean valid = true;
        for (BankAccount bankAccount : BankSystem.getBankAccounts().values()) {
            if (Objects.equals(bankAccount.getPhoneNumber(), phoneNumber)) {
                showAlert("error", "phone number already exists");
                valid = false;
            }
        }
        if (isValid && valid) {
            BankAccount bankAccount = new BankAccount(firstName, lastName, phoneNumber, nationalCode, password, false);
            BankSystem.addBankAccount(bankAccount);
            BankSystem.addVerifyRequest(bankAccount);
            showAlert("Submit", "You can log in after you get verified");
            SceneManager.getInstance().changeScene("UserLogSignIn.fxml");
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
