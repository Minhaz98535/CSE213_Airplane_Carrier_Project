
package sohan;

import NonUser.FlightClearance;

import javafx.fxml.FXML;
import javafx.event.ActionEvent;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.Alert;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

import java.io.*;
import java.util.ArrayList;
import java.time.LocalDateTime;

public class requestClearanceController {

    private static final String BIN_FILE =
            "data/FlightClearance.bin";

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


    // Read all clearance records
    public ArrayList<FlightClearance> readClearance(
            String binFile) throws IOException {

        ArrayList<FlightClearance> clearanceList =
                new ArrayList<>();

        File file = new File(binFile);

        if (!file.exists() || file.length() == 0) {
            return clearanceList;
        }

        try (ObjectInputStream ois =
                     new ObjectInputStream(
                             new FileInputStream(file))) {

            while (true) {
                try {
                    FlightClearance clearance =
                            (FlightClearance) ois.readObject();

                    clearanceList.add(clearance);

                } catch (EOFException e) {
                    break;

                } catch (ClassNotFoundException e) {
                    throw new IOException(
                            "FlightClearance class not found.", e
                    );
                }
            }
        }

        return clearanceList;
    }


    // Save all clearance records
    public void rewriteClearance(
            String binFile,
            ArrayList<FlightClearance> clearanceList
    ) throws IOException {

        File file = new File(binFile);
        File parent = file.getParentFile();

        if (parent != null && !parent.exists()) {
            if (!parent.mkdirs()) {
                throw new IOException(
                        "Could not create data directory."
                );
            }
        }

        try (ObjectOutputStream oos =
                     new ObjectOutputStream(
                             new FileOutputStream(file))) {

            for (FlightClearance clearance : clearanceList) {
                oos.writeObject(clearance);
            }
        }
    }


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

        // Demo validation only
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

        try {

            // Read previous clearance requests
            ArrayList<FlightClearance> clearanceList =
                    readClearance(BIN_FILE);

            // Create new clearance request
            FlightClearance clearance =
                    new FlightClearance(
                            flightId,
                            "Pending",
                            LocalDateTime.now().toString()
                    );

            // Add new request
            clearanceList.add(clearance);

            // Save all requests
            rewriteClearance(BIN_FILE, clearanceList);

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
                            "\nStatus: Pending" +
                            "\nClearance request submitted successfully."
            );

            alert.showAndWait();

            System.out.println(
                    "Clearance request saved successfully!"
            );

            System.out.println(
                    "Total requests: " + clearanceList.size()
            );

        } catch (IOException e) {

            Alert alert = new Alert(Alert.AlertType.ERROR);

            alert.setTitle("Save Error");
            alert.setHeaderText("Clearance Request Failed");

            alert.setContentText(
                    "Could not save clearance request."
            );

            alert.showAndWait();

            e.printStackTrace();
        }
    }
}
