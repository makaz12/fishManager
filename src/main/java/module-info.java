module org.example.fishmanager {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.web;
    requires java.sql;


    opens org.example.fishmanager to javafx.fxml;
    exports org.example.fishmanager;
}