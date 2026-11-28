package sohan;

import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextArea;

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



        readinessStatusComboBox.getItems().setAll(
                "Ready",
                "Not Ready",
                "Under Maintenance"
        );
    }

    @FXML
    public void clearButton(ActionEvent actionEvent) {

        verificationDatePicker.setValue(null);
        remarksArea.clear();
    }

    @FXML
    public void verifyAircraftButton(ActionEvent actionEvent) {

        String aircraftId = aircraftIdComboBox.getValue();
        String repairId = repairIdComboBox.getValue();
        String inspectionId = inspectionIdComboBox.getValue();
        String status = readinessStatusComboBox.getValue();


        String remarks = remarksArea.getText().trim();


            return;
        }

    }
    }