package swapnil;

import NonUser.*;
import com.example.airplane_carrier_project_cse213.Helper;
import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;

public class flightScheduleApprovalViewController
{
    @javafx.fxml.FXML
    private TableColumn <ScheduleMission, String> missionNameCol;
    @javafx.fxml.FXML
    private CheckBox isApprovedCHK;
    @javafx.fxml.FXML
    private TableColumn <ScheduleMission, Integer> flightIdCol;
    @javafx.fxml.FXML
    private TableColumn <ScheduleMission, LocalDate> flightDateCol;
    @javafx.fxml.FXML
    private TableView <ScheduleMission> FlightScheduleTableView;
    @javafx.fxml.FXML
    private ComboBox <Integer> selectFlightIdCB;
    @javafx.fxml.FXML
    private TableColumn <ScheduleMission, Boolean> isApprovedCol;
    @javafx.fxml.FXML
    private TableColumn <ScheduleMission, String> flightTimeCol;

    public ArrayList<FlightSchedule> readFlightSchedules(String binFile) throws IOException {
        ArrayList <FlightSchedule> alerts = new ArrayList<FlightSchedule>();
        File f;
        FileInputStream fis;
        ObjectInputStream ois;
        f = new File(binFile);
        if (!f.exists() || f.length() == 0) {
            return alerts;
        }
        fis = new FileInputStream(f);
        ois = new ObjectInputStream(fis);
        FlightSchedule m;
        try{
            while(true){
                m = (FlightSchedule) ois.readObject();
                alerts.add(m);
            }
        }catch (EOFException | ClassNotFoundException e){
        }

        ois.close();
        return alerts;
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

    public void rewriteScheduleMissions(String binFile, ArrayList<ScheduleMission> alerts) throws IOException {
        FileOutputStream fos = new FileOutputStream(binFile);
        ObjectOutputStream oos = new ObjectOutputStream(fos);
        for (ScheduleMission m : alerts) {
            oos.writeObject(m);
        }
        oos.close();
    }

    public void rewriteFlightSchedules(String binFile, ArrayList<FlightSchedule> alerts) throws IOException {
        FileOutputStream fos = new FileOutputStream(binFile);
        ObjectOutputStream oos = new ObjectOutputStream(fos);
        for (FlightSchedule m : alerts) {
            oos.writeObject(m);
        }
        oos.close();
    }

    @javafx.fxml.FXML
    public void initialize() throws IOException {
        flightIdCol.setCellValueFactory(new PropertyValueFactory<>("flightID"));
        flightDateCol.setCellValueFactory(new PropertyValueFactory<>("missionDate"));
        flightTimeCol.setCellValueFactory(new PropertyValueFactory<>("flightTime"));
        missionNameCol.setCellValueFactory(new PropertyValueFactory<>("missionName"));
        isApprovedCol.setCellValueFactory(new PropertyValueFactory<>("isFlightApproved"));

        ArrayList <FlightSchedule> flights = readFlightSchedules("flightSchedules.bin");
        ArrayList <ScheduleMission> scFlights = readScheduleMissions("scheduleMissions.bin");
        FlightScheduleTableView.getItems().addAll(scFlights);
        for(FlightSchedule f : flights){
            selectFlightIdCB.getItems().add(f.getFlightId());
        }

    }

    @javafx.fxml.FXML
    public void actionRejectBTN(ActionEvent actionEvent) throws IOException {
        ArrayList <FlightSchedule> flights = readFlightSchedules("flightSchedules.bin");
        for(FlightSchedule f : flights){
            if(f.getFlightId()==selectFlightIdCB.getValue()){
                f.setApproved(false);
                f.setPending(false);
                f.setFlightStatus("Rejected");
                break;
            }
        }

        ArrayList <ScheduleMission> scFlights = readScheduleMissions("scheduleMissions.bin");
        for(ScheduleMission f : scFlights){
            if(f.getFlightID()==selectFlightIdCB.getValue()){
                f.setFlightApproved(false);
                f.setFlightPending(false);
                break;
            }
        }

        rewriteFlightSchedules("flightSchedules.bin", flights);
        flights = readFlightSchedules("flightSchedules.bin");

        FlightScheduleTableView.getItems().clear();
        FlightScheduleTableView.getItems().addAll(scFlights);
        Alert a= new Alert(Alert.AlertType.CONFIRMATION);
        a.setContentText("Are you Sure?");
        a.showAndWait();
    }

    @javafx.fxml.FXML
    public void backToDashboardBTN(ActionEvent actionEvent) throws IOException {
        Helper.sceneSwitcher(actionEvent, "/com/example/airplane_carrier_project_cse213/swapnil/carrierCaptainDashboard-view.fxml");
    }

    @javafx.fxml.FXML
    public void flterFlightScheduleByApprovedCheckBoxBTN(ActionEvent actionEvent) throws IOException {
        ArrayList <ScheduleMission> scFlights = readScheduleMissions("scheduleMissions.bin");
        FlightScheduleTableView.getItems().clear();
        for(ScheduleMission f : scFlights){
            if(isApprovedCHK.isSelected() && f.isFlightApproved()){
                FlightScheduleTableView.getItems().add(f);
            }
        }
        selectFlightIdCB.getItems().clear();
        for(ScheduleMission f : FlightScheduleTableView.getItems()){
            selectFlightIdCB.getItems().add(f.getFlightID());
        }
    }

    @javafx.fxml.FXML
    public void actionApproveBTN(ActionEvent actionEvent) throws IOException {
        ArrayList <FlightSchedule> flights = readFlightSchedules("flightSchedules.bin");
        for(FlightSchedule f : flights){
            if(f.getFlightId()==selectFlightIdCB.getValue()){
                f.setApproved(true);
                f.setPending(false);
                f.setFlightStatus("Approved");
                break;
            }
        }
        rewriteFlightSchedules("flightSchedules.bin", flights);
        flights = readFlightSchedules("flightSchedules.bin");

        ArrayList <ScheduleMission> scFlights = readScheduleMissions("scheduleMissions.bin");
        for(ScheduleMission f : scFlights){
            if(f.getFlightID()==selectFlightIdCB.getValue()){
                f.setFlightApproved(true);
                f.setFlightPending(false);
                break;
            }
        }

        rewriteFlightSchedules("flightSchedules.bin", flights);
        flights = readFlightSchedules("flightSchedules.bin");

        FlightScheduleTableView.getItems().clear();
        FlightScheduleTableView.getItems().addAll(scFlights);
        Alert a= new Alert(Alert.AlertType.CONFIRMATION);
        a.setContentText("Are you Sure?");
        a.showAndWait();
    }
}