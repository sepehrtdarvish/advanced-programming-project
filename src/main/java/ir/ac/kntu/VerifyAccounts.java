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

public class VerifyAccounts {

    @FXML
    private VBox transactionContainer;

    private List<PayaTransaction> payaTransactions;
    private List<CheckBox> checkBoxList = new ArrayList<>();

    public void initialize() {
        payaTransactions = BankSystem.getPayaTransactions();

        for (BankAccount bankAccount : BankSystem.getBankAccounts().values()) {
            if (!bankAccount.getIsVerified()) {
                HBox hBox = new HBox();
                Label label = new Label(bankAccount.toString());
                CheckBox checkBox = new CheckBox();
                checkBoxList.add(checkBox);
                hBox.getChildren().addAll(label, checkBox);
                transactionContainer.getChildren().add(hBox);
            }
        }
    }

    @FXML
    private void handleSubmit(ActionEvent event) {
        List<BankAccount> bankAccountList = new ArrayList<>(BankSystem.getBankAccounts().values());
        List<BankAccount> bankAccountListSelectd = new ArrayList<>();
        for (BankAccount bankAccount: BankSystem.getBankAccounts().values()){
            if(!bankAccount.getIsVerified()){
                bankAccountListSelectd.add(bankAccount);
            }
        }
        for (int i = 0; i < checkBoxList.size(); i++) {
            if (checkBoxList.get(i).isSelected()) {
                bankAccountListSelectd.get(i).setVerified(true);
            }
        }
        SceneManager.getInstance().changeScene("ManagerMenu.fxml");

    }

    @FXML
    private void handleBack(ActionEvent event) {
        SceneManager.getInstance().changeScene("ManagerMenu.fxml");
    }
}
