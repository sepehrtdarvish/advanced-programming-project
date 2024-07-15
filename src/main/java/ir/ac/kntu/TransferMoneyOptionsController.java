package Bank;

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
        SceneManager.getInstance().changeScene("FeriToFeri.fxml");
    }

    @FXML
    private void handleContact() {
        StringBuilder contacts = new StringBuilder();
        int index = 0;
        for (BankAccount contact : UserWorking.bankAccount.getContacts()) {
            index += 1;
            contacts.append(index)
                    .append("- ")
                    .append(contact.getFirstName())
                    .append(", ")
                    .append(contact.getPhoneNumber())
                    .append("\n-------------------\n");
        }

        SceneManager.getInstance().changeScene("TransferToContact.fxml");
        TransferToContact controller = (TransferToContact) SceneManager.getInstance().getCurrentController();
        if (controller != null) {
            controller.setDynamicLabelText(contacts.toString());
        }
    }


    @FXML
    private void handleBack() {
        SceneManager.getInstance().changeScene("UserMenu.fxml");
    }
}
