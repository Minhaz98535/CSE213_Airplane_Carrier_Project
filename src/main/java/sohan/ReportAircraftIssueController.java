
package sohan;

import NonUser.FlightReport;
import javafx.fxml.FXML;
import javafx.event.ActionEvent;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;

import javax.print.attribute.standard.Severity;
import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;

public class ReportAircraftIssueController {

    private static final String BIN_FILE =
            "data/AircraftIssue.bin";

    @FXML
    private TextArea describetheproblemtextarea;

    @FXML
    private Label massagethereportnotathorised;

    @FXML
    private Label modelmassage;

    @FXML
    private Label reportaircraftissue;

    @FXML
    private ComboBox<String> aircraftComboBox;

    @FXML
    private Label statusmassage;

    @FXML
    private ComboBox<String> SeverityComboBox;

    @FXML
    private ComboBox<String> catagoryComboBox;

    @FXML
    private TextArea addtionalObservationtextarea;


    // Read all saved reports from BIN file
    public ArrayList<FlightReport> readFlightReport(
            String binFile) throws IOException {

        ArrayList<FlightReport> reports =
                new ArrayList<>();

        File file = new File(binFile);

        if (!file.exists() || file.length() == 0) {
            return reports;
        }

        try (ObjectInputStream ois =
                     new ObjectInputStream(
                             new FileInputStream(file))) {

            while (true) {
                try {
                    FlightReport report =
                            (FlightReport) ois.readObject();

                    reports.add(report);

                } catch (EOFException e) {
                    break;

                } catch (ClassNotFoundException e) {
                    throw new IOException(
                            "FlightReport class not found.", e
                    );
                }
            }
        }

        return reports;
    }


    // Save all reports into BIN file
    public void rewriteFlightReport(
            String binFile,
            ArrayList<FlightReport> reports
    ) throws IOException {

        File file = new File(binFile);

        File parent = file.getParentFile();

        if (parent != null) {
            parent.mkdirs();
        }

        try (ObjectOutputStream oos =
                     new ObjectOutputStream(
                             new FileOutputStream(file))) {

            for (FlightReport report : reports) {
                oos.writeObject(report);
            }
        }
    }


    @FXML
    public void initialize() {

        aircraftComboBox.getItems().setAll(
                "252622",
                "252628"
        );

        SeverityComboBox.getItems().setAll(
                "Low",
                "Medium",
                "High",
                "Critical"
        );

        catagoryComboBox.getItems().setAll(
                "Engine",
                "Fuel System",
                "Electrical",
                "Landing Gear",
                "Wings",
                "Other"
        );

        massagethereportnotathorised.setVisible(false);
        modelmassage.setVisible(false);
        statusmassage.setVisible(false);
    }


    @FXML
    public void submitIssuereportButton(ActionEvent actionEvent) {

        String aircraftId = aircraftComboBox.getValue();
        String severity = SeverityComboBox.getValue();
        String category = catagoryComboBox.getValue();

        String problem =
                describetheproblemtextarea.getText().trim();

        String observation =
                addtionalObservationtextarea.getText().trim();


        // Validate required fields
        if (aircraftId == null || severity == null
                || category == null || problem.isBlank()) {

            statusmassage.setText(
                    "Please complete all required fields."
            );

            statusmassage.setVisible(true);
            return;
        }


        try {

            // Read previous reports
            ArrayList<FlightReport> reports =
                    readFlightReport(BIN_FILE);


            // Create new report
            LocalDate Severity = null;
            FlightReport report = new FlightReport(
                    aircraftId,
                    Severity,
                    category,
                    problem,
                    observation
            );


            // Add new report
            reports.add(report);


            // Save all reports
            rewriteFlightReport(BIN_FILE, reports);


            statusmassage.setText(
                    "Issue report submitted successfully."
            );

            statusmassage.setVisible(true);


            System.out.println("Aircraft ID: " + aircraftId);
            System.out.println("Severity: " + severity);
            System.out.println("Category: " + category);
            System.out.println("Problem: " + problem);
            System.out.println("Observation: " + observation);

            System.out.println(
                    "Total reports saved: " + reports.size()
            );


        } catch (IOException e) {

            statusmassage.setText(
                    "Error saving issue report."
            );

            statusmassage.setVisible(true);

            e.printStackTrace();
        }
    }
}
