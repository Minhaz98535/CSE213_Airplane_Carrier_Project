package swapnil;

import NonUser.ScheduleMission;
import com.example.airplane_carrier_project_cse213.Helper;
import javafx.event.ActionEvent;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;

public class DailuFlightOperationViewController
{
    @javafx.fxml.FXML
    private TableColumn <ScheduleMission, Integer> aircraftIdCol;
    @javafx.fxml.FXML
    private TableColumn <ScheduleMission, String> missionNameCol;
    @javafx.fxml.FXML
    private DatePicker selectDateDP;
    @javafx.fxml.FXML
    private TableColumn <ScheduleMission, Integer> flightIdCol;
    @javafx.fxml.FXML
    private TableColumn <ScheduleMission, Integer> pilotIdCol;
    @javafx.fxml.FXML
    private TableView <ScheduleMission> FlightScheduleTableView;
    @javafx.fxml.FXML
    private ComboBox <String> filterByFlightStatusCB;
    @javafx.fxml.FXML
    private TableColumn <ScheduleMission, String> pilotNameCol;
    @javafx.fxml.FXML
    private TableColumn <ScheduleMission, String> flightStatusCol;

    public DailuFlightOperationViewController() throws IOException {
    }

    public ArrayList<ScheduleMission> readScheduleMissions(String binFile) throws IOException {
        ArrayList <ScheduleMission> alerts = new ArrayList<ScheduleMission>();
        File f;
        FileInputStream fis;
        ObjectInputStream ois;
        f = new File(binFile);
        if (!f.exists() || f.length() == 0) {
            return alerts;
        }
        fis = new FileInputStream(f);
        ois = new ObjectInputStream(fis);
        ScheduleMission m;
        try{
            while(true){
                m = (ScheduleMission) ois.readObject();
                alerts.add(m);
            }
        }catch (EOFException | ClassNotFoundException e){
        }

        ois.close();
        return alerts;
    }

    ArrayList <ScheduleMission> sc = readScheduleMissions("scheduleMissions.bin");

    @javafx.fxml.FXML
    public void initialize() {
        filterByFlightStatusCB.getItems().addAll("Created", "Flight Assigned", "Aircraft Assigned", "Pilot Assigned", "Ready", "In Progress", "Completed", "Cancelled");
        flightIdCol.setCellValueFactory(new PropertyValueFactory<>("flightID"));
        missionNameCol.setCellValueFactory(new PropertyValueFactory<>("missionName"));
        aircraftIdCol.setCellValueFactory(new PropertyValueFactory<>("aircraftID"));
        pilotIdCol.setCellValueFactory(new PropertyValueFactory<>("pilotID"));
        pilotNameCol.setCellValueFactory(new PropertyValueFactory<>("missionName"));
        flightStatusCol.setCellValueFactory(new PropertyValueFactory<>("missionStatus"));

        for(ScheduleMission s : sc){
            if(s.getMissionDate().equals(LocalDate.now())){
                FlightScheduleTableView.getItems().add(s);
            }
        }
    }

    @javafx.fxml.FXML
    public void backToDashboardBTN(ActionEvent actionEvent) throws IOException {
        Helper.sceneSwitcher(actionEvent, "/com/example/airplane_carrier_project_cse213/swapnil/airOperationsOfficerDashboard-view.fxml");
    }

    @javafx.fxml.FXML
    public void filterFlightScheduleByStatusBTN(ActionEvent actionEvent) {
        FlightScheduleTableView.getItems().clear();
        for(ScheduleMission s : sc){
            if(s.getMissionStatus().equals(filterByFlightStatusCB.getValue())){
                FlightScheduleTableView.getItems().add(s);
            }
        }
    }

    @javafx.fxml.FXML
    public void searchAndShowDateFilterBTN(ActionEvent actionEvent) {
        FlightScheduleTableView.getItems().clear();
        for(ScheduleMission s : sc){
            if(s.getMissionDate().equals(selectDateDP.getValue())){
                FlightScheduleTableView.getItems().add(s);
            }
        }
    }
}