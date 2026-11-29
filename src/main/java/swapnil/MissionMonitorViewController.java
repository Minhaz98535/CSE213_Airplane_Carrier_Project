package swapnil;

import NonUser.ScheduleMission;
import com.example.airplane_carrier_project_cse213.Helper;
import javafx.event.ActionEvent;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;

public class MissionMonitorViewController
{
    @javafx.fxml.FXML
    private TableView <ScheduleMission> SchdeuleMissionTableView;
    @javafx.fxml.FXML
    private TableColumn <ScheduleMission, LocalDate> missionDateCol;
    @javafx.fxml.FXML
    private ComboBox <String> selectMissionStatusCB;
    @javafx.fxml.FXML
    private TableColumn <ScheduleMission, Integer> missionIdCol;
    @javafx.fxml.FXML
    private TableColumn <ScheduleMission,String> missionStatusCol;
    @javafx.fxml.FXML
    private TableColumn <ScheduleMission, Integer> flightIdCol;
    @javafx.fxml.FXML
    private TableColumn <ScheduleMission, String> missionNameCol;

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



    @javafx.fxml.FXML
    public void initialize() throws IOException {
        missionIdCol.setCellValueFactory(new PropertyValueFactory<>("missionID"));
        missionNameCol.setCellValueFactory(new PropertyValueFactory<>("missionName"));
        flightIdCol.setCellValueFactory(new PropertyValueFactory<>("flightID"));
        missionDateCol.setCellValueFactory(new PropertyValueFactory<>("missionDate"));
        missionStatusCol.setCellValueFactory(new PropertyValueFactory<>("missionStatus"));

        selectMissionStatusCB.getItems().addAll("Created", "Flight Assigned", "Aircraft Assigned", "Pilot Assigned", "Ready", "In Progress", "Completed", "Cancelled");

        ArrayList <ScheduleMission> sc = readScheduleMissions("scheduleMissions.bin");
        SchdeuleMissionTableView.getItems().addAll(sc);

    }

    @javafx.fxml.FXML
    public void filterMissionByMissionStatusBTN(ActionEvent actionEvent) throws IOException {
        SchdeuleMissionTableView.getItems().clear();
        ArrayList <ScheduleMission> sc = readScheduleMissions("scheduleMissions.bin");
        for(ScheduleMission s : sc){
            if(s.getMissionStatus().equals(selectMissionStatusCB.getValue())){
                SchdeuleMissionTableView.getItems().add(s);
            }
        }
    }

    @javafx.fxml.FXML
    public void backToDashboardBTN(ActionEvent actionEvent) throws IOException {
        Helper.sceneSwitcher(actionEvent, "/com/example/airplane_carrier_project_cse213/swapnil/airOperationsOfficerDashboard-view.fxml");
    }
}