package ir.ac.kntu;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Screen;
import javafx.stage.Stage;
import javafx.geometry.Rectangle2D;

import java.io.IOException;

public class SceneManager {
    private static SceneManager instance;
    private Stage primaryStage;
    private Object currentController;  // متغیر برای نگهداری کنترلر فعلی

    private SceneManager(Stage primaryStage) {
        this.primaryStage = primaryStage;
    }

    public static void initialize(Stage primaryStage) {
        if (instance == null) {
            instance = new SceneManager(primaryStage);
        }
    }

    public static SceneManager getInstance() {
        return instance;
    }

    public void changeScene(String fxmlFile) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlFile));
            Parent root = loader.load();
            currentController = loader.getController();
            Scene scene = new Scene(root);
            primaryStage.setScene(scene);

            // تنظیم پنجره به اندازه صفحه نمایش
            Rectangle2D screenBounds = Screen.getPrimary().getVisualBounds();
            primaryStage.setX(screenBounds.getMinX());
            primaryStage.setY(screenBounds.getMinY());
            primaryStage.setWidth(screenBounds.getWidth());
            primaryStage.setHeight(screenBounds.getHeight());

            primaryStage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public Object getCurrentController() {
        return currentController;
    }
}
