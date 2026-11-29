package minhaz;

import NonUser.InventoryItem;
import com.example.airplane_carrier_project_cse213.Helper;
import javafx.event.ActionEvent;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.io.*;
import java.util.ArrayList;
import java.util.Objects;

public class MloUpdateExistingItemsViewController
{
    @javafx.fxml.FXML
    private Label qtyLabel;
    @javafx.fxml.FXML
    private ComboBox<String> selectIdComboBox;
    @javafx.fxml.FXML
    private TextField newQtyTextField;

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

    public void rewriteBinFile(String binFile, ArrayList<InventoryItem> sparePartArrayLists) throws IOException {
            FileOutputStream fos = new FileOutputStream(binFile);
            ObjectOutputStream oos = new ObjectOutputStream(fos);
            for (InventoryItem s : sparePartArrayLists) {
                oos.writeObject(s);
            }
            oos.close();
    }

    @javafx.fxml.FXML
    public void initialize() throws IOException {
        ArrayList<InventoryItem> spareParts = readSpareParts("spareParts.bin");
        for(InventoryItem s : spareParts){
            selectIdComboBox.getItems().add(s.getToolId());
        }

    }

    @javafx.fxml.FXML
    public void updateButtonOnAction(ActionEvent actionEvent) throws IOException {
        String id = selectIdComboBox.getValue();
        String newQtyText = newQtyTextField.getText();

        if (id == null || newQtyText == null || newQtyText.isBlank()) {
            Alert a = new Alert(Alert.AlertType.ERROR);
            a.setContentText("Please select an ID and enter a new quantity!");
            a.showAndWait();
            return;
        }

        int newQty = Integer.parseInt(newQtyText);
        ArrayList<InventoryItem> spareParts = readSpareParts("spareParts.bin");

        for (InventoryItem s : spareParts) {
            if (Objects.equals(s.getToolId(), id)) {
                s.setQuantity(newQty);
                s.setStatus();
                break;
            }
        }
        rewriteBinFile("spareParts.bin", spareParts); // 3. Rewrite file once after updating
        qtyLabel.setText(String.valueOf(newQty));
        newQtyTextField.clear();

        Alert confirm = new Alert(Alert.AlertType.INFORMATION);
        confirm.setContentText("Quantity updated successfully!");
        confirm.showAndWait();
    }


    @javafx.fxml.FXML
    public void backToDashboardButtonOnAction(ActionEvent actionEvent) throws IOException {
        Helper.sceneSwitcher(actionEvent,"/com/example/airplane_carrier_project_cse213/minhaz/maintenance-logistics-officer-dashboard-view.fxml");
    }


    @javafx.fxml.FXML
    public void searchButtonOnAction(ActionEvent actionEvent) throws IOException {
        String selectedId = selectIdComboBox.getValue();
        ArrayList<InventoryItem> spareParts = readSpareParts("spareParts.bin");
        for(InventoryItem s : spareParts){
            if(Objects.equals(s.getToolId(), selectedId)){
                qtyLabel.setText(toString(s.getQuantity()));
                break;
            }
        }

    }

    private String toString(int quantity) {
        return quantity+"";
    }
}