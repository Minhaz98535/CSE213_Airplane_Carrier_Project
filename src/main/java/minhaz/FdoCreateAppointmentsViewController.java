package minhaz;

import NonUser.AppointmentReport;
import NonUser.PatientCase;
import com.example.airplane_carrier_project_cse213.AppendableObjectOutputStream;
import com.example.airplane_carrier_project_cse213.Helper;
import javafx.event.ActionEvent;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;

public class FdoCreateAppointmentsViewController
{
    @javafx.fxml.FXML
    private TableColumn<PatientCase, String> idCol;
    @javafx.fxml.FXML
    private TableColumn<PatientCase, String> diseaseCol;
    @javafx.fxml.FXML
    private TableColumn<PatientCase, String> statusCol;
    @javafx.fxml.FXML
    private TableColumn<PatientCase, LocalDate> dateCol;
    @javafx.fxml.FXML
    private TableColumn<PatientCase, String> nameCol;
    @javafx.fxml.FXML
    private TableView<PatientCase> patientListTableView;
    @javafx.fxml.FXML
    private TableColumn<PatientCase, String> descriptionCol;
    @javafx.fxml.FXML
    private ComboBox<String> patientIdComboBox;
    @javafx.fxml.FXML
    private ComboBox<String> statusComboBox;

    public void writeToBin(String binFile, Object u) throws IOException {
        File f;
        FileOutputStream fos;
        ObjectOutputStream oos;
        f = new File(binFile);
        if(f.exists()){
            fos = new FileOutputStream(f, true);
            oos = new AppendableObjectOutputStream(fos);
        }
        else{
            fos = new FileOutputStream(f);
            oos = new ObjectOutputStream(fos);
        }
        oos.writeObject(u);
        oos.close();
    }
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
        PatientCase p;
        try{
            while(true){
                p = (PatientCase) ois.readObject();
                patientCaseArrayList.add(p);
            }
        }catch (EOFException | ClassNotFoundException e){
        }

        ois.close();
        return patientCaseArrayList;
    }

    @javafx.fxml.FXML
    public void initialize() throws IOException {
        ArrayList<PatientCase> patientCaseArrayList = readPatientCases("patientCases.bin");
        idCol.setCellValueFactory(new PropertyValueFactory<>("id"));
        nameCol.setCellValueFactory(new PropertyValueFactory<>("name"));
        diseaseCol.setCellValueFactory(new PropertyValueFactory<>("disease"));
        dateCol.setCellValueFactory(new PropertyValueFactory<>("date"));
        statusCol.setCellValueFactory(new PropertyValueFactory<>("status"));
        descriptionCol.setCellValueFactory(new PropertyValueFactory<>("description"));

        patientListTableView.getItems().addAll(patientCaseArrayList);
        statusComboBox.getItems().addAll("Critical", "Not Critical");
        for(PatientCase p : patientCaseArrayList){
            patientIdComboBox.getItems().add(p.getId());
        }

    }

    @javafx.fxml.FXML
    public void backToDashboardButtonOnAction(ActionEvent actionEvent) throws IOException {
        Helper.sceneSwitcher(actionEvent,"/com/example/airplane_carrier_project_cse213/minhaz/flight-deck-officer-dashboard.fxml");
    }

    @javafx.fxml.FXML
    public void createAppointmentButtonOnAction(ActionEvent actionEvent) throws IOException {
        String id = patientIdComboBox.getValue();
        String status = statusComboBox.getValue();
        LocalDate appointmentTime = LocalDate.now();
        AppointmentReport a = new AppointmentReport(
                id, status, "Flight Deck Officer", appointmentTime
        );
        writeToBin("appointmentReports.bin", a);
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setContentText("Appointment created");
        alert.showAndWait();
        initialize();

    }
}