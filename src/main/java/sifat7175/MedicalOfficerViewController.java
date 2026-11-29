package sifat7175;

import NonUser.PatientCase;
import com.example.airplane_carrier_project_cse213.Helper;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;

public class MedicalOfficerViewController {

    @FXML
    private TableColumn<PatientCase, String> crewnameTC;
    @FXML
    private Label emergencynotificationlable;
    @FXML
    private TableColumn<PatientCase, String> risklevelTC;
    @FXML
    private TableColumn<PatientCase, String> crewidTC;
    @FXML
    private TableView<PatientCase> currentpatienttableview;

    @FXML
    public void initialize() {
        crewidTC.setCellValueFactory(new PropertyValueFactory<>("id"));
        crewnameTC.setCellValueFactory(new PropertyValueFactory<>("name"));
        risklevelTC.setCellValueFactory(new PropertyValueFactory<>("status"));

        loadPatientData();
    }

    @FXML
    public void refreshbuttonOAC(ActionEvent actionEvent) {
        loadPatientData();
    }

    private void loadPatientData() {
        currentpatienttableview.getItems().clear();

        File f = new File("patient_cases.bin");
        if (!f.exists()) {
            return;
        }

        try {
            FileInputStream fis = new FileInputStream(f);
            ObjectInputStream ois = new ObjectInputStream(fis);

            while (true) {
                try {
                    PatientCase pc = (PatientCase) ois.readObject();
                    currentpatienttableview.getItems().add(pc);
                } catch (EOFException e) {
                    break;
                }
            }
            ois.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    public void dashboardOnAction(ActionEvent actionEvent) {
        loadPatientData();
    }

    @FXML
    public void infectiontrackingOnAction(ActionEvent actionEvent) throws IOException {
        Helper.sceneSwitcher(actionEvent, "/com/example/airplane_carrier_project_cse213/sifat7175/medicalofficerTrackDiseases.fxml");
    }

    @FXML
    public void pilotfitnesstestOnAction(ActionEvent actionEvent) throws IOException {
        Helper.sceneSwitcher(actionEvent, "/com/example/airplane_carrier_project_cse213/sifat7175/medicalofficerpilotfitnesstest.fxml");
    }

    @FXML
    public void prescriptionentryOnAction(ActionEvent actionEvent) throws IOException {
        Helper.sceneSwitcher(actionEvent, "/com/example/airplane_carrier_project_cse213/sifat7175/medicalofficerPrescriptionEntry.fxml");
    }

    @FXML
    public void dailymedicalreportOnAction(ActionEvent actionEvent) throws IOException {
        Helper.sceneSwitcher(actionEvent, "/com/example/airplane_carrier_project_cse213/sifat7175/medicalofficerDailyMedicalReport.fxml");
    }

    @FXML
    public void caselistOnAction(ActionEvent actionEvent) throws IOException {
        Helper.sceneSwitcher(actionEvent, "/com/example/airplane_carrier_project_cse213/sifat7175/medicalofficerCaseList.fxml");
    }

    @FXML
    public void crewhealthoverviewOnAction(ActionEvent actionEvent) throws IOException {
        Helper.sceneSwitcher(actionEvent, "/com/example/airplane_carrier_project_cse213/sifat7175/medicalofficerCrewOverviewHealthStatus.fxml");
    }

    @FXML
    public void crewmedicalhistoryOnAction(ActionEvent actionEvent) throws IOException {
        Helper.sceneSwitcher(actionEvent, "/com/example/airplane_carrier_project_cse213/sifat7175/medicalofficerViewIndividualCrewHistory.fxml");
    }

    @FXML
    public void registernewpatientOnAction(ActionEvent actionEvent) throws IOException {
        Helper.sceneSwitcher(actionEvent, "/com/example/airplane_carrier_project_cse213/sifat7175/medicalofficerNewCaseEntryForapatient.fxml");
    }

    @FXML
    public void logoutOnAction(ActionEvent actionEvent) throws IOException {
        Helper.sceneSwitcher(actionEvent, "/com/example/airplane_carrier_project_cse213/login.fxml");
    }
}