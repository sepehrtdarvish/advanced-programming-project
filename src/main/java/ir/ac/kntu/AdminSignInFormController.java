package Bank;

import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class AdminSignInFormController {

    @FXML
    private CheckBox option1, option2, option3, option4, option5;

    @FXML
    private RadioButton option6, option7;

    @FXML
    private TextField firstNameField, lastNameField, phoneNumberField, nationalCodeField;

    @FXML
    private PasswordField passwordField;

    @FXML
    private Label firstNameError, lastNameError, phoneNumberError, nationalCodeError, passwordError;

    @FXML
    private ToggleGroup optionsGroup2;

    @FXML
    private void initialize() {
        optionsGroup2 = new ToggleGroup();
        option6.setToggleGroup(optionsGroup2);
        option7.setToggleGroup(optionsGroup2);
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
            firstNameError.setText("Invalid");
            isValid = false;
        }
        if (!ValidDataCheck.isValidName(lastName)) {
            lastNameError.setText("Invalid");
            isValid = false;
        }
        if (!ValidDataCheck.isValidNumber(phoneNumber)) {
            phoneNumberError.setText("Invalid");
            isValid = false;
        }
        if (!ValidDataCheck.isValidNumber(nationalCode)) {
            nationalCodeError.setText("Invalid");
            isValid = false;
        }
        if (!ValidDataCheck.isValidPassword(password)) {
            passwordError.setText("Invalid");
            isValid = false;
        }

        boolean valid = true;
        for (Admin admin : BankSystem.getAdmins().values()) {
            if (Objects.equals(admin.getPhoneNumber(), phoneNumber)) {
                showAlert("error", "phone number already exists");
                valid = false;
            }
        }

        List<SupportType> supportTypes = getSelectedSupportTypes();
        AdminType adminType = getSelectedAdminType();

        if (supportTypes.isEmpty()) {
            showAlert("Error", "Please select at least one support type.");
            isValid = false;
        }

        if (isValid && valid) {
            Admin admin = new Admin(firstName, lastName, phoneNumber, nationalCode, password, adminType, supportTypes);
            BankSystem.addAdmin(admin);
            SceneManager.getInstance().changeScene("ManagerMenu.fxml");
        }
    }

    @FXML
    private void handleBackButtonAction() {
        SceneManager.getInstance().changeScene("ManagerMenu.fxml");
    }

    private List<SupportType> getSelectedSupportTypes() {
        List<SupportType> supportTypes = new ArrayList<>();

        if (option1.isSelected()) supportTypes.add(SupportType.transferProblems);
        if (option2.isSelected()) supportTypes.add(SupportType.profileEditProblems);
        if (option3.isSelected()) supportTypes.add(SupportType.transactionProblems);
        if (option4.isSelected()) supportTypes.add(SupportType.profitProblems);
        if (option5.isSelected()) supportTypes.add(SupportType.verifyRequest);

        return supportTypes;
    }


    private AdminType getSelectedAdminType() {
        if (option6.isSelected()) return AdminType.Manager;
        if (option7.isSelected()) return AdminType.MassageSupporter;
        return null;
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

}
