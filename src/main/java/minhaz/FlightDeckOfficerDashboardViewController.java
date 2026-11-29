package minhaz;

import NonUser.Aircraft;
import NonUser.InventoryItem;
import User.User;
import com.example.airplane_carrier_project_cse213.Helper;
import javafx.event.ActionEvent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

import java.io.*;
import java.util.ArrayList;

public class FlightDeckOfficerDashboardViewController
{
    @javafx.fxml.FXML
    private Button viewFitnessReportButton;
    @javafx.fxml.FXML
    private Button logOutButton;
    @javafx.fxml.FXML
    private Button emergencyMsgSceneButton;
    @javafx.fxml.FXML
    private Label aircraftReadyLabel;
    @javafx.fxml.FXML
    private Button aircraftReadinessSceneButton;
    @javafx.fxml.FXML
    private Label crewNumberLabel;
    @javafx.fxml.FXML
    private Button IncidentReportSceneButton;
    @javafx.fxml.FXML
    private Button inventoryReportsSceneButton;
    @javafx.fxml.FXML
    private Button appointmentViewButton;
    @javafx.fxml.FXML
    private Button navigationSceneButton;


    public int countCrew(String binFile) throws IOException {
        File f = new File(binFile);
        if (!f.exists() || f.length() == 0) {
            return 0;
        }
        int count = 0;
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(f))) {
            while (true) {
                User u = (User) ois.readObject();
                count++;
            }
        } catch (EOFException | ClassNotFoundException e) {

        }
        return count;
    }

    public int countAircraft(String binFile) throws IOException {
        File f;
        FileInputStream fis;
        ObjectInputStream ois;
        f = new File(binFile);
        if (!f.exists() || f.length() == 0) {
            return 0;
        }
        fis = new FileInputStream(f);
        ois = new ObjectInputStream(fis);
        Aircraft s;
        int count = 0;
        try{
            while(true){
                s = (Aircraft) ois.readObject();
                count++;
            }
        }catch (EOFException | ClassNotFoundException e){
        }

        ois.close();
        return count;
    }

    @javafx.fxml.FXML
    public void initialize() throws IOException {
        int crew = countCrew("users.bin");
        crewNumberLabel.setText(crew+"");
        int aircraftReady = countAircraft("aircrafts.bin");
        aircraftReadyLabel.setText(aircraftReady+"");

    }

    @javafx.fxml.FXML
    public void aircraftReadinessSceneButtonOnAction(ActionEvent actionEvent) throws IOException {
        Helper.sceneSwitcher(actionEvent, "/com/example/airplane_carrier_project_cse213/minhaz/fdo-approve-aircraft-readiness-view.fxml");
    }

    @javafx.fxml.FXML
    public void viewFitnessReportButtonOnAction(ActionEvent actionEvent) throws IOException {
        Helper.sceneSwitcher(actionEvent, "/com/example/airplane_carrier_project_cse213/minhaz/fdo-view-fitness-report-view.fxml");
    }

    @javafx.fxml.FXML
    public void emergencyMsgSceneButtonOnAction(ActionEvent actionEvent) throws IOException {
        Helper.sceneSwitcher(actionEvent, "/com/example/airplane_carrier_project_cse213/minhaz/fdo-create-emergency-brief-view.fxml");
    }

    @javafx.fxml.FXML
    public void navigationSceneButtonOnAction(ActionEvent actionEvent) throws IOException {
        Helper.sceneSwitcher(actionEvent, "/com/example/airplane_carrier_project_cse213/minhaz/fdo-view-navigation-report-view.fxml");
    }

    @javafx.fxml.FXML
    public void logOutButtonOnAction(ActionEvent actionEvent) throws IOException {
        Helper.sceneSwitcher(actionEvent, "login-view.fxml");
    }

    @javafx.fxml.FXML
    public void inventoryReportsSceneButtonOnAction(ActionEvent actionEvent) throws IOException {
        Helper.sceneSwitcher(actionEvent, "/com/example/airplane_carrier_project_cse213/minhaz/fdo-view-spare-parts-report-view.fxml");
    }

    @javafx.fxml.FXML
    public void IncidentReportSceneButton(ActionEvent actionEvent) throws IOException {
        Helper.sceneSwitcher(actionEvent, "/com/example/airplane_carrier_project_cse213/minhaz/fdo-report-accidents-view.fxml");
    }

    @javafx.fxml.FXML
    public void appointmentViewButtonOnAction(ActionEvent actionEvent) throws IOException {
        Helper.sceneSwitcher(actionEvent, "/com/example/airplane_carrier_project_cse213/minhaz/fdo-create-appointments-view.fxml");
    }
}