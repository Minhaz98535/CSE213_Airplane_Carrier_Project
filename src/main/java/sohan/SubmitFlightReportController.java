
package sohan;

import NonUser.FlightSchedule;

import javafx.fxml.FXML;
import javafx.event.ActionEvent;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

import java.io.*;
import java.util.ArrayList;
import java.time.LocalDateTime;

public class SubmitFlightReportController {

    private static final String BIN_FILE =
            "data/FlightSubmissionReport.bin";

    @FXML
    private Label destinationmassage;

    @FXML
    private TextField arriveltextfield;

    @FXML
    private ComboBox<String> completedflightComboBox;

    @FXML
    private Label flightidmassage;

    @FXML
    private Label aircraftidmassage;

    @FXML
    private Label submitflightreportfxid;

    @FXML
    private TextArea flightObservstionstextArea;

    @FXML
    private Label pleasecompleteallinfomassage;

    @FXML
    private TextArea addtionalRemarkstextarea;

    @FXML
    private TextField deparaturetextfield;


    // Read all flight reports from BIN
    public ArrayList<FlightSchedule> readReports(
            String binFile) throws IOException {

        ArrayList<FlightSchedule> reportList =
                new ArrayList<>();

        File file = new File(binFile);

        if (!file.exists() || file.length() == 0) {
            return reportList;
        }

        try (ObjectInputStream ois =
                     new ObjectInputStream(
                             new FileInputStream(file))) {

            while (true) {
                try {
                    FlightSchedule report =
                            (FlightSchedule) ois.readObject();

                    reportList.add(report);

                } catch (EOFException e) {
                    break;

                } catch (ClassNotFoundException e) {
                    throw new IOException(
                            "Flight report class not found.", e
                    );
                }
            }
        }

        return reportList;
    }


    // Save all flight reports into BIN
    public void rewriteReports(
            String binFile,
            ArrayList<FlightSchedule> reportList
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

            for (FlightSchedule report : reportList) {
                oos.writeObject(report);
            }
        }
    }


    @FXML
    public void initialize() {

        completedflightComboBox.getItems().setAll(
                "FL-101",
                "FL-102",
                "FL-103"
        );

        pleasecompleteallinfomassage.setVisible(false);
    }


    @FXML
    public void submitreportButton(ActionEvent actionEvent) {

        String flightId = completedflightComboBox.getValue();

        String departureTime =
                deparaturetextfield.getText().trim();

        String arrivalTime =
                arriveltextfield.getText().trim();

        String observations =
                flightObservstionstextArea.getText().trim();

        String additionalRemarks =
                addtionalRemarkstextarea.getText().trim();


        // Validate required fields
        if (flightId == null ||
                departureTime.isBlank() ||
                arrivalTime.isBlank() ||
                observations.isBlank()) {

            pleasecompleteallinfomassage.setText(
                    "Please complete all required fields."
            );

            pleasecompleteallinfomassage.setVisible(true);
            return;
        }


        try {

            // Read previous reports
            ArrayList<FlightSchedule> reportList =
                    readReports(BIN_FILE);


            // Create new report
            FlightSchedule report =
                    new FlightSchedule(
                            flightId,
                            departureTime,
                            arrivalTime,
                            observations,
                            additionalRemarks,
                            LocalDateTime.now().toString()
                    );


            // Add new report
            reportList.add(report);


            // Save all reports
            rewriteReports(BIN_FILE, reportList);


            pleasecompleteallinfomassage.setText(
                    "Flight report submitted successfully!"
            );

            pleasecompleteallinfomassage.setVisible(true);

            System.out.println("Flight report saved successfully!");
            System.out.println("Flight ID: " + flightId);
            System.out.println(
                    "Total reports: " + reportList.size()
            );

        } catch (IOException e) {

            pleasecompleteallinfomassage.setText(
                    "Error saving flight report!"
            );

            pleasecompleteallinfomassage.setVisible(true);

            e.printStackTrace();
        }
    }
}
