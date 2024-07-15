package Bank;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;

public class InvestmentFundOptionsPageController {

    @FXML
    private void handleButton1Action() {
        SceneManager.getInstance().changeScene("MyInvestmentFundPage.fxml");
        MyInvestmentFundPageController controller = (MyInvestmentFundPageController) SceneManager.getInstance().getCurrentController();
        String string = "";
        for (InvestmentFund investmentFund : UserWorking.bankAccount.getInvestmentFund()) {
            string += investmentFund.toString() + "\n" + "---------------------------------------------\n\n";
        }
        if (controller != null) {
            controller.setVariable(string);
        }
    }

    @FXML
    private void handleButton2Action() {
        SceneManager.getInstance().changeScene("CreateInvestmentFundPage.fxml");
    }

    @FXML
    private void handleButton3Action() {
        SceneManager.getInstance().changeScene("ChargeInvestmentFund.fxml");
        ChargeInvestmentFund controller = (ChargeInvestmentFund) SceneManager.getInstance().getCurrentController();
        String string = "";
        int i = 0;
        for (InvestmentFund investmentFund : UserWorking.bankAccount.getInvestmentFund()) {
            i += 1;
            string += i + "- " + investmentFund.toString() + "\n" + "---------------------------------------------\n\n";
        }
        if (controller != null) {
            controller.setVariable(string);
        }
    }

    @FXML
    private void handleButton4Action() {
        SceneManager.getInstance().changeScene("WithdrawInvestmentFund.fxml");
        WithdrawInvestmentFund controller = (WithdrawInvestmentFund) SceneManager.getInstance().getCurrentController();
        String string = "";
        int i = 0;
        for (InvestmentFund investmentFund : UserWorking.bankAccount.getInvestmentFund()) {
            i += 1;
            string += i + "- " + investmentFund.toString() + "\n" + "---------------------------------------------\n\n";
        }
        if (controller != null) {
            controller.setVariable(string);
        }    }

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
