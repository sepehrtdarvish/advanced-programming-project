package ir.ac.kntu;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.DialogPane;

public class ChargeSIMCardOptions {

    @FXML
    private void handleButton1() {
        //showAlert("Button 1 clicked!");
    }

    @FXML
    private void handleButton2() {
        //showAlert("Button 2 clicked!");
    }

    @FXML
    private void handleButton3() {
        //showAlert("Button 3 clicked!");
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

}
