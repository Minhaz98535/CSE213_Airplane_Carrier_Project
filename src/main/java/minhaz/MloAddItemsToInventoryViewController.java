package minhaz;

import NonUser.InventoryItem;
import com.example.airplane_carrier_project_cse213.AppendableObjectOutputStream;
import com.example.airplane_carrier_project_cse213.Helper;
import javafx.event.ActionEvent;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.util.Objects;

public class MloAddItemsToInventoryViewController
{
    String inventoryType;
    @javafx.fxml.FXML
    private TextField itemNameTextField;
    @javafx.fxml.FXML
    private TextField itemIdTextField;
    @javafx.fxml.FXML
    private TextField qtyTextField;
    @javafx.fxml.FXML
    private ComboBox<String> itemTypeComboBox;
    @javafx.fxml.FXML
    private ComboBox<String> inventoryTypeComboBox;
    @javafx.fxml.FXML
    private TextField surplusLimTextField;
    @javafx.fxml.FXML
    private TextField scarceLimTextField;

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

    @javafx.fxml.FXML
    public void initialize() {
        inventoryTypeComboBox.getItems().addAll("Maintenance Tool", "Spare Part");

    }

    @javafx.fxml.FXML
    public void backToDashboardButtonOnAction(ActionEvent actionEvent) throws IOException {
        Helper.sceneSwitcher(actionEvent,"/com/example/airplane_carrier_project_cse213/minhaz/maintenance-logistics-officer-dashboard-view.fxml");
    }

    @javafx.fxml.FXML
    public void addToInventoryButtonOnAction(ActionEvent actionEvent) throws IOException {
        int qty = Integer.parseInt(qtyTextField.getText());
        int scarceLimit = Integer.parseInt(scarceLimTextField.getText());
        int surplusLimit = Integer.parseInt(surplusLimTextField.getText());

        String name = itemNameTextField.getText();
        String id = itemIdTextField.getText();
        String type = itemTypeComboBox.getValue();

        InventoryItem i = new InventoryItem(
                name, id, type, qty, scarceLimit, surplusLimit
        );
        i.setStatus();

        if(Objects.equals(inventoryType, "Maintenance Tool")){
            writeToBin("maintenanceTools.bin", i);
        }
        else{
            writeToBin("spareParts.bin", i);
        }
        Alert u = new Alert(Alert.AlertType.CONFIRMATION);
        u.setContentText("Successfully Added to Inventory");
        u.showAndWait();
        Helper.sceneSwitcher(actionEvent,"/com/example/airplane_carrier_project_cse213/minhaz/mlo-add-items-inventory-view.fxml");
    }

    @javafx.fxml.FXML
    public void confirmButtonOnAction(ActionEvent actionEvent) {
        this.inventoryType = inventoryTypeComboBox.getValue();
        itemTypeComboBox.getItems().clear();

        if (Objects.equals(this.inventoryType, "Maintenance Tool")) {
            itemTypeComboBox.getItems().addAll("Power Tool", "Diagnostic", "Measurement", "Safety");
        } else if (Objects.equals(this.inventoryType, "Spare Part")) {
            itemTypeComboBox.getItems().addAll("Weapons", "Propulsion Gear", "Engine", "Electronics");
        } else {
            Alert a = new Alert(Alert.AlertType.ERROR);
            a.setContentText("Please select an Inventory Type First!");
            a.showAndWait();
        }
    }
}