package ir.ac.kntu;


import javafx.fxml.FXML;
import javafx.scene.control.Button;

public class AdminLogSignInController {

    @FXML
    private Button backButton;

    @FXML
    private void handleBackButtonAction() {
        SceneManager.getInstance().changeScene("StartPage.fxml");
    }

    @FXML
    private void handleLogInButtonAction(){
        SceneManager.getInstance().changeScene("AdminLogInForm.fxml");
    }
}
