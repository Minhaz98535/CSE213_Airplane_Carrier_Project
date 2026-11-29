
package sohan;
import NonUser.ReadinessRecord;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextArea;

import java.time.LocalDate;

public class AircraftReadinessController {

    @FXML
    private ComboBox<String> aircraftIdComboBox;

    @FXML
    private TextArea remarksArea;

    @FXML
    private ComboBox<String> repairIdComboBox;

    @FXML
    private ComboBox<String> inspectionIdComboBox;

    @FXML
    private ComboBox<String> readinessStatusComboBox;

    @FXML
    private DatePicker verificationDatePicker;


    @FXML
    public void initialize() {

        aircraftIdComboBox.getItems().setAll(
                "252622",
                "252628"
        );

        repairIdComboBox.getItems().setAll(
                "R001",
                "R002"
        );

        inspectionIdComboBox.getItems().setAll(
                "I001",
                "I002"
        );

        readinessStatusComboBox.getItems().setAll(
                "Ready",
                "Not Ready",
                "Under Maintenance"
        );

        verificationDatePicker.setValue(LocalDate.now());
    }


    @FXML
    public void clearButton(ActionEvent actionEvent) {

        aircraftIdComboBox.setValue(null);
        repairIdComboBox.setValue(null);
        inspectionIdComboBox.setValue(null);
        readinessStatusComboBox.setValue(null);

        verificationDatePicker.setValue(null);
        remarksArea.clear();
    }


    @FXML
    public void verifyAircraftButton(ActionEvent actionEvent) {

        String aircraftId = aircraftIdComboBox.getValue();
        String repairId = repairIdComboBox.getValue();
        String inspectionId = inspectionIdComboBox.getValue();
        String status = readinessStatusComboBox.getValue();

        LocalDate verificationDate =
                verificationDatePicker.getValue();

        String remarks = remarksArea.getText().trim();


        if (aircraftId == null ||
                repairId == null ||
                inspectionId == null ||
                status == null ||
                verificationDate == null) {

            showMessage(
                    Alert.AlertType.WARNING,
                    "Missing Information",
                    "Please complete all required fields."
            );

            return;
        }

        if (verificationDate.isAfter(LocalDate.now())) {

            showMessage(
                    Alert.AlertType.WARNING,
                    "Invalid Date",
                    "Verification date cannot be in the future."
            );

            return;
        }

        String message =
                "Aircraft ID: " + aircraftId +
                        "\nRepair ID: " + repairId +
                        "\nInspection ID: " + inspectionId +
                        "\nReadiness Status: " + status +
                        "\nVerification Date: " + verificationDate +
                        "\nRemarks: " + remarks;

        showMessage(
                Alert.AlertType.INFORMATION,
                "Aircraft Readiness Verified",
                message
        );
    }


    private void showMessage(Alert.AlertType type,
                             String title,
                             String message) {

        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
