package ir.ac.kntu;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.util.ArrayList;

public class Main extends Application {

    @Override
    public void start(Stage primaryStage) throws Exception {
        SceneManager.initialize(primaryStage);

        SceneManager sceneManager = SceneManager.getInstance();
        sceneManager.changeScene("StartPage.fxml");
    }

    public static void main(String[] args) {
        if (BankSystem.getAdmins().values().isEmpty()) {
            Admin manager = new Admin("sepehr", "darvishi", "1", "0200431370", "Pass123@", AdminType.Manager, new ArrayList<SupportType>());
            BankSystem.addAdmin(manager);
        }
        launch(args);
    }
}
