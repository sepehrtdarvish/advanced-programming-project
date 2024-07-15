package Bank;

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
            Admin manager = new Admin("sepehr", "darvishi", "1", "0200431370", "1", AdminType.Manager, new ArrayList<SupportType>());
            BankSystem.addAdmin(manager);
        }
        if (BankSystem.getBankAccounts().values().isEmpty()) {
            BankAccount bankAccount = new BankAccount("sepehr", "darvishi", "1", "04337324320", "1",true);
            BankSystem.addBankAccount(bankAccount);
            BankAccount bankAccount2 = new BankAccount("sep", "darv", "2", "32132123221", "1",true);
            BankSystem.addBankAccount(bankAccount2);
        }
        launch(args);
    }
}
