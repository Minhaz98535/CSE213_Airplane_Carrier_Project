package sifat7175;

import NonUser.PatientCase;
import com.example.airplane_carrier_project_cse213.Helper;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.time.LocalDate;

public class MedicalOfficerCrewOverviewHealthStatusViewController {

    @FXML private TableColumn<PatientCase, String> fullnameTC;
    @FXML private TableView<PatientCase> crewoverviewhealthstatusTV;
    @FXML private TableColumn<PatientCase, String> departmentTC;
    @FXML private ComboBox<String> filterdeptCMB;

    @FXML private TableColumn<PatientCase, String> diseaseTC;
    @FXML private DatePicker dateDatepicker;
    @FXML private TableColumn<PatientCase, String> statusTC;
    @FXML private TableColumn<PatientCase, Boolean> isolationTC;
    @FXML private TableColumn<PatientCase, String> crewidTC;
    @FXML
    public void initialize() {
        crewidTC.setCellValueFactory(new PropertyValueFactory<>("id"));
        fullnameTC.setCellValueFactory(new PropertyValueFactory<>("name"));
        departmentTC.setCellValueFactory(new PropertyValueFactory<>("department"));
        diseaseTC.setCellValueFactory(new PropertyValueFactory<>("disease"));
        statusTC.setCellValueFactory(new PropertyValueFactory<>("status"));
        isolationTC.setCellValueFactory(new PropertyValueFactory<>("isolation"));

        filterdeptCMB.getItems().addAll("All", "Navigation", "Medical", "Engineering", "Aviation");
        filterdeptCMB.setValue("All");

        loadData(null, null);
    }

    @FXML
    public void loadandfilterbuttonOAC(ActionEvent actionEvent) {
        String selectedDept = filterdeptCMB.getValue();
        LocalDate selectedDate = dateDatepicker.getValue();
        loadData(selectedDept, selectedDate);
    }

    private void loadData(String dept, LocalDate date) {
        crewoverviewhealthstatusTV.getItems().clear();
        File f = new File("patient_cases.bin");
        if (!f.exists()) {
            return;
        }

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(f))) {
            while (true) {
                PatientCase pc = (PatientCase) ois.readObject();
                boolean matchDept = (dept == null || dept.equals("All") || pc.getDepartment().equalsIgnoreCase(dept));
                boolean matchDate = (date == null || pc.getDate().equals(date));

                if (matchDept && matchDate) {
                    crewoverviewhealthstatusTV.getItems().add(pc);
                }
            }
        } catch (EOFException ignored) {
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    public void backOnActionButton(ActionEvent actionEvent) throws IOException {
        Helper.sceneSwitcher(actionEvent, "/com/example/airplane_carrier_project_cse213/sifat7175/medicalofficerDashboard.fxml");
    }
}