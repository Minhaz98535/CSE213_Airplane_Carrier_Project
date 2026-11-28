
package sohan;
import NonUser.FlightClearance;
import javafx.fxml.FXML;
import javafx.event.ActionEvent;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.Alert;

public class requestClearanceController {

    @FXML
    private Label showaicraftnotreadymassage;

    @FXML
    private ComboBox<String> flightComboBox;

    @FXML
    private TableColumn<?, ?> statusCol;

    @FXML
    private Label aircraftreadinessmassage;

    @FXML
    private TableView<?> flightdetailsTabileview;

    @FXML
    private Label cheaklistmassage;

    @FXML
    private TableColumn<?, ?> timeCol;


    @FXML
    public void initialize() {

        flightComboBox.getItems().setAll(
                "FL-101",
                "FL-102",
                "FL-103"
        );

        showaicraftnotreadymassage.setVisible(false);
        aircraftreadinessmassage.setVisible(false);
        cheaklistmassage.setVisible(false);
    }


    @FXML
    public void requestclearanceButton(ActionEvent actionEvent) {

        String flightId = flightComboBox.getValue();

        if (flightId == null) {

            cheaklistmassage.setText(
                    "Please select a flight."
            );

            cheaklistmassage.setVisible(true);
            return;
        }

        // Demo validation
        boolean aircraftReady = true;
        boolean checklistCompleted = true;


        if (!aircraftReady) {

            showaicraftnotreadymassage.setText(
                    "Aircraft is not ready!"
            );

            showaicraftnotreadymassage.setVisible(true);
            return;
        }


        if (!checklistCompleted) {

            cheaklistmassage.setText(
                    "Please complete the pre-flight checklist."
            );

            cheaklistmassage.setVisible(true);
            return;
        }


        showaicraftnotreadymassage.setVisible(false);
        cheaklistmassage.setVisible(false);

        aircraftreadinessmassage.setText(
                "Aircraft readiness verified."
        );

        aircraftreadinessmassage.setVisible(true);


        Alert alert = new Alert(Alert.AlertType.INFORMATION);

        alert.setTitle("Clearance Request");
        alert.setHeaderText("Request Submitted");

        alert.setContentText(
                "Flight ID: " + flightId +
                        "\nClearance request submitted successfully."
        );

        alert.showAndWait();
    }
}
