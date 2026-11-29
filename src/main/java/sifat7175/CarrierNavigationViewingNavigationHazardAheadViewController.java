package sifat7175;

import NonUser.gps;
import com.example.airplane_carrier_project_cse213.Helper;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import java.io.IOException;

public class CarrierNavigationViewingNavigationHazardAheadViewController {

    @FXML private TableColumn<gps, String> routeTC;
    @FXML private TableColumn<gps, String> positionTC;
    @FXML private TableColumn<gps, String> nameTC;
    @FXML private TableColumn<gps, Double> distanceTC;
    @FXML private TableColumn<gps, String> bearingTC;
    @FXML private TableColumn<gps, String> statusTC;
    @FXML private TableColumn<gps, String> typeTC;
    @FXML private TableView<gps> hazardaheadTableView;

    @FXML
    public void initialize() {
        routeTC.setCellValueFactory(new PropertyValueFactory<>("route"));
        positionTC.setCellValueFactory(new PropertyValueFactory<>("position"));
        nameTC.setCellValueFactory(new PropertyValueFactory<>("vesselName"));
        distanceTC.setCellValueFactory(new PropertyValueFactory<>("range"));
        bearingTC.setCellValueFactory(new PropertyValueFactory<>("heading"));
        statusTC.setCellValueFactory(new PropertyValueFactory<>("riskLevel"));
        typeTC.setCellValueFactory(new PropertyValueFactory<>("type"));
    }

    @FXML
    public void hazardsaheadbuttonOAC(ActionEvent actionEvent) {
        hazardaheadTableView.getItems().clear();
        hazardaheadTableView.getItems().addAll(gps.getDummyHazardsAhead());
    }

    @FXML
    public void backOnActionButton(ActionEvent actionEvent) throws IOException {
        Helper.sceneSwitcher(actionEvent, "/com/example/airplane_carrier_project_cse213/sifat7175/carrierNavigationDashboard.fxml");
    }
}