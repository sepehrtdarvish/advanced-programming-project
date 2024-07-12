package ir.ac.kntu;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.DialogPane;

public class InvestmentFundOptionsPageController {

    @FXML
    private Button button1;

    @FXML
    private Button button2;

    @FXML
    private Button button3;

    @FXML
    private Button button4;

    @FXML
    private void handleButton1Action() {
        SceneManager.getInstance().changeScene("MyInvestmentFundsPage.fxml");
        MyInvestmentFundPageController controller = (MyInvestmentFundPageController) SceneManager.getInstance().getCurrentController();
        String string = "";
        for (InvestmentFund investmentFund: UserWorking.bankAccount.getInvestmentFund()){
            string += investmentFund.toString() + "\n" + "---------------------------------------------\n\n";
        }
        if (controller != null) {
            controller.setVariable(String.valueOf(UserWorking.bankAccount.balance));
        }
    }

    @FXML
    private void handleButton2Action() {
        SceneManager.getInstance().changeScene("Create.fxml");
        //showAlert("Button 2 clicked!");
    }

    @FXML
    private void handleButton3Action() {
        //showAlert("Button 3 clicked!");
    }

    @FXML
    private void handleButton4Action() {
        //showAlert("Button 4 clicked!");
    }

    private void handleBackAction() {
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
