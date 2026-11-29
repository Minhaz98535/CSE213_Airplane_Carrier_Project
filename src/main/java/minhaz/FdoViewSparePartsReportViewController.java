package minhaz;

import NonUser.Aircraft;
import NonUser.InventoryItem;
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

public class FdoViewSparePartsReportViewController
{
    @javafx.fxml.FXML
    private TableColumn<InventoryItem, String> typeCol;
    @javafx.fxml.FXML
    private TableView<InventoryItem> sparePartsTableView;
    @javafx.fxml.FXML
    private ComboBox<String> filterStatusComboBox;
    @javafx.fxml.FXML
    private TableColumn<InventoryItem, String> idCol;
    @javafx.fxml.FXML
    private TableColumn<InventoryItem, Integer> surplusCol;
    @javafx.fxml.FXML
    private TableColumn<InventoryItem, Integer> qtyCol;
    @javafx.fxml.FXML
    private TableColumn<InventoryItem, Integer> scarceCol;
    @javafx.fxml.FXML
    private TableColumn<InventoryItem, String> statusCol;
    @javafx.fxml.FXML
    private ComboBox<String> filterTypeComboBox;
    @javafx.fxml.FXML
    private TableColumn<InventoryItem, String> nameCol;

    public ArrayList<InventoryItem> readSparePartsReport(String binFile) throws IOException {
        ArrayList <InventoryItem> items = new ArrayList<>();
        File f;
        FileInputStream fis;
        ObjectInputStream ois;
        f = new File(binFile);
        if (!f.exists() || f.length() == 0) {
            return items;
        }
        fis = new FileInputStream(f);
        ois = new ObjectInputStream(fis);
        InventoryItem m;
        try{
            while(true){
                m = (InventoryItem) ois.readObject();
                items.add(m);
            }
        }catch (EOFException | ClassNotFoundException e){
        }

        ois.close();
        return items;
    }

    @javafx.fxml.FXML
    public void initialize() throws IOException {
        nameCol.setCellValueFactory(new PropertyValueFactory<>("name"));
        idCol.setCellValueFactory(new PropertyValueFactory<>("toolId"));
        typeCol.setCellValueFactory(new PropertyValueFactory<>("type"));
        statusCol.setCellValueFactory(new PropertyValueFactory<>("status"));
        qtyCol.setCellValueFactory(new PropertyValueFactory<>("quantity"));
        scarceCol.setCellValueFactory(new PropertyValueFactory<>("scarceLimit"));
        surplusCol.setCellValueFactory(new PropertyValueFactory<>("surplusLimit"));

        filterTypeComboBox.getItems().addAll("Weapons", "Propulsion Gear", "Engine", "Electronics");
        filterStatusComboBox.getItems().addAll("Scarce", "Sufficient", "Surplus");

        ArrayList<InventoryItem> arrayList = readSparePartsReport("sparePartsReports.bin");
        sparePartsTableView.getItems().addAll(arrayList);
    }

    @javafx.fxml.FXML
    public void backToDashboardButtonOnAction(ActionEvent actionEvent) throws IOException {
        Helper.sceneSwitcher(actionEvent, "/com/example/airplane_carrier_project_cse213/minhaz/flight-deck-officer-dashboard.fxml");
    }

    @javafx.fxml.FXML
    public void filterButtonOnAction(ActionEvent actionEvent) throws IOException {
        String filterType = filterTypeComboBox.getValue();
        String filterStatus = filterStatusComboBox.getValue();

        if(filterTypeComboBox.equals(null) || filterStatusComboBox.equals(null)){
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("Please select both the filters");
            alert.showAndWait();
        }
        else{
            sparePartsTableView.getItems().clear();
            ArrayList<InventoryItem> arrayList = readSparePartsReport("sparePartsReports.bin");
            for(InventoryItem i : arrayList){
                if(Objects.equals(i.getStatus(), filterStatus) && Objects.equals(i.getType(), filterType)){
                    sparePartsTableView.getItems().add(i);
                }
            }
        }
    }
}