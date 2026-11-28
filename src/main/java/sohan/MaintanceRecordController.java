
package sohan;

import javafx.fxml.FXML;
import javafx.event.ActionEvent;

import javafx.scene.control.TableView;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert;
import javafx.scene.control.cell.PropertyValueFactory;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.time.LocalDate;

public class MaintanceRecordController {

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

        recordIdColumn.setCellValueFactory(
                new PropertyValueFactory<>("recordId")
        );

        aircraftIdColumn.setCellValueFactory(
                new PropertyValueFactory<>("aircraftId")
        );

        dateColumn.setCellValueFactory(
                new PropertyValueFactory<>("date")
        );

        typeColumn.setCellValueFactory(
                new PropertyValueFactory<>("type")
        );

        statusColumn.setCellValueFactory(
                new PropertyValueFactory<>("status")
        );


        // Demo maintenance records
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

        maintenanceTable.setItems(
                FXCollections.observableArrayList(allRecords)
        );
    }


    @FXML
    public void searchButton(ActionEvent actionEvent) {

        String searchText = searchField.getText();

        if (searchText == null || searchText.trim().isEmpty()) {

            maintenanceTable.setItems(
                    FXCollections.observableArrayList(allRecords)
            );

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

            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Search Result");
            alert.setHeaderText("No Record Found");
            alert.setContentText(
                    "No maintenance record matches your search."
            );
            alert.showAndWait();
        }
    }


    // Demo model class
    public static class MaintenanceInfo {

        private String recordId;
        private String aircraftId;
        private LocalDate date;
        private String type;
        private String status;

        public MaintenanceInfo(
                String recordId,
                String aircraftId,
                LocalDate date,
                String type,
                String status
        ) {
            this.recordId = recordId;
            this.aircraftId = aircraftId;
            this.date = date;
            this.type = type;
            this.status = status;
        }

        public String getRecordId() {
            return recordId;
        }

        public String getAircraftId() {
            return aircraftId;
        }

        public LocalDate getDate() {
            return date;
        }

        public String getType() {
            return type;
        }

        public String getStatus() {
            return status;
        }
    }
}
