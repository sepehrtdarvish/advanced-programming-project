package Bank;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.DialogPane;

public class SIMCardOptionsController {

    @FXML
    private void handleMySIM() {
        SceneManager.getInstance().changeScene("ShowSIMCardCredit.fxml");
        ShowSIMCardCredit controller = (ShowSIMCardCredit) SceneManager.getInstance().getCurrentController();
        if (controller != null) {
            controller.setVariable(String.valueOf(UserWorking.bankAccount.getSimCard()));
        }    }

    @FXML
    private void handleChargeSIM() {
        SceneManager.getInstance().changeScene("ChargeSIMCardOptions.fxml");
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
