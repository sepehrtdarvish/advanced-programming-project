package ir.ac.kntu;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.Alert.AlertType;

import java.util.Date;

public class CreateInvestmentFundPageController {

    @FXML
    private RadioButton option1;

    @FXML
    private RadioButton option2;

    @FXML
    private RadioButton option3;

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
    }

    @FXML
    private void handleSubmitAction(ActionEvent event) {
        RadioButton selectedRadioButton = (RadioButton) optionsGroup.getSelectedToggle();
        if (selectedRadioButton != null) {
            String selectedOption = selectedRadioButton.getText();
            String inputText = inputField.getText();
            String message = "";

            switch (selectedOption) {
                case "Option 1":
                    InvestmentFund investmentFund1 = new InvestmentFund(inputText, FundType.SAVINGS, false);
                    UserWorking.bankAccount.addInvestmentFund(investmentFund1);
                    SceneManager.getInstance().changeScene("UserMenu.fxml");
                    break;
                case "Option 2":
                    InvestmentFund investmentFund2 = new InvestmentFund(inputText, FundType.REMAINING, false);
                    UserWorking.bankAccount.addInvestmentFund(investmentFund2);
                    SceneManager.getInstance().changeScene("UserMenu.fxml");
                    break;
                case "Option 3":
                    InvestmentFund investmentFund3 = new InvestmentFund(inputText, FundType.BONUS, false);
                    UserWorking.bankAccount.addInvestmentFund(investmentFund3);
                    SceneManager.getInstance().changeScene("UserMenu.fxml");
                    break;

            }
        } else {
            showAlert("Error", "No option selected.");
        }
    }

    @FXML
    private void handleBackAction(ActionEvent event) {
        SceneManager.getInstance().changeScene("InvestmentFundOptionPage.fxml");
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

}
