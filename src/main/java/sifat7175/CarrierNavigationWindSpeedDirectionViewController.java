package sifat7175;

import NonUser.WeatherReport;
import com.example.airplane_carrier_project_cse213.Helper;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.time.LocalDate;
import java.util.ArrayList;

public class CarrierNavigationWindSpeedDirectionViewController {

    @FXML
    private TableColumn<WeatherReport, String> averagewindspeedTC;
    @FXML
    private Label shipsdirectionlabel;
    @FXML
    private TableColumn<WeatherReport, String> directionTC;
    @FXML
    private DatePicker selectdatedatepicker;
    @FXML
    private TableColumn<WeatherReport, String> emergencysituationTC;
    @FXML
    private Label emergencyalertlabel;
    @FXML
    private Label windspeedLabel;
    @FXML
    private TableView<WeatherReport> windspeedtableview;
    @FXML
    private TableColumn<WeatherReport, String> shipsdirectionTC;
    @FXML
    private Label winddirectionlabel;

    private ArrayList<WeatherReport> allReports = new ArrayList<>();

    @FXML
    public void initialize() {
        averagewindspeedTC.setCellValueFactory(new PropertyValueFactory<>("windSpeed"));
        shipsdirectionTC.setCellValueFactory(new PropertyValueFactory<>("windDirection"));
        emergencysituationTC.setCellValueFactory(new PropertyValueFactory<>("weatherCondition"));
        directionTC.setCellValueFactory(new PropertyValueFactory<>("windDirection"));

        loadData();
    }

    private void loadData() {
        allReports.clear();
        File f = new File("weather_reports.bin");
        if (f.exists()) {
            try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(f))) {
                while (true) {
                    allReports.add((WeatherReport) ois.readObject());
                }
            } catch (Exception ignored) {
            }
        }

        windspeedtableview.getItems().clear();
        windspeedtableview.getItems().addAll(allReports);

        if (!allReports.isEmpty()) {
            WeatherReport latest = allReports.get(allReports.size() - 1);
            windspeedLabel.setText(latest.getWindSpeed() + " Km");
            winddirectionlabel.setText(latest.getWindDirection());
            shipsdirectionlabel.setText(latest.getWindDirection());
        }
    }

    @FXML
    public void refreshbuttonOAC(ActionEvent actionEvent) {
        selectdatedatepicker.setValue(null);
        loadData();
    }

    @FXML
    public void enterbuttonOAC(ActionEvent actionEvent) {
        LocalDate date = selectdatedatepicker.getValue();
        windspeedtableview.getItems().clear();

        if (date == null) {
            windspeedtableview.getItems().addAll(allReports);
            return;
        }

        for (WeatherReport wr : allReports) {
            if (wr.getReportDate().equals(date)) {
                windspeedtableview.getItems().add(wr);
            }
        }
    }

    @FXML
    public void backOnActionButton(ActionEvent actionEvent) throws IOException {
        Helper.sceneSwitcher(actionEvent, "/com/example/airplane_carrier_project_cse213/sifat7175/carrierNavigationDashboard.fxml");
    }
}