
package sohan;

import NonUser.MaintenanceStatus;

import javafx.fxml.FXML;
import javafx.event.ActionEvent;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert;

import java.io.*;
import java.time.LocalDateTime;
import java.util.ArrayList;

public class MaintenanceStatusController {

    private static final String BIN_FILE =
            "data/MaintenanceStatus.bin";

    @FXML
    private TextField previousStatusField;

    @FXML
    private ComboBox<String> aircraftIdComboBox;

    @FXML
    private ComboBox<String> newStatusComboBox;

    @FXML
    private TextArea remarksArea;

    private final ArrayList<MaintenanceStatus> statusHistory =
            new ArrayList<>();

    @FXML
    public void initialize() {

        aircraftIdComboBox.getItems().setAll(
                "252622",
                "252628"
        );

        newStatusComboBox.getItems().setAll(
                "Scheduled",
                "In Progress",
                "Completed",
                "Pending"
        );

        loadStatusHistory();
    }

    // Load previous status updates
    @SuppressWarnings("unchecked")
    private void loadStatusHistory() {

        File file = new File(BIN_FILE);

        if (!file.exists()) {
            return;
        }

        try (ObjectInputStream input =
                     new ObjectInputStream(
                             new FileInputStream(file))) {

            ArrayList<MaintenanceStatus> savedHistory =
                    (ArrayList<MaintenanceStatus>) input.readObject();

            statusHistory.clear();
            statusHistory.addAll(savedHistory);

        } catch (IOException | ClassNotFoundException |
                 ClassCastException e) {

            showAlert("Load Error",
                    "Could not load status history: " + e.getMessage());
        }
    }

    // Save status history
    private void saveStatusHistory() {

        File folder = new File("data");

        if (!folder.exists()) {
            folder.mkdirs();
        }

        try (ObjectOutputStream output =
                     new ObjectOutputStream(
                             new FileOutputStream(BIN_FILE))) {

            output.writeObject(statusHistory);

        } catch (IOException e) {

            showAlert("Save Error",
                    "Could not save status history: " + e.getMessage());
        }
    }

    @FXML
    public void UpdateStatusButton(ActionEvent actionEvent) {

        String aircraftId = aircraftIdComboBox.getValue();

        String previousStatus = previousStatusField.getText() == null
                ? ""
                : previousStatusField.getText().trim();

        String newStatus = newStatusComboBox.getValue();

        String remarks = remarksArea.getText() == null
                ? ""
                : remarksArea.getText().trim();

        if (aircraftId == null || previousStatus.isBlank()
                || newStatus == null) {

            showAlert("Validation Error",
                    "Please fill in all required fields.");
            return;
        }

        // Create a new status history record
        MaintenanceStatus statusRecord =
                new MaintenanceStatus(
                        aircraftId,
                        previousStatus,
                        newStatus,
                        remarks,
                        LocalDateTime.now()
                );

        statusHistory.add(statusRecord);

        saveStatusHistory();

        showAlert("Success",
                "Maintenance status update saved successfully.");

        clearFields();
    }

    @FXML
    public void ClearButton(ActionEvent actionEvent) {
        clearFields();
    }

    private void clearFields() {

        previousStatusField.clear();
        aircraftIdComboBox.getSelectionModel().clearSelection();
        newStatusComboBox.getSelectionModel().clearSelection();
        remarksArea.clear();
    }

    private void showAlert(String title, String message) {

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
