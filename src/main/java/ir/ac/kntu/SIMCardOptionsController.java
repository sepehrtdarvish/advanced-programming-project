package ir.ac.kntu;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.DialogPane;

public class SIMCardOptionsController {

    @FXML
    private void handleMySIM() {
        //showAlert("Your SIM Card Credit:\n" + String.valueOf(UserWorking.bankAccount.getSimCard()));
    }

    @FXML
    private void handleChargeSIM() {
        //showAlert("Button 2 clicked!");
    }

    @FXML
    private void handleBack() {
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
