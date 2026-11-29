package minhaz;

import NonUser.InventoryItem;
import com.example.airplane_carrier_project_cse213.AppendableObjectOutputStream;
import com.example.airplane_carrier_project_cse213.Helper;
import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.io.*;
import java.util.ArrayList;
import java.util.Objects;

public class MloCreateAircraftPartsReportViewController
{
    @javafx.fxml.FXML
    private TextArea subjectTextArea;
    @javafx.fxml.FXML
    private TableColumn<InventoryItem, String> statusCol;
    @javafx.fxml.FXML
    private Button backToDashboardButton;
    @javafx.fxml.FXML
    private TableView<InventoryItem> statusTableView;
    @javafx.fxml.FXML
    private Label deliveryStatusLabel;
    @javafx.fxml.FXML
    private ComboBox<String> sparePartIdComboBox;
    @javafx.fxml.FXML
    private Button addButton;
    @javafx.fxml.FXML
    private Button sendButton;
    @javafx.fxml.FXML
    private TableColumn<InventoryItem, String> itemCol;
    public ArrayList<InventoryItem> sparePartsArrayList = new ArrayList<>();

    public void writeToBin(String binFile, Object u) throws IOException {
        File f;
        FileOutputStream fos;
        ObjectOutputStream oos;
        f = new File(binFile);
        if(f.exists()){
            fos = new FileOutputStream(f, true);
            oos = new AppendableObjectOutputStream(fos);
        }
        else{
            fos = new FileOutputStream(f);
            oos = new ObjectOutputStream(fos);
        }
        oos.writeObject(u);
        oos.close();
    }

    public ArrayList<InventoryItem> readSpareParts(String binFile) throws IOException {
        ArrayList <InventoryItem> arrayList = new ArrayList<>();
        File f;
        FileInputStream fis;
        ObjectInputStream ois;
        f = new File(binFile);
        if (!f.exists() || f.length() == 0) {
            return arrayList;
        }
        fis = new FileInputStream(f);
        ois = new ObjectInputStream(fis);
        InventoryItem s;
        try{
            while(true){
                s = (InventoryItem) ois.readObject();
                arrayList.add(s);
            }
        }catch (EOFException | ClassNotFoundException e){
        }

        ois.close();
        return arrayList;
    }

    @javafx.fxml.FXML
    public void initialize() throws IOException {

        ArrayList<InventoryItem> a = readSpareParts("spareParts.bin");
        for(InventoryItem i : a){
            sparePartIdComboBox.getItems().add(i.getToolId());
        }
        statusCol.setCellValueFactory(new PropertyValueFactory<>("status"));
        itemCol.setCellValueFactory(new PropertyValueFactory<>("name"));
    }

    @javafx.fxml.FXML
    public void sendButtonOnAction(ActionEvent actionEvent) throws IOException {
        if(!sparePartsArrayList.isEmpty()) {
            for (InventoryItem i : sparePartsArrayList) {
                writeToBin("sparePartsReports.bin", i);
            }

            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setContentText("Report Sent to Flight Deck Officer");
            alert.showAndWait();
            subjectTextArea.clear();
            statusTableView.getItems().clear();
            sparePartsArrayList.clear();
            deliveryStatusLabel.setText("Sent");
        }
    }

    @javafx.fxml.FXML
    public void addButtonOnAction(ActionEvent actionEvent) throws IOException {
        String sparePartId = sparePartIdComboBox.getValue();
        ArrayList<InventoryItem> arrayListOnMemory = readSpareParts("spareParts.bin");
        for(InventoryItem a : arrayListOnMemory){
            if(Objects.equals(a.getToolId(), sparePartId)){
                sparePartsArrayList.add(a);
            }
        }
        statusTableView.getItems().clear();
        deliveryStatusLabel.setText("Not Sent");
    }

    @javafx.fxml.FXML
    public void backToDashboardButtonOnAction(ActionEvent actionEvent) throws IOException {
        Helper.sceneSwitcher(actionEvent,"/com/example/airplane_carrier_project_cse213/minhaz/maintenance-logistics-officer-dashboard-view.fxml");
    }

    @javafx.fxml.FXML
    public void searchButtonOnAction(ActionEvent actionEvent) throws IOException {
        statusTableView.getItems().clear();
        String sparePartId = sparePartIdComboBox.getValue();
        ArrayList<InventoryItem> arrayListOnMemory = readSpareParts("spareParts.bin");
        for(InventoryItem a : arrayListOnMemory){
            if(Objects.equals(a.getToolId(), sparePartId)){
                statusTableView.getItems().add(a);
            }
        }

    }
}