module com.mycompany.phonebookappds {
    requires javafx.controls;
    requires javafx.fxml;

    opens phonebook to javafx.fxml;
    exports phonebook;
}
