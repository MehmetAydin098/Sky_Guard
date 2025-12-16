module com.example.skyguard {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;  // SQLite için GEREKLİ

    opens com.example.skyguard to javafx.fxml;
    opens com.example.skyguard.gui to javafx.fxml;

    exports com.example.skyguard;
    exports com.example.skyguard.gui;
}
