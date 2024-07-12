package ir.ac.kntu;

import javafx.fxml.FXML;
import javafx.scene.control.Button;

public class StartPageController {

    @FXML
    private Button userLogInButton;

    @FXML
    private Button adminLogInButton;

    @FXML
    private void handleUserLogInButtonAction() {
        SceneManager.getInstance().changeScene("UserLogSignIn.fxml");
    }

    @FXML
    private void handleAdminLogInButtonAction() {
        SceneManager.getInstance().changeScene("AdminLogSignIn.fxml");
    }
}
