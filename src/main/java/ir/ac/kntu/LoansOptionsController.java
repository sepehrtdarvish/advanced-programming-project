package Bank;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;

public class LoansOptionsController {

    @FXML
    private void handleButton1Action() {
        SceneManager.getInstance().changeScene("MyLons.fxml");
        MyLoans controller = (MyLoans) SceneManager.getInstance().getCurrentController();
        String string = "";
        for (Loan loan : UserWorking.bankAccount.getLoans()) {
            string += loan.loanToString() + "\n" + "---------------------------------------------\n\n";
        }
        if (controller != null) {
            controller.setVariable(string);
        }
    }

    @FXML
    private void handleButton2Action() {
        SceneManager.getInstance().changeScene("NewLoan.fxml");
    }

    @FXML
    private void handleButton3Action() {
        // Implement functionality for Button 3
    }

    @FXML
    private void handleButton4Action() {
        // Implement functionality for Button 4
    }

    @FXML
    private void handleBackAction() {
        SceneManager.getInstance().changeScene("UserMenu.fxml");
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
