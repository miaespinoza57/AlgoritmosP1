module com.example.guisolitario {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;
    requires javafx.graphics;


    opens com.example.guisolitario to javafx.fxml;
    exports com.example.guisolitario;
}