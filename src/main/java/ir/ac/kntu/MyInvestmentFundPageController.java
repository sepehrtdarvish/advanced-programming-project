package ir.ac.kntu;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class MyInvestmentFundPageController {

    @FXML
    private Label variableLabel;

    private StringProperty variable = new SimpleStringProperty();

    @FXML
    private void initialize() {
        variableLabel.textProperty().bind(variable);
    }

    @FXML
    private void handleSubmit(ActionEvent event) {
        SceneManager.getInstance().changeScene("UserMenu.fxml");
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
}
