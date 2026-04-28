module com.example.prestamokitslimpieza {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.example.prestamokitslimpieza.controller to javafx.fxml;
    exports com.example.prestamokitslimpieza;
}
