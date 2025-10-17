module plswork.flightagencyserver {
    requires javafx.controls;
    requires javafx.fxml;


    opens plswork.flightagencyserver to javafx.fxml;
    exports plswork.flightagencyserver;
}