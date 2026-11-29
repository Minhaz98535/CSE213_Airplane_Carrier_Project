package sifat7175;

import NonUser.PatientCase;
import com.example.airplane_carrier_project_cse213.Helper;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import java.io.*;
import java.util.ArrayList;
import java.util.Collections;

public class MedicalOfficerCaseListViewController {

    @FXML private TableColumn<PatientCase, String> diseaseTC;
    @FXML private TableView<PatientCase> caselistTC;
    @FXML private TableColumn<PatientCase, Integer> countTC;

    @FXML
    public void initialize() {
        diseaseTC.setCellValueFactory(new PropertyValueFactory<>("disease"));
        countTC.setCellValueFactory(new PropertyValueFactory<>("count"));
    }

    @FXML
    public void countbuttonbuttonOAC(ActionEvent actionEvent) {
        caselistTC.getItems().clear();
        ArrayList<String> allDiseases = new ArrayList<>();
        ArrayList<PatientCase> allPatients = new ArrayList<>();

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("patient_cases.bin"))) {
            while (true) {
                PatientCase pc = (PatientCase) ois.readObject();
                allPatients.add(pc);
                allDiseases.add(pc.getDisease());
            }
        } catch (Exception ignored) {}

        ArrayList<String> added = new ArrayList<>();
        for (PatientCase pc : allPatients) {
            if (!added.contains(pc.getDisease())) {
                pc.setCount(Collections.frequency(allDiseases, pc.getDisease()));
                caselistTC.getItems().add(pc);
                added.add(pc.getDisease());
            }
        }
    }

    @FXML
    public void backOnActionButton(ActionEvent actionEvent) throws IOException {
        Helper.sceneSwitcher(actionEvent, "/com/example/airplane_carrier_project_cse213/sifat7175/medicalofficerDashboard.fxml");
    }
}