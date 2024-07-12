package ir.ac.kntu;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;

public class UserLogSignInController {
    @FXML
    protected void openUserSignInForm() {
        SceneManager.getInstance().changeScene("UserSignInForm.fxml");

    }

    @FXML
    protected void openUserLogInForm() {
        SceneManager.getInstance().changeScene("UserLogInForm.fxml");

    }

    @FXML
    protected void back() {
        SceneManager.getInstance().changeScene("StartPage.fxml");

    }
}
