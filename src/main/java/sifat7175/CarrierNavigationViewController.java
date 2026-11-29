package sifat7175;

import NonUser.gps;
import com.example.airplane_carrier_project_cse213.Helper;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import java.io.IOException;
import java.util.ArrayList;

public class CarrierNavigationViewController {

    @FXML
    private TableColumn<gps, Double> distanceTableCollumn;
    @FXML
    private Label vesselLable;
    @FXML
    private Label vessellebel;
    @FXML
    private TableColumn<gps, String> riskstatusTableCollumn;
    @FXML
    private TableColumn<gps, String> vesselidTableCollumn;
    @FXML
    private TableView<gps> nearbyvesseltraficTableView;

    @FXML
    public void initialize() {
        vesselidTableCollumn.setCellValueFactory(new PropertyValueFactory<>("aisId"));
        distanceTableCollumn.setCellValueFactory(new PropertyValueFactory<>("range"));
        riskstatusTableCollumn.setCellValueFactory(new PropertyValueFactory<>("riskLevel"));

        loadVessels();
    }

    private void loadVessels() {
        ArrayList<gps> vessels = gps.getDummyNearbyVessels();
        nearbyvesseltraficTableView.getItems().clear();
        nearbyvesseltraficTableView.getItems().addAll(vessels);
        vesselLable.setText(String.valueOf(vessels.size()));
    }

    @FXML
    public void loadnearbyvesselOnActionButton(ActionEvent actionEvent) {
        loadVessels();
    }

    @FXML
    public void dashboardOnAction(ActionEvent actionEvent) throws IOException {
        Helper.sceneSwitcher(actionEvent, "/com/example/airplane_carrier_project_cse213/sifat7175/carrierNavigationDashboard.fxml");
    }

    @FXML
    public void trackingnearbyvesselsOnAction(ActionEvent actionEvent) throws IOException {
        Helper.sceneSwitcher(actionEvent, "/com/example/airplane_carrier_project_cse213/sifat7175/carrierNavigationNearByTrackingVessel.fxml");
    }

    @FXML
    public void voyagestatusOnAction(ActionEvent actionEvent) throws IOException {
        Helper.sceneSwitcher(actionEvent, "/com/example/airplane_carrier_project_cse213/sifat7175/carriernnavigationVoyagestatusOverview.fxml");
    }

    @FXML
    public void createrouteOnAction(ActionEvent actionEvent) throws IOException {
        Helper.sceneSwitcher(actionEvent, "/com/example/airplane_carrier_project_cse213/sifat7175/carrierNavigationCreateRoute.fxml");
    }

    @FXML
    public void chartoverlaysOnAction(ActionEvent actionEvent) throws IOException {
        Helper.sceneSwitcher(actionEvent, "/com/example/airplane_carrier_project_cse213/sifat7175/carrierNavigationViewingNavigationHazardAhead.fxml");
    }

    @FXML
    public void windOnAction(ActionEvent actionEvent) throws IOException {
        Helper.sceneSwitcher(actionEvent, "/com/example/airplane_carrier_project_cse213/sifat7175/carriernavigationWindSpeedandDirection.fxml");
    }

    @FXML
    public void createweatherreportOnAction(ActionEvent actionEvent) throws IOException {
        Helper.sceneSwitcher(actionEvent, "/com/example/airplane_carrier_project_cse213/sifat7175/carriernavigationcreateweatherreport.fxml");
    }

    @FXML
    public void createnavigationreportOnAction(ActionEvent actionEvent) throws IOException {
        Helper.sceneSwitcher(actionEvent, "/com/example/airplane_carrier_project_cse213/sifat7175/carriernavugationCreateNavigationReport.fxml");
    }

    @FXML
    public void incidentreportOnAction(ActionEvent actionEvent) throws IOException {
        Helper.sceneSwitcher(actionEvent, "/com/example/airplane_carrier_project_cse213/sifat7175/carrierNavigationIncidentReport.fxml");
    }

    @FXML
    public void logoutOnAction(ActionEvent actionEvent) throws IOException {
        Helper.sceneSwitcher(actionEvent, "/com/example/airplane_carrier_project_cse213/login-view.fxml");
    }
}