package ir.ac.kntu;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;

public class TransferMoneyOptionsController {

    @FXML
    private VBox root;

    @FXML
    private void handleCardToCard() {
        SceneManager.getInstance().changeScene("TransferCardToCard.fxml");
    }

    @FXML
    private void handleInterbankBridge() {
        SceneManager.getInstance().changeScene("InterbankBridgeTransfer.fxml");
    }

    @FXML
    private void handleStableInterbank() {
        SceneManager.getInstance().changeScene("StableInterbankTransfer.fxml");
    }

    @FXML
    private void handleFeriToFeri() {
        // کد مربوط به انتقال فوری به فوری
        System.out.println("Feri to Feri selected");
    }

    @FXML
    private void handleBack() {
        SceneManager.getInstance().changeScene("UserMenu.fxml");
    }
}
