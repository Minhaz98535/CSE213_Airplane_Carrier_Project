package sohan;

import NonUser.MaintenanceInfo;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;

public class MaintanceRecordController {

    private static final String BIN_FILE =
            "data/MaintenanceRecord.bin";

    @FXML
    private TableView<MaintenanceInfo> maintenanceTable;

    @FXML
    private TableColumn<MaintenanceInfo, String> aircraftIdColumn;

    @FXML
    private TextField searchField;

    @FXML
    private TableColumn<MaintenanceInfo, String> statusColumn;

    @FXML
    private TableColumn<MaintenanceInfo, String> recordIdColumn;

    @FXML
    private TableColumn<MaintenanceInfo, LocalDate> dateColumn;

    @FXML
    private TableColumn<MaintenanceInfo, String> typeColumn;

    private final ObservableList<MaintenanceInfo> allRecords =
            FXCollections.observableArrayList();

    @FXML
    public void initialize() {

        // Connect model properties with TableView columns
        recordIdColumn.setCellValueFactory(
                new PropertyValueFactory<>("recordId"));

        aircraftIdColumn.setCellValueFactory(
                new PropertyValueFactory<>("aircraftId"));

        dateColumn.setCellValueFactory(
                new PropertyValueFactory<>("date"));

        typeColumn.setCellValueFactory(
                new PropertyValueFactory<>("type"));

        statusColumn.setCellValueFactory(
                new PropertyValueFactory<>("status"));

        loadRecords();
        maintenanceTable.setItems(allRecords);
    }

    // Load records from BIN file
    @SuppressWarnings("unchecked")
    private void loadRecords() {

        File file = new File(BIN_FILE);

        if (!file.exists()) {
            loadDemoRecords();
            saveRecords();
            return;
        }

        try (ObjectInputStream input =
                     new ObjectInputStream(new FileInputStream(file))) {

            ArrayList<MaintenanceInfo> records =
                    (ArrayList<MaintenanceInfo>) input.readObject();

            allRecords.setAll(records);

        } catch (IOException | ClassNotFoundException |
                 ClassCastException e) {

            showAlert("File Error",
                    "Could not load maintenance records: " + e.getMessage());
        }
    }

    // Save all records to BIN file
    private void saveRecords() {

        File folder = new File("data");

        if (!folder.exists()) {
            folder.mkdirs();
        }

        try (ObjectOutputStream output =
                     new ObjectOutputStream(
                             new FileOutputStream(BIN_FILE))) {

            output.writeObject(new ArrayList<>(allRecords));

        } catch (IOException e) {

            showAlert("Save Error",
                    "Could not save maintenance records: " + e.getMessage());
        }
    }

    // Initial demo data: used only when BIN file does not exist
    private void loadDemoRecords() {

        allRecords.setAll(
                new MaintenanceInfo(
                        "MR-101",
                        "AC-101",
                        LocalDate.of(2026, 11, 20),
                        "Engine Inspection",
                        "Completed"
                ),

                new MaintenanceInfo(
                        "MR-102",
                        "AC-102",
                        LocalDate.of(2026, 11, 22),
                        "Oil Change",
                        "Pending"
                ),

                new MaintenanceInfo(
                        "MR-103",
                        "AC-103",
                        LocalDate.of(2026, 11, 25),
                        "Brake Inspection",
                        "In Progress"
                )
        );
    }

    // Search records
    @FXML
    public void searchButton(ActionEvent actionEvent) {

        String searchText = searchField.getText();

        if (searchText == null || searchText.trim().isEmpty()) {
            maintenanceTable.setItems(allRecords);
            return;
        }

        String keyword = searchText.trim().toLowerCase();

        ObservableList<MaintenanceInfo> filteredRecords =
                FXCollections.observableArrayList();

        for (MaintenanceInfo record : allRecords) {

            if (record.getAircraftId().toLowerCase().contains(keyword)
                    || record.getRecordId().toLowerCase().contains(keyword)
                    || record.getType().toLowerCase().contains(keyword)
                    || record.getStatus().toLowerCase().contains(keyword)) {

                filteredRecords.add(record);
            }
        }

        maintenanceTable.setItems(filteredRecords);

        if (filteredRecords.isEmpty()) {
            showAlert("Search Result",
                    "No maintenance record matches your search.");
        }
    }

    // Update a maintenance record's status and save it
    public void updateStatus(String recordId, String newStatus) {

        if (recordId == null || newStatus == null ||
                newStatus.trim().isEmpty()) {
            return;
        }

        for (MaintenanceInfo record : allRecords) {

            if (record.getRecordId().equalsIgnoreCase(recordId)) {

                record.setStatus(newStatus);
                saveRecords();

                maintenanceTable.refresh();
                return;
            }
        }

        showAlert("Update Error", "Maintenance record not found.");
    }

    private void showAlert(String title, String message) {

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}