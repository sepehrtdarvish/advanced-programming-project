module org.example.project {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;

    opens Bank to javafx.fxml;
    exports Bank;
}
