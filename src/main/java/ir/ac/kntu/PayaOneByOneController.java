package Bank;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

import java.util.ArrayList;
import java.util.List;

public class PayaOneByOneController {

    @FXML
    private VBox transactionContainer;

    private List<PayaTransaction> payaTransactions;
    private List<CheckBox> checkBoxList = new ArrayList<>();

    public void initialize() {
        payaTransactions = BankSystem.getPayaTransactions();

        for (PayaTransaction transaction : payaTransactions) {
            if (!transaction.getDone()) {
                HBox hBox = new HBox();
                Label label = new Label(transaction.toString());
                CheckBox checkBox = new CheckBox();
                checkBoxList.add(checkBox);
                hBox.getChildren().addAll(label, checkBox);
                transactionContainer.getChildren().add(hBox);
            }
        }
    }

    @FXML
    private void handleSubmit(ActionEvent event) {
        List<PayaTransaction> selectedTransactions = new ArrayList<>();
        for (PayaTransaction payaTransaction: BankSystem.getPayaTransactions()){
            if(!payaTransaction.getDone()){
                selectedTransactions.add(payaTransaction);
            }
        }
        for (int i = 0; i < checkBoxList.size(); i++) {
            if (checkBoxList.get(i).isSelected()) {
                BankSystem.doPayaTransaction(selectedTransactions.get(i));
                selectedTransactions.get(i).setDone(true);
            } else {
                payaTransactions.get(i).setDone(true);
            }
        }
    }

    @FXML
    private void handleBack(ActionEvent event) {
        SceneManager.getInstance().changeScene("ManagerMenu.fxml");
    }
}
