
package sohan;
import NonUser.Aircraft;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

public class MyAircraftController {

    @FXML
    private TableView<AircraftInfo> myaircraftTableView;

    @FXML
    private TableColumn<AircraftInfo, String> aircraftIdCol;

    @FXML
    private TableColumn<AircraftInfo, String> modelCol;

    @FXML
    private TableColumn<AircraftInfo, String> statusCol;

    @FXML
    private Label aircraftmessageLabel;


    @FXML
    public void initialize() {

        aircraftIdCol.setCellValueFactory(
                new PropertyValueFactory<>("aircraftId")
        );

        modelCol.setCellValueFactory(
                new PropertyValueFactory<>("model")
        );

        statusCol.setCellValueFactory(
                new PropertyValueFactory<>("status")
        );

        ObservableList<AircraftInfo> aircraftList =
                FXCollections.observableArrayList(

                        new AircraftInfo(
                                "AC-101",
                                "Boeing 737",
                                "Available"
                        ),

                        new AircraftInfo(
                                "AC-102",
                                "Airbus A320",
                                "Assigned"
                        ),

                        new AircraftInfo(
                                "AC-103",
                                "Boeing 777",
                                "Under Maintenance"
                        )
                );

        myaircraftTableView.setItems(aircraftList);

        if (aircraftList.isEmpty()) {
            aircraftmessageLabel.setText(
                    "No aircraft assigned."
            );
            aircraftmessageLabel.setVisible(true);
        } else {
            aircraftmessageLabel.setVisible(false);
        }
    }


    // Aircraft information model for TableView
    public static class AircraftInfo {

        private String aircraftId;
        private String model;
        private String status;

        public AircraftInfo(
                String aircraftId,
                String model,
                String status
        ) {
            this.aircraftId = aircraftId;
            this.model = model;
            this.status = status;
        }

        public String getAircraftId() {
            return aircraftId;
        }

        public String getModel() {
            return model;
        }

        public String getStatus() {
            return status;
        }
    }


}
