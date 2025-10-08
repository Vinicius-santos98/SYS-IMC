module org.sysimc {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.sysimc to javafx.fxml;
    exports org.sysimc;
    exports org.controller;
    opens org.controller to javafx.fxml;
}