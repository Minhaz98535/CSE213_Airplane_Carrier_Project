package sifat7175;

import NonUser.gps;
import com.example.airplane_carrier_project_cse213.Helper;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

import java.io.IOException;
import java.util.Random;

public class CarrierNavigationVoyageStatusViewController {

    @FXML
    private Label distanceremaininglabel;
    @FXML
    private Label courselabel;
    @FXML
    private Label progresslabel;
    @FXML
    private Label waypointlabel;
    @FXML
    private Label currentspeedlabel;
    @FXML
    private Label currentpositionlabel;
    @FXML
    private Label statuslabel;

    private double totalDistance;
    private double remainingDistance;

    @FXML
    public void initialize() {
        totalDistance = gps.routeDistance;
        remainingDistance = gps.routeDistance;
        updateVoyageStatus();
    }

    private void updateVoyageStatus() {
        Random rand = new Random();
        int speed = 40 + rand.nextInt(21);
        double timeHours = remainingDistance / speed;
        int progress = (int) (((totalDistance - remainingDistance) / totalDistance) * 100);

        currentspeedlabel.setText(speed + " km/h");
        distanceremaininglabel.setText(String.format("%.1f Km", remainingDistance));
        progresslabel.setText(progress + "%");
        courselabel.setText(String.format("%.1f Hours", timeHours));
        waypointlabel.setText(gps.destinationWaypoint);
        currentpositionlabel.setText(gps.currentGpsPosition);

        if (remainingDistance <= 0) {
            statuslabel.setText("Arrived");
        } else {
            statuslabel.setText("Active Transit");
        }
    }

    @FXML
    public void refreshOACbutton(ActionEvent actionEvent) {
        if (totalDistance != gps.routeDistance) {
            totalDistance = gps.routeDistance;
            remainingDistance = gps.routeDistance;
        } else if (remainingDistance > 0) {
            remainingDistance = remainingDistance - 25;
            if (remainingDistance < 0) {
                remainingDistance = 0;
            }
            Random rand = new Random();
            double lat = 21.0 + rand.nextDouble();
            gps.currentGpsPosition = String.format("%.2f° N", lat);
        }
        updateVoyageStatus();
    }

    @FXML
    public void backOnActionButton(ActionEvent actionEvent) throws IOException {
        Helper.sceneSwitcher(actionEvent, "/com/example/airplane_carrier_project_cse213/sifat7175/carrierNavigationDashboard.fxml");
    }
}