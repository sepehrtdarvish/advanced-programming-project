package Bank;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class NewLoanController {

    @FXML
    private TextField firstNameField;

    @FXML
    private TextField lastNameField;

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

        String amount = firstNameField.getText();
        String months = lastNameField.getText();

        Loan loan = new Loan(Double.parseDouble(amount), UserWorking.bankAccount, Integer.parseInt(months));
        UserWorking.bankAccount.addLoan(loan);
        SceneManager.getInstance().changeScene("LoansOptions.fxml");

    }


    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    @FXML
    private void handleSubmit() {

    }
}
