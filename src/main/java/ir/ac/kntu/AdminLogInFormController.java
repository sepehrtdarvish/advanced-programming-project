package ir.ac.kntu;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class AdminLogInFormController {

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

        Admin admin = BankSystem.getAdmins().get(phoneNumber);
        if (admin.getPassword().equals(password)) {
            if (admin.getAdminType().equals(AdminType.Manager)) {
                UserWorking.admin = admin;
                SceneManager.getInstance().changeScene("ManagerMenu.fxml");
            }
            if (admin.getAdminType().equals(AdminType.MassageSupporter)) {
                UserWorking.admin = admin;
                SceneManager.getInstance().changeScene("AdminMenu.fxml");
            }
        } else {
            passwordError.setText("invalid");
        }
    }
}
