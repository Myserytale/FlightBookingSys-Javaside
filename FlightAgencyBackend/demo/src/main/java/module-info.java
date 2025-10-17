module plswork.demo {
    requires javafx.controls;
    requires javafx.fxml;


    opens plswork.demo to javafx.fxml;
    exports plswork.demo;
}