package phonebook;

import javafx.fxml.FXML;
import javafx.scene.control.*;

public class PhonebookController {
    @FXML private TextField nameField, numberField, searchField;
    @FXML private TextArea displayArea;

    @FXML
    private void addContact() {
        String name = nameField.getText();
        String number = numberField.getText();
        if (!name.isEmpty() && !number.isEmpty()) {
            Contact c = new Contact(name, number);
            DataStructures.addContact(c);
            displayArea.setText("Contact Added: " + c);
        }
    }

    @FXML
    private void searchContact() {
        String key = searchField.getText();
        Contact result = DataStructures.search(key);
        displayArea.setText(result != null ? "Found: " + result : "Not Found");
    }

    @FXML
    private void deleteContact() {
        String name = nameField.getText();
        boolean deleted = DataStructures.delete(name);
        displayArea.setText(deleted ? "Deleted: " + name : "Not Found");
    }

    @FXML
    private void displayAllContacts() {
        StringBuilder sb = new StringBuilder("All Contacts:\n");
        for (Contact c : DataStructures.getAllContacts()) {
            sb.append(c).append("\n");
        }
        displayArea.setText(sb.toString());
    }

    @FXML
    private void viewRecentlyAdded() {
        StringBuilder sb = new StringBuilder("Recently Added Contacts:\n");
        for (Contact c : DataStructures.getRecentlyAddedContacts()) {
            sb.append(c).append("\n");
        }
        displayArea.setText(sb.toString());
    }
}
