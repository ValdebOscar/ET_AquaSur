module org.example.et_aquasur {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.example.et_aquasur to javafx.fxml;
    exports org.example.et_aquasur;
    exports org.example.et_aquasur.controller;
    opens org.example.et_aquasur.controller to javafx.fxml;
}