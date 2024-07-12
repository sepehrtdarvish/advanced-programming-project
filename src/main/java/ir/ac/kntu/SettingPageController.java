package ir.ac.kntu;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class SettingPageController {

    @FXML
    private Label label1;

    @FXML
    private Label label2;

    @FXML
    private Label label3;

    @FXML
    private TextField textField1;

    @FXML
    private TextField textField2;

    @FXML
    private TextField textField3;

    @FXML
    private void updateVariable1() {
        BankSystem.setCommissionCardToCard(Double.parseDouble(textField1.getText()));
    }

    @FXML
    private void updateVariable2() {
        BankSystem.setCommissionInterbankBridge(Integer.parseInt(textField2.getText()));
    }

    @FXML
    private void updateVariable3() {
        BankSystem.setCommissionPaya(Integer.parseInt(textField3.getText()));
    }

    @FXML
    private void BackButton() {
        SceneManager.getInstance().changeScene("ManagerMenu.fxml");
    }

    public void setVariable1(String text) {
        label1.setText(text);
    }

    public void setVariable2(String text) {
        label2.setText(text);
    }

    public void setVariable3(String text) {
        label3.setText(text);
    }
}
