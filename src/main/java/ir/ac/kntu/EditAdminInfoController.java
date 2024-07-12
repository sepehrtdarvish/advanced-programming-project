package ir.ac.kntu;


import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;

public class EditAdminInfoController {

    @FXML
    private Label dynamicLabel;

    @FXML
    private TextField inputField;

    @FXML
    private TextField nameField;

    @FXML
    private TextField lastNameField;

    @FXML
    private TextField phoneNumberField;

    @FXML
    private TextField NationalNumberField;

    @FXML
    private TextField passwordField;

    @FXML
    private Button submitButton;

    @FXML
    private void handleBackButtonAction(){
        SceneManager.getInstance().changeScene("ManagerMenu.fxml");
    }

    @FXML
    private void handleSubmitButtonAction() {
        int index = Integer.parseInt(inputField.getText());
        String name = nameField.getText();
        String lastName = lastNameField.getText();
        String phoneNumber = phoneNumberField.getText();
        String nationalNumber = NationalNumberField.getText();
        String password = passwordField.getText();

        List<Admin> adminList = new ArrayList<>(BankSystem.getAdmins().values());
        Admin admin = adminList.get(index-1);
        if (!Objects.equals(name, "")){
            admin.setFirstName(name);
        }
        if (!Objects.equals(lastName, "")){
            admin.setLastName(lastName);
        }
        if (!Objects.equals(phoneNumber, "")){
            admin.setPhoneNumber(phoneNumber);
        }
        if (!Objects.equals(nationalNumber, "")){
            admin.setNationalCode(nationalNumber);
        }
        if (!Objects.equals(password, "")){
            admin.setPassword(password);
        }


    }

    public void setDynamicLabelText(String text) {
        dynamicLabel.setText(text);
    }


}

