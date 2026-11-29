package swapnil;

import NonUser.Aircraft;
import NonUser.FlightSchedule;
import NonUser.ScheduleMission;
import com.example.airplane_carrier_project_cse213.Helper;
import javafx.event.ActionEvent;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.text.Text;

import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;

public class AssignAircraftViewController
{
    @javafx.fxml.FXML
    private Text a;
    @javafx.fxml.FXML
    private TableView <ScheduleMission> ScheduleMissionTableView;
    @javafx.fxml.FXML
    private TableColumn <Aircraft, String> aircraftTypeCol;
    @javafx.fxml.FXML
    private TableColumn <Aircraft, Integer> aircraftIDCol;
    @javafx.fxml.FXML
    private TableColumn <Aircraft, String> aircraftAvailabilityCol;
    @javafx.fxml.FXML
    private TableView <Aircraft> AircraftTableView;
    @javafx.fxml.FXML
    private ComboBox <Integer> selectAircraftIdCB;
    @javafx.fxml.FXML
    private ComboBox <Integer> selectFlightIdCB;
    @javafx.fxml.FXML
    private TableColumn <ScheduleMission, LocalDate> flightsDateCol;
    @javafx.fxml.FXML
    private TableColumn <ScheduleMission, Integer> aircraftiDCol;
    @javafx.fxml.FXML
    private TableColumn <ScheduleMission, Integer> flightIDCol;
    @javafx.fxml.FXML
    private TableColumn <ScheduleMission, String> missionNamesCol;
    @javafx.fxml.FXML
    private TableColumn <ScheduleMission, String> flightTimesCol;

    public AssignAircraftViewController() throws IOException {
    }

    public ArrayList<Aircraft> readAircrafts(String binFile) throws IOException {
        ArrayList <Aircraft> aircrafts = new ArrayList<Aircraft>();
        File f;
        FileInputStream fis;
        ObjectInputStream ois;
        f = new File(binFile);
        if (!f.exists() || f.length() == 0) {
            return aircrafts;
        }
        fis = new FileInputStream(f);
        ois = new ObjectInputStream(fis);
        Aircraft m;
        try{
            while(true){
                m = (Aircraft) ois.readObject();
                aircrafts.add(m);
            }
        }catch (EOFException | ClassNotFoundException e){
        }

        ois.close();
        return aircrafts;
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

    public void rewriteScheduleMission(String binFile, ArrayList<ScheduleMission> alerts) throws IOException {
        FileOutputStream fos = new FileOutputStream(binFile);
        ObjectOutputStream oos = new ObjectOutputStream(fos);
        for (ScheduleMission m : alerts) {
            oos.writeObject(m);
        }
        oos.close();
    }

    public void rewriteAircrafts(String binFile, ArrayList<Aircraft> alerts) throws IOException {
        FileOutputStream fos = new FileOutputStream(binFile);
        ObjectOutputStream oos = new ObjectOutputStream(fos);
        for (Aircraft m : alerts) {
            oos.writeObject(m);
        }
        oos.close();
    }

    ArrayList <ScheduleMission> sc = readScheduleMissions("scheduleMissions.bin");
    ArrayList <Aircraft> aircrafts = readAircrafts("aircrafts.bin");

    @javafx.fxml.FXML
    public void initialize() {
        flightIDCol.setCellValueFactory(new PropertyValueFactory<>("flightID"));
        missionNamesCol.setCellValueFactory(new PropertyValueFactory<>("missionName"));
        flightsDateCol.setCellValueFactory(new PropertyValueFactory<>("missionDate"));
        flightTimesCol.setCellValueFactory(new PropertyValueFactory<>("flightTime"));
        aircraftiDCol.setCellValueFactory(new PropertyValueFactory<>("aircraftID"));

        aircraftIDCol.setCellValueFactory(new PropertyValueFactory<>("aircraftId"));
        aircraftTypeCol.setCellValueFactory(new PropertyValueFactory<>("aircraftType"));
        aircraftAvailabilityCol.setCellValueFactory(new PropertyValueFactory<>("aircraftStatus"));

        for(ScheduleMission s : sc){
            if(s.getAircraftID()==-1){
                ScheduleMissionTableView.getItems().add(s);
            }
        }
        AircraftTableView.getItems().addAll(aircrafts);

        for(ScheduleMission s : ScheduleMissionTableView.getItems()){
            selectFlightIdCB.getItems().add(s.getFlightID());
        }

        for(Aircraft a : aircrafts){
            if(a.getAircraftStatus().equals("Ready")){
                selectAircraftIdCB.getItems().add(a.getAircraftId());
            }
        }

    }

    @javafx.fxml.FXML
    public void assignAircraftToFlightScheduleBTN(ActionEvent actionEvent) throws IOException {
        for(ScheduleMission s : sc){
            if(s.getFlightID() ==selectFlightIdCB.getValue()){
                s.setAircraftID(selectAircraftIdCB.getValue());
                s.setMissionStatus("Aircraft Assigned");
                break;
            }
        }
        for(Aircraft a : aircrafts){
            if(selectAircraftIdCB.getValue().equals(a.getAircraftId())){
                a.setAircraftStatus("Assigned");
            }
        }
        rewriteAircrafts("aircrafts.bin", aircrafts);
        aircrafts = readAircrafts("aircrafts.bin");
        rewriteScheduleMission("scheduleMissions.bin", sc);
        sc = readScheduleMissions("scheduleMissions.bin");
        ScheduleMissionTableView.getItems().clear();
        AircraftTableView.getItems().clear();

        AircraftTableView.getItems().addAll(aircrafts);
        for(ScheduleMission s : sc){
            if(s.getAircraftID()==-1){
                ScheduleMissionTableView.getItems().add(s);
            }
        }
        selectAircraftIdCB.getItems().removeAll();
        for(Aircraft a : aircrafts){
            if(a.getAircraftStatus().equals("Ready")){
                selectAircraftIdCB.getItems().add(a.getAircraftId());
            }
        }

    }

    @javafx.fxml.FXML
    public void backToDashboardBTN(ActionEvent actionEvent) throws IOException {
        Helper.sceneSwitcher(actionEvent, "/com/example/airplane_carrier_project_cse213/swapnil/airOperationsOfficerDashboard-view.fxml");
    }
}