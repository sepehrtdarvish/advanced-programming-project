package Bank;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.DialogPane;

public class ChargeSIMCardOptions {

    @FXML
    private void handleButton1() {
        SceneManager.getInstance().changeScene("SIMCardChargeWithdraw.fxml");
    }

    @FXML
    private void handleButton2() {
        SceneManager.getInstance().changeScene("AnotherSIMCardCharge.fxml");
    }

    @FXML
    private void handleButton3() {
        SceneManager.getInstance().changeScene("ChargeContactSIMCard.fxml");
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

}
