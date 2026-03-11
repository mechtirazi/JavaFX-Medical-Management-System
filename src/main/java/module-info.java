module com.example.projet {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires itextpdf;
    requires java.desktop;

    opens com.example.projet to javafx.fxml;
    exports com.example.projet;

    exports Controller;
    opens Controller to javafx.fxml;

    opens model to javafx.fxml, javafx.base;  // <-- ajoute cette ligne pour ouvrir "model"
}
