package minhaz;

import NonUser.InventoryItem;
import NonUser.NavigationReport;
import com.example.airplane_carrier_project_cse213.Helper;
import javafx.event.ActionEvent;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import java.io.*;
import java.util.ArrayList;
import java.util.Objects;

public class FdoViewNavigationReportViewController
{
    @javafx.fxml.FXML
    private TableColumn<NavigationReport, String> typeCol;
    @javafx.fxml.FXML
    private TableColumn<NavigationReport, String> idCol;
    @javafx.fxml.FXML
    private ComboBox<String> filterPrioriyComboBox;
    @javafx.fxml.FXML
    private TableColumn<NavigationReport, String> priorityCol;
    @javafx.fxml.FXML
    private TableColumn descriptionCol;
    @javafx.fxml.FXML
    private TableView navReportTableView;

    public ArrayList<NavigationReport> readNavigationReport(String binFile) throws IOException {
        ArrayList <NavigationReport> navReportsArrayList = new ArrayList<>();
        File f;
        FileInputStream fis;
        ObjectInputStream ois;
        f = new File(binFile);
        if (!f.exists() || f.length() == 0) {
            return navReportsArrayList;
        }
        fis = new FileInputStream(f);
        ois = new ObjectInputStream(fis);
        NavigationReport m;
        try{
            while(true){
                m = (NavigationReport) ois.readObject();
                navReportsArrayList.add(m);
            }
        }catch (EOFException | ClassNotFoundException e){
        }

        ois.close();
        return navReportsArrayList;
    }

    @javafx.fxml.FXML
    public void initialize() {
        idCol.setCellValueFactory(new PropertyValueFactory<>("reportId"));
        typeCol.setCellValueFactory(new PropertyValueFactory<>("reportType"));
        priorityCol.setCellValueFactory(new PropertyValueFactory<>("priority"));
        descriptionCol.setCellValueFactory(new PropertyValueFactory<>("description"));

        filterPrioriyComboBox.getItems().addAll("High", "Medium", "Low");

    }

    @javafx.fxml.FXML
    public void backToDashboardButtonOnAction(ActionEvent actionEvent) throws IOException {
        Helper.sceneSwitcher(actionEvent, "/com/example/airplane_carrier_project_cse213/minhaz/flight-deck-officer-dashboard.fxml");
    }

    @javafx.fxml.FXML
    public void filterButtonOnAction(ActionEvent actionEvent) throws IOException {
        String filterPriority = filterPrioriyComboBox.getValue();

        if(filterPrioriyComboBox.equals(null)){
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("Please select both the filters");
            alert.showAndWait();
        }
        else{
            navReportTableView.getItems().clear();
            ArrayList<NavigationReport> arrayList = readNavigationReport("sparePartsReports.bin");
            for(NavigationReport n : arrayList){
                if(Objects.equals(n.getPriority(), filterPriority)){
                    navReportTableView.getItems().add(n);
                }
            }
        }
    }
}