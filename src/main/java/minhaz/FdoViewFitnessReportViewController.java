package minhaz;

import NonUser.NavigationReport;
import NonUser.PatientCase;
import com.example.airplane_carrier_project_cse213.Helper;
import javafx.event.ActionEvent;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;

public class FdoViewFitnessReportViewController
{
    @javafx.fxml.FXML
    private TableColumn<PatientCase, String> idCol;
    @javafx.fxml.FXML
    private TableColumn<PatientCase, String> deptCol;
    @javafx.fxml.FXML
    private TableColumn<PatientCase, LocalDate> dateCol;
    @javafx.fxml.FXML
    private TableColumn<PatientCase, String> statusCol;
    @javafx.fxml.FXML
    private TableColumn<PatientCase, String> nameCol;
    @javafx.fxml.FXML
    private TableColumn<PatientCase, String> descriptionCol;
    @javafx.fxml.FXML
    private TableView<PatientCase> fitnessTableView;

    public ArrayList<PatientCase> readPatientCases(String binFile) throws IOException {
        ArrayList <PatientCase> patientCaseArrayList = new ArrayList<>();
        File f;
        FileInputStream fis;
        ObjectInputStream ois;
        f = new File(binFile);
        if (!f.exists() || f.length() == 0) {
            return patientCaseArrayList;
        }
        fis = new FileInputStream(f);
        ois = new ObjectInputStream(fis);
        PatientCase m;
        try{
            while(true){
                m = (PatientCase) ois.readObject();
                patientCaseArrayList.add(m);
            }
        }catch (EOFException | ClassNotFoundException e){
        }

        ois.close();
        return patientCaseArrayList;
    }

    @javafx.fxml.FXML
    public void initialize() throws IOException {
        idCol.setCellValueFactory(new PropertyValueFactory<>("name"));
        nameCol.setCellValueFactory(new PropertyValueFactory<>("id"));
        deptCol.setCellValueFactory(new PropertyValueFactory<>("department"));
        dateCol.setCellValueFactory(new PropertyValueFactory<>("date"));
        descriptionCol.setCellValueFactory(new PropertyValueFactory<>("description"));
        statusCol.setCellValueFactory(new PropertyValueFactory<>("status"));

        ArrayList<PatientCase> patientCaseArrayList = readPatientCases("patients.bin");
        fitnessTableView.getItems().addAll(patientCaseArrayList);


    }

    @javafx.fxml.FXML
    public void backToDashboardButtonOnAction(ActionEvent actionEvent) throws IOException {
        Helper.sceneSwitcher(actionEvent, "/com/example/airplane_carrier_project_cse213/minhaz/flight-deck-officer-dashboard.fxml");
    }

}