module com.mycompany.maprflatestproject {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.web;

    exports maproutefinder;
    opens maproutefinder to javafx.fxml;
}
