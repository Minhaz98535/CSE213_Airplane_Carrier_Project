package sohan;

import NonUser.FlightReport;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.event.ActionEvent;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalDate;

public class PilotFlightHistoryController {

    @FXML
    private Label noflighthistorymassage;

    @FXML
    private TableColumn<FlightReport, String> flightidCol;

    @FXML
    private TableColumn<FlightReport, String> aircraftIdCol;

    @FXML
    private TableColumn<FlightReport, String> destinationCol;

    @FXML
    private TableColumn<FlightReport, String> departureCol;

    @FXML
    private TableColumn<FlightReport, String> arrivalCol;

    @FXML
    private TableColumn<FlightReport, String> statusCol;

    @FXML
    private DatePicker fromdatepicker;

    @FXML
    private DatePicker todatepicker;

    @FXML
    private TableView<FlightReport> pilotflighthistorytabileview;

    private final ObservableList<FlightReport> allFlightHistory =
            FXCollections.observableArrayList();


    @FXML
    public void initialize() {

        noflighthistorymassage.setVisible(false);

        // Connect table columns to FlightReport properties
        flightidCol.setCellValueFactory(
                new PropertyValueFactory<>("flightId")
        );

        aircraftIdCol.setCellValueFactory(
                new PropertyValueFactory<>("aircraftId")
        );

        destinationCol.setCellValueFactory(
                new PropertyValueFactory<>("destination")
        );

        departureCol.setCellValueFactory(
                new PropertyValueFactory<>("departureTime")
        );

        arrivalCol.setCellValueFactory(
                new PropertyValueFactory<>("arrivalTime")
        );

        statusCol.setCellValueFactory(
                new PropertyValueFactory<>("status")
        );

        // Demo records
        allFlightHistory.setAll(
                new FlightReport(
                        "Dhaka",
                        LocalDate.of(2026, 11, 20),
                        "09:00",
                        "10:30",
                        "Normal flight"
                ),
                new FlightReport(
                        "Chittagong",
                        LocalDate.of(2026, 11, 22),
                        "11:30",
                        "12:45",
                        "Weather was clear"
                ),
                new FlightReport(
                        "Sylhet",
                        LocalDate.of(2026, 11, 25),
                        "14:00",
                        "15:20",
                        "Flight completed successfully"
                )
        );

        pilotflighthistorytabileview.setItems(allFlightHistory);
    }


    @FXML
    public void applyfilterButton(ActionEvent actionEvent) {

        LocalDate fromDate = fromdatepicker.getValue();
        LocalDate toDate = todatepicker.getValue();

        if (fromDate == null || toDate == null) {
            showMessage("Please select both dates.");
            return;
        }

        if (fromDate.isAfter(toDate)) {
            showMessage("From date cannot be after To date.");
            return;
        }

        ObservableList<FlightReport> filteredHistory =
                FXCollections.observableArrayList();

        for (FlightReport flight : allFlightHistory) {

            LocalDate flightDate = flight.getFlightDate();

            if (flightDate != null
                    && !flightDate.isBefore(fromDate)
                    && !flightDate.isAfter(toDate)) {

                filteredHistory.add(flight);
            }
        }

        pilotflighthistorytabileview.setItems(filteredHistory);

        if (filteredHistory.isEmpty()) {
            showMessage("No flight history found for this date range.");
        } else {
            noflighthistorymassage.setVisible(false);
        }
    }


    @FXML
    public void resetfilterButton(ActionEvent actionEvent) {

        fromdatepicker.setValue(null);
        todatepicker.setValue(null);

        pilotflighthistorytabileview.setItems(allFlightHistory);
        noflighthistorymassage.setVisible(false);
    }


    private void showMessage(String message) {

        noflighthistorymassage.setText(message);
        noflighthistorymassage.setVisible(true);
    }
}