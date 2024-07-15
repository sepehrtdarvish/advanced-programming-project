package Bank;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.Alert.AlertType;

import java.util.Date;

public class SupportOptionsPageController {

    @FXML
    private RadioButton option1;

    @FXML
    private RadioButton option2;

    @FXML
    private RadioButton option3;

    @FXML
    private RadioButton option4;

    @FXML
    private TextField inputField;

    @FXML
    private ToggleGroup optionsGroup;

    @FXML
    private void initialize() {
        optionsGroup = new ToggleGroup();
        option1.setToggleGroup(optionsGroup);
        option2.setToggleGroup(optionsGroup);
        option3.setToggleGroup(optionsGroup);
        option4.setToggleGroup(optionsGroup);
    }

    @FXML
    private void handleSubmitAction(ActionEvent event) {
        RadioButton selectedRadioButton = (RadioButton) optionsGroup.getSelectedToggle();
        if (selectedRadioButton != null) {
            String selectedOption = selectedRadioButton.getText();
            String inputText = inputField.getText();

            switch (selectedOption) {
                case "Transfer Problems":
                    Support support1 = new Support(inputText, new Date(), UserWorking.bankAccount, SupportType.transferProblems);
                    BankSystem.addSupportMessage(support1);
                    System.out.println(support1.supportToString());
                    SceneManager.getInstance().changeScene("UserMenu.fxml");
                    break;
                case "Profile Edit Problems":
                    Support support2 = new Support(inputText, new Date(), UserWorking.bankAccount, SupportType.profileEditProblems);
                    BankSystem.addSupportMessage(support2);
                    SceneManager.getInstance().changeScene("UserMenu.fxml");
                    break;
                case "Transaction Problems":
                    Support support3 = new Support(inputText, new Date(), UserWorking.bankAccount, SupportType.transactionProblems);
                    BankSystem.addSupportMessage(support3);
                    SceneManager.getInstance().changeScene("UserMenu.fxml");
                    break;
                case "Profit Problems":
                    Support support4 = new Support(inputText, new Date(), UserWorking.bankAccount, SupportType.profitProblems);
                    BankSystem.addSupportMessage(support4);
                    SceneManager.getInstance().changeScene("UserMenu.fxml");
                    break;
            }
            SceneManager.getInstance().changeScene("UserMenu.fxml");
        } else {
            showAlert("Error", "No option selected.");
        }
    }

    @FXML
    private void handleBackAction(ActionEvent event) {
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
