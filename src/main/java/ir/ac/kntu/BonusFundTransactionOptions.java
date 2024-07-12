package ir.ac.kntu;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.DialogPane;

public class BonusFundTransactionOptions {

    @FXML
    private void handleButton1Action(ActionEvent event) {
        for(BonusFundTransaction bonFundTrns: BankSystem.getBonusTransactions()){
            bonFundTrns.getInvestmentFund().setBalance(bonFundTrns.getInvestmentFund().getBalance() + bonFundTrns.getInvestmentFund().getBalance() * BankSystem.getBonusFundPlus());
            bonFundTrns.paidPlus();
        }
    }

    @FXML
    private void handleButton2Action(ActionEvent event) {
        SceneManager.getInstance().changeScene("PayaOnByOn.fxml");
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

}
