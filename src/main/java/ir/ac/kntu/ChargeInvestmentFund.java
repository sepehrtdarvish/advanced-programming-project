package Bank;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.util.Objects;

public class ChargeInvestmentFund {

    @FXML
    private Label variableLabel;

    @FXML
    private TextField firstInputField;

    @FXML
    private TextField secondInputField;


    private StringProperty variable = new SimpleStringProperty();

    @FXML
    private void initialize() {
        variableLabel.textProperty().bind(variable);
    }

    @FXML
    private void handleBackAction(ActionEvent event) {
        SceneManager.getInstance().changeScene("UserMenu.fxml");
    }

    @FXML
    private void handleSubmitAction(ActionEvent event) {
        int index = Integer.parseInt(firstInputField.getText());
        double amount = Double.parseDouble(secondInputField.getText());
        if (amount > UserWorking.bankAccount.balance){
            showAlert("error", "more than you balance");
        } else {
            InvestmentFund investmentFund = UserWorking.bankAccount.getInvestmentFund().get(index - 1);
            if (Objects.equals(investmentFund.getFundType(), FundType.REMAINING) || Objects.equals(investmentFund.getLock(), true)) {
                showAlert("error", "you cant charge this investment funds");
            } else {
                investmentFund.setBalance(investmentFund.getBalance() + amount);
                UserWorking.bankAccount.easyWithdraw(amount);
                SceneManager.getInstance().changeScene("UserMenu.fxml");
            }
        }

    }

    public void setVariable(String newValue) {
        variable.set(newValue);
    }

    public String getVariable() {
        return variable.get();
    }

    public StringProperty variableProperty() {
        return variable;
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
