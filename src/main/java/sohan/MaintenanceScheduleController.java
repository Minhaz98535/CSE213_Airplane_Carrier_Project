
package sohan;

import NonUser.MaintenanceSchedule;

import javafx.fxml.FXML;
import javafx.event.ActionEvent;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert;

import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;

public class MaintenanceScheduleController {

    private static final String BIN_FILE =
            "data/MaintenanceSchedule.bin";

    @FXML
    private TextArea maintanceRemarksTextArea;

    @FXML
    private ComboBox<String> statusComboBox;

    @FXML
    private ComboBox<String> aircraftidComboBox;

    @FXML
    private DatePicker selectdatepicker;

    @FXML
    private TextField Timetextfield;

    private final ArrayList<MaintenanceSchedule> schedules =
            new ArrayList<>();

    @FXML
    public void initialize() {

        statusComboBox.getItems().setAll(
                "Scheduled",
                "In Progress",
                "Completed",
                "Pending"
        );

        aircraftidComboBox.getItems().setAll(
                "252622",
                "252628"
        );

        loadSchedules();
    }

    // Save schedule to BIN file
    private void saveSchedules() {

        File folder = new File("data");

        if (!folder.exists()) {
            folder.mkdirs();
        }

        try (ObjectOutputStream output =
                     new ObjectOutputStream(
                             new FileOutputStream(BIN_FILE))) {

            output.writeObject(schedules);

        } catch (IOException e) {

            showAlert("Save Error",
                    "Could not save schedule: " + e.getMessage());
        }
    }

    // Load saved schedules
    @SuppressWarnings("unchecked")
    private void loadSchedules() {

        File file = new File(BIN_FILE);

        if (!file.exists()) {
            return;
        }

        try (ObjectInputStream input =
                     new ObjectInputStream(
                             new FileInputStream(file))) {

            ArrayList<MaintenanceSchedule> savedSchedules =
                    (ArrayList<MaintenanceSchedule>) input.readObject();

            schedules.clear();
            schedules.addAll(savedSchedules);

        } catch (IOException | ClassNotFoundException |
                 ClassCastException e) {

            showAlert("Load Error",
                    "Could not load schedules: " + e.getMessage());
        }
    }

    @FXML
    public void savescheduleButton(ActionEvent actionEvent) {

        String aircraftId = aircraftidComboBox.getValue();
        String status = statusComboBox.getValue();

        LocalDate scheduleDate = selectdatepicker.getValue();

        String time = Timetextfield.getText() == null
                ? ""
                : Timetextfield.getText().trim();

        String remarks = maintanceRemarksTextArea.getText() == null
                ? ""
                : maintanceRemarksTextArea.getText().trim();

        // Validate required fields
        if (aircraftId == null || status == null
                || scheduleDate == null || time.isBlank()) {

            showAlert("Validation Error",
                    "Please fill in all required fields.");
            return;
        }

        // Create new schedule
        MaintenanceSchedule schedule =
                new MaintenanceSchedule(
                        aircraftId,
                        status,
                        scheduleDate,
                        time,
                        remarks
                );

        schedules.add(schedule);

        // Save all schedules
        saveSchedules();

        showAlert("Success",
                "Maintenance schedule saved successfully.");

        clearFields();
    }

    private void clearFields() {

        aircraftidComboBox.getSelectionModel().clearSelection();
        statusComboBox.getSelectionModel().clearSelection();
        selectdatepicker.setValue(null);
        Timetextfield.clear();
        maintanceRemarksTextArea.clear();
    }

    private void showAlert(String title, String message) {

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
