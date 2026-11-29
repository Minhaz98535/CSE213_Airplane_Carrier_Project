package sifat7175;

import NonUser.WeatherReport;
import com.example.airplane_carrier_project_cse213.Helper;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.time.LocalDate;

public class CarrierNavigationCreateweatherReportViewController {

    @FXML
    private DatePicker reportdateDatePicker;
    @FXML
    private TextField timeTF;
    @FXML
    private TextField windspeedTF;
    @FXML
    private TextField airtemperatureTF;
    @FXML
    private TextField seatemperatureTF;
    @FXML
    private TextField weatherconditionTF;
    @FXML
    private TextField winddirectionTF;
    @FXML
    private TextField waveheightTF;
    @FXML
    private TextArea descriptionOAC;

    @FXML
    public void initialize() {
    }

    @FXML
    public void submitbuttonOAC(ActionEvent actionEvent) throws IOException {
        LocalDate date = reportdateDatePicker.getValue();
        String time = timeTF.getText();
        String wave = waveheightTF.getText();
        String speed = windspeedTF.getText();
        String direction = winddirectionTF.getText();
        String condition = weatherconditionTF.getText();
        String airTemp = airtemperatureTF.getText();
        String seaTemp = seatemperatureTF.getText();
        String desc = descriptionOAC.getText();

        if (date == null || time.isEmpty() || wave.isEmpty() || speed.isEmpty() || direction.isEmpty() || condition.isEmpty() || airTemp.isEmpty() || seaTemp.isEmpty() || desc.isEmpty()) {
            return;
        }

        WeatherReport wr = new WeatherReport(date, time, wave, speed, direction, condition, airTemp, seaTemp, desc);
        File f = new File("weather_reports.bin");
        FileOutputStream fos = new FileOutputStream(f, true);
        ObjectOutputStream oos;

        if (f.length() == 0) {
            oos = new ObjectOutputStream(fos);
        } else {
            oos = new ObjectOutputStream(fos) {
                @Override
                protected void writeStreamHeader() throws IOException {
                    reset();
                }
            };
        }

        oos.writeObject(wr);
        oos.close();

        reportdateDatePicker.setValue(null);
        timeTF.clear();
        waveheightTF.clear();
        windspeedTF.clear();
        winddirectionTF.clear();
        weatherconditionTF.clear();
        airtemperatureTF.clear();
        seatemperatureTF.clear();
        descriptionOAC.clear();
    }

    @FXML
    public void backOnActionButton(ActionEvent actionEvent) throws IOException {
        Helper.sceneSwitcher(actionEvent, "/com/example/airplane_carrier_project_cse213/sifat7175/carrierNavigationDashboard.fxml");
    }
}