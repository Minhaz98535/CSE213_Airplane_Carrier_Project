package minhaz;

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

public class MloCheckAircraftPartsViewController
{
    @javafx.fxml.FXML
    private TableColumn<InventoryItem, Integer> scarcityTableCol;
    @javafx.fxml.FXML
    private TableColumn<InventoryItem, String> nameTableCol;
    @javafx.fxml.FXML
    private ComboBox<String> typeComboBox;
    @javafx.fxml.FXML
    private TableColumn<InventoryItem, Integer> qtyTableCol;
    @javafx.fxml.FXML
    private ComboBox<String> statusComboBox;
    @javafx.fxml.FXML
    private TableView<InventoryItem> sparePartsTableView;
    @javafx.fxml.FXML
    private TableColumn<InventoryItem, String> idTableCol;
    @javafx.fxml.FXML
    private TableColumn<InventoryItem, Integer> surplusTableCol;
    @javafx.fxml.FXML
    private TableColumn<InventoryItem, String> statusTableCol;
    @javafx.fxml.FXML
    private TableColumn<InventoryItem, String> typeTableCol;

    public ArrayList<InventoryItem> readSpareParts(String binFile) throws IOException {
        ArrayList <InventoryItem> sparePartsArrayList = new ArrayList<>();
        File f;
        FileInputStream fis;
        ObjectInputStream ois;
        f = new File(binFile);
        if (!f.exists() || f.length() == 0) {
            return sparePartsArrayList;
        }
        fis = new FileInputStream(f);
        ois = new ObjectInputStream(fis);
        InventoryItem s;
        try{
            while(true){
                s = (InventoryItem) ois.readObject();
                sparePartsArrayList.add(s);
            }
        }catch (EOFException | ClassNotFoundException e){
        }

        ois.close();
        return sparePartsArrayList;
    }

    @javafx.fxml.FXML
    public void initialize() throws IOException {
        typeComboBox.getItems().addAll("Weapons", "Propulsion Gear", "Engine", "Electronics");
        statusComboBox.getItems().addAll("Scarce", "Sufficient", "Surplus");

        idTableCol.setCellValueFactory(new PropertyValueFactory<>("toolId"));
        nameTableCol.setCellValueFactory(new PropertyValueFactory<>("name"));
        typeTableCol.setCellValueFactory(new PropertyValueFactory<>("type"));
        qtyTableCol.setCellValueFactory(new PropertyValueFactory<>("quantity"));
        statusTableCol.setCellValueFactory(new PropertyValueFactory<>("status"));
        scarcityTableCol.setCellValueFactory(new PropertyValueFactory<>("scarceLimit"));
        surplusTableCol.setCellValueFactory(new PropertyValueFactory<>("surplusLimit"));

        ArrayList<InventoryItem> m = readSpareParts("spareParts.bin");
        sparePartsTableView.getItems().addAll(m);

    }

    @javafx.fxml.FXML
    public void resetButtonOnAction(ActionEvent actionEvent) throws IOException {
        typeComboBox.getItems().clear();
        statusComboBox.getItems().clear();
        sparePartsTableView.getItems().clear();
        this.initialize();
    }

    @javafx.fxml.FXML
    public void filterButtonOnAction(ActionEvent actionEvent) throws IOException {
        sparePartsTableView.getItems().clear();
        ArrayList<InventoryItem> m = readSpareParts("spareParts.bin");
        if(typeComboBox.getValue() == null || statusComboBox.getValue() == null){
            Alert a = new Alert(Alert.AlertType.ERROR);
            a.setContentText("Please Select both the filters!");
            a.showAndWait();
        }
        else{
            String type = typeComboBox.getValue();
            String status = statusComboBox.getValue();
            for(InventoryItem i : m){
                if(Objects.equals(i.getStatus(), status) && Objects.equals(i.getType(), type)){
                    sparePartsTableView.getItems().add(i);
                }
            }
        }
    }

    @javafx.fxml.FXML
    public void backToDashboardButtonOnAction(ActionEvent actionEvent) throws IOException {
        Helper.sceneSwitcher(actionEvent,"/com/example/airplane_carrier_project_cse213/minhaz/maintenance-logistics-officer-dashboard-view.fxml");
    }
}