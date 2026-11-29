package minhaz;

import NonUser.Aircraft;
import com.example.airplane_carrier_project_cse213.AppendableObjectOutputStream;
import com.example.airplane_carrier_project_cse213.Helper;
import javafx.event.ActionEvent;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import java.io.*;
import java.util.ArrayList;
import java.util.Objects;

public class FdoApproveAircraftReadinessViewController
{
    @javafx.fxml.FXML
    private TableColumn<Aircraft, Integer> aircraftIdCol;
    @javafx.fxml.FXML
    private Button backToDashboardButton;
    @javafx.fxml.FXML
    private TableColumn<Aircraft, String> aircraftTypeCol;
    @javafx.fxml.FXML
    private Button confirmButton;
    @javafx.fxml.FXML
    private TableColumn<Aircraft, String> aircraftStatusCol;
    @javafx.fxml.FXML
    private ComboBox<Integer> idSelectionComboBox;
    @javafx.fxml.FXML
    private TableView<Aircraft> aircraftTableView;

    public ArrayList<Aircraft> readAircraft(String binFile) throws IOException {
        ArrayList <Aircraft> aircraftArrayList = new ArrayList<>();
        File f;
        FileInputStream fis;
        ObjectInputStream ois;
        f = new File(binFile);
        if (!f.exists() || f.length() == 0) {
            return aircraftArrayList;
        }
        fis = new FileInputStream(f);
        ois = new ObjectInputStream(fis);
        Aircraft m;
        try{
            while(true){
                m = (Aircraft) ois.readObject();
                aircraftArrayList.add(m);
            }
        }catch (EOFException | ClassNotFoundException e){
        }

        ois.close();
        return aircraftArrayList;
    }

    public void writeToBin(String binFile, Object u) throws IOException{
        File f = new File(binFile);
        FileOutputStream fos;
        ObjectOutputStream oos;
        if(f.exists()){
            fos = new FileOutputStream(binFile, true);
            oos = new AppendableObjectOutputStream(fos);
        }
        else{
            fos = new FileOutputStream(binFile);
            oos = new ObjectOutputStream(fos);
        }
        oos.writeObject(u);
        oos.close();

    }

    public void deleteUnapprovedAircraft(String binFile, ArrayList<Aircraft> arrayList) throws IOException {
        FileOutputStream fos = new FileOutputStream(binFile);
        ObjectOutputStream oos = new ObjectOutputStream(fos);
        for (Aircraft a : arrayList) {
            if(Objects.equals(a.getAircraftStatus(), "Undecided")){
                oos.writeObject(a);
            }
        }
        oos.close();
    }

    @javafx.fxml.FXML
    public void initialize() throws IOException {
        aircraftIdCol.setCellValueFactory(new PropertyValueFactory<>("aircraftId"));
        aircraftTypeCol.setCellValueFactory(new PropertyValueFactory<>("aircraftType"));
        aircraftStatusCol.setCellValueFactory(new PropertyValueFactory<>("aircraftStatus"));

        ArrayList<Aircraft> aircraftArrayList = readAircraft("unapprovedAircrafts.bin");
        aircraftTableView.getItems().addAll(aircraftArrayList);
        for(Aircraft aCraft : aircraftArrayList){
            if(Objects.equals(aCraft.getAircraftStatus(), "Undecided")){
                idSelectionComboBox.getItems().add(aCraft.getAircraftId());
            }
        }
    }

    @javafx.fxml.FXML
    public void confirmButtonOnAction(ActionEvent actionEvent) throws IOException {
        Integer selectedId = idSelectionComboBox.getValue();
        if (selectedId == null) {
            return;
        }

        ArrayList<Aircraft> aircraftArrayList = readAircraft("unapprovedAircrafts.bin");
        for (Aircraft aCraft : aircraftArrayList) {
            if (Objects.equals(aCraft.getAircraftId(), selectedId)) {
                aCraft.setAircraftStatus("Ready");
                writeToBin("aircrafts.bin", aCraft);
                deleteUnapprovedAircraft("unapprovedAircrafts.bin", aircraftArrayList);
                break;
            }
        }

        aircraftArrayList = readAircraft("unapprovedAircrafts.bin");
        aircraftTableView.getItems().clear();
        aircraftTableView.getItems().addAll(aircraftArrayList);
        idSelectionComboBox.getItems().remove(selectedId);
    }

    @javafx.fxml.FXML
    public void backToDashboardButtonOnAction(ActionEvent actionEvent) throws IOException {
        Helper.sceneSwitcher(actionEvent,"/com/example/airplane_carrier_project_cse213/minhaz/flight-deck-officer-dashboard.fxml");

    }
}