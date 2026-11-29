package swapnil;

import NonUser.Aircraft;
import NonUser.Flight;
import NonUser.FlightSchedule;
import NonUser.ScheduleMission;
import User.Pilot;
import com.example.airplane_carrier_project_cse213.Helper;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;

public class AssignPilotViewController
{
    @javafx.fxml.FXML
    private TableView <Pilot> PilotTableView;
    @javafx.fxml.FXML
    private TableColumn <ScheduleMission, Integer> aircraftIdCol;
    @javafx.fxml.FXML
    private ComboBox <Integer> selectPilotIdCB;
    @javafx.fxml.FXML
    private TableView <ScheduleMission> AircraftTableView;
    @javafx.fxml.FXML
    private TableColumn <ScheduleMission, Integer> flightIdCol;
    @javafx.fxml.FXML
    private TableColumn <ScheduleMission, LocalDate> flightDateCol;
    @javafx.fxml.FXML
    private TableColumn <Pilot,Integer> pilotIdCol;
    @javafx.fxml.FXML
    private TableColumn <Pilot, String> signNameCol;
    @javafx.fxml.FXML
    private ComboBox <Integer> selectAircraftIdCB;
    @javafx.fxml.FXML
    private TableColumn <ScheduleMission, String> assignPilotSignNameCol;
    @javafx.fxml.FXML
    private TableColumn <Pilot, String> pilotAvailabilityCol;
    @javafx.fxml.FXML
    private TableColumn <ScheduleMission, LocalDate> FlightTimeCol;

    public AssignPilotViewController() throws IOException {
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

    public ArrayList<Pilot> readPilots(String binFile) throws IOException {
        ArrayList <Pilot> alerts = new ArrayList<Pilot>();
        File f;
        FileInputStream fis;
        ObjectInputStream ois;
        f = new File(binFile);
        if (!f.exists() || f.length() == 0) {
            return alerts;
        }
        fis = new FileInputStream(f);
        ois = new ObjectInputStream(fis);
        Pilot m;
        try{
            while(true){
                m = (Pilot) ois.readObject();
                alerts.add(m);
            }
        }catch (EOFException | ClassNotFoundException e){
        }

        ois.close();
        return alerts;
    }

    ArrayList<ScheduleMission> aircrafts = readScheduleMissions("scheduleMissions.bin");

    @FXML
    public void initialize() {
        aircraftIdCol.setCellValueFactory(new PropertyValueFactory<>("aircraftID"));
        flightIdCol.setCellValueFactory(new PropertyValueFactory<>("flightID"));
        flightDateCol.setCellValueFactory(new PropertyValueFactory<>("missionDate"));
        assignPilotSignNameCol.setCellValueFactory(new PropertyValueFactory<>("pilotName"));

        pilotIdCol.setCellValueFactory(new PropertyValueFactory<>("pilotName"));
        signNameCol.setCellValueFactory(new PropertyValueFactory<>("pilotSignName"));
        pilotAvailabilityCol.setCellValueFactory(new PropertyValueFactory<>("pilotAvailabaility"));

        AircraftTableView.getItems().addAll(aircrafts);
        for(ScheduleMission s : aircrafts){
            if(s.getAircraftID()==selectAircraftIdCB.getValue()){
                selectAircraftIdCB.getItems().add(s.getAircraftID());
            }
        }

        Pilot p = new Pilot("Nil", "Harry", "On Duty", 1002);
        Pilot p1 = new Pilot("Minha", "POtter", "Medical Leave", 1003);
        PilotTableView.getItems().add(p);
        PilotTableView.getItems().add(p1);

        selectPilotIdCB.getItems().addAll(1002, 1003);

    }

    @javafx.fxml.FXML
    public void assignPilotToAircraftBTN(ActionEvent actionEvent) {

    }

    @javafx.fxml.FXML
    public void backToDashboardBTN(ActionEvent actionEvent) throws IOException {
        Helper.sceneSwitcher(actionEvent, "/com/example/airplane_carrier_project_cse213/swapnil/airOperationsOfficerDashboard-view.fxml");
    }
}