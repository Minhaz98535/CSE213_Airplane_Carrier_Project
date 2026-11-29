package sifat7175;

import NonUser.IncidentReport;
import com.example.airplane_carrier_project_cse213.Helper;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.time.LocalDate;
import java.util.ArrayList;

public class CarrierNavigationViewIncidentReportViewController {

    @FXML
    private TableColumn<IncidentReport, String> aircraftIdCol;
    @FXML
    private ComboBox<String> selectReportIdCB;
    @FXML
    private ComboBox<String> filterDamageCB;
    @FXML
    private TableColumn<IncidentReport, String> incidentLocationCol;
    @FXML
    private TableColumn<IncidentReport, String> damageSeverityCol;
    @FXML
    private TableColumn<IncidentReport, LocalDate> reportDateCol;
    @FXML
    private TableColumn<IncidentReport, Integer> reportIdCol;
    @FXML
    private TableView<IncidentReport> IncidentReportTableView;

    private ArrayList<IncidentReport> allReports = new ArrayList<>();

    @FXML
    public void initialize() {
        reportIdCol.setCellValueFactory(new PropertyValueFactory<>("reportId"));
        reportDateCol.setCellValueFactory(new PropertyValueFactory<>("reportDate"));
        aircraftIdCol.setCellValueFactory(new PropertyValueFactory<>("reportType"));
        incidentLocationCol.setCellValueFactory(new PropertyValueFactory<>("incidentLocation"));
        damageSeverityCol.setCellValueFactory(new PropertyValueFactory<>("damageSeverity"));

        loadDataFromBin();

        IncidentReportTableView.getItems().addAll(allReports);

        filterDamageCB.getItems().addAll("All", "High", "Medium", "Low");
        selectReportIdCB.getItems().add("All");
        for (IncidentReport ir : allReports) {
            selectReportIdCB.getItems().add(String.valueOf(ir.getReportId()));
        }
    }

    private void loadDataFromBin() {
        File f = new File("incidentReports.bin");
        if (!f.exists()) {
            return;
        }

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(f))) {
            while (true) {
                IncidentReport ir = (IncidentReport) ois.readObject();
                allReports.add(ir);
            }
        } catch (Exception ignored) {
        }
    }

    @FXML
    public void filterReportByDamageBTN(ActionEvent actionEvent) {
        String damage = filterDamageCB.getValue();
        String repId = selectReportIdCB.getValue();

        IncidentReportTableView.getItems().clear();

        for (IncidentReport ir : allReports) {
            boolean matchDamage = (damage == null || damage.equals("All") || ir.getDamageSeverity().equalsIgnoreCase(damage));
            boolean matchId = (repId == null || repId.equals("All") || String.valueOf(ir.getReportId()).equals(repId));

            if (matchDamage && matchId) {
                IncidentReportTableView.getItems().add(ir);
            }
        }
    }

    @FXML
    public void backToDashboardBTN(ActionEvent actionEvent) throws IOException {
        Helper.sceneSwitcher(actionEvent, "/com/example/airplane_carrier_project_cse213/sifat7175/carrierNavigationDashboard.fxml");
    }
}