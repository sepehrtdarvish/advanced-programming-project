package ir.ac.kntu;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
public class AccountBalancePageController {

    @FXML
    private Label variableLabel;

    private StringProperty variable = new SimpleStringProperty();

    @FXML
    private void initialize() {
        variableLabel.textProperty().bind(variable);
    }

    public void setVariable(String newValue) {
        variable.set(newValue);
    }

    public String getVariable() {
        return variable.get();
    }

    public StringProperty variableProperty() {
        return variable;
    }

    @FXML
    private void handleBack(ActionEvent event) {
        SceneManager.getInstance().changeScene("UserMenu.fxml");
    }
}
