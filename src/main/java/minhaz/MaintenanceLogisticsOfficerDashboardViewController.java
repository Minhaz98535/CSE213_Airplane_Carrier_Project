package minhaz;

import NonUser.Aircraft;
import NonUser.InventoryItem;
import User.User;
import com.example.airplane_carrier_project_cse213.Helper;
import javafx.event.ActionEvent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

import java.io.*;

public class MaintenanceLogisticsOfficerDashboardViewController
{
    @javafx.fxml.FXML
    private Button logOutButton;
    @javafx.fxml.FXML
    private Button updateInventorySceneButton;
    @javafx.fxml.FXML
    private Button sparePartsReportScene;
    @javafx.fxml.FXML
    private Button sparePartsSceneButton;
    @javafx.fxml.FXML
    private Button addInventorySceneButton;
    @javafx.fxml.FXML
    private Button logAircraftSceneButton;
    @javafx.fxml.FXML
    private Button viewToolsInventoryButton;
    @javafx.fxml.FXML
    private Label totalCountLabel;
    @javafx.fxml.FXML
    private Label mToolCountLabel;
    @javafx.fxml.FXML
    private Label spCountLabel;

    public int countTools(String binFile) throws IOException {
        File f = new File(binFile);
        if (!f.exists() || f.length() == 0) {
            return 0;
        }
        int count = 0;
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(f))) {
            while (true) {
                InventoryItem u = (InventoryItem) ois.readObject();
                count++;
            }
        } catch (EOFException | ClassNotFoundException ignored) {
        }
        return count;
    }


    @javafx.fxml.FXML
    public void initialize() throws IOException {
        int mTools = countTools("maintenanceTools.bin");
        int spTools = countTools("spareParts.bin");
        int total = mTools + spTools;
        mToolCountLabel.setText(mTools+"");
        spCountLabel.setText(spTools+"");
        totalCountLabel.setText(total+"");
    }

    @javafx.fxml.FXML
    public void logOutButtonOnAction(ActionEvent actionEvent) throws IOException {
        Helper.sceneSwitcher(actionEvent, "login-view.fxml");
    }

    @javafx.fxml.FXML
    public void sparePartsReportSceneOnAction(ActionEvent actionEvent) throws IOException {
        Helper.sceneSwitcher(actionEvent,"/com/example/airplane_carrier_project_cse213/minhaz/mlo-create-aircraft-parts-report-view.fxml");
    }

    @javafx.fxml.FXML
    public void addInventorySceneButtonOnAction(ActionEvent actionEvent) throws IOException {
        Helper.sceneSwitcher(actionEvent,"/com/example/airplane_carrier_project_cse213/minhaz/mlo-add-items-inventory-view.fxml");
    }

    @javafx.fxml.FXML
    public void updateInventorySceneButtonOnAction(ActionEvent actionEvent) throws IOException {
        Helper.sceneSwitcher(actionEvent,"/com/example/airplane_carrier_project_cse213/minhaz/mlo-update-existing-items-view.fxml");
    }


    @javafx.fxml.FXML
    public void sparePartsSceneButtonOnAction(ActionEvent actionEvent) throws IOException {
        Helper.sceneSwitcher(actionEvent,"/com/example/airplane_carrier_project_cse213/minhaz/mlo-check-aircraft-parts-view.fxml");
    }

    @javafx.fxml.FXML
    public void logAircraftSceneButtonOnAction(ActionEvent actionEvent) throws IOException {
        Helper.sceneSwitcher(actionEvent,"/com/example/airplane_carrier_project_cse213/minhaz/mlo-log-aircraft-into-system-view.fxml");
    }

    @javafx.fxml.FXML
    public void viewToolsInventoryButtonOnAction(ActionEvent actionEvent) throws IOException {
        Helper.sceneSwitcher(actionEvent,"/com/example/airplane_carrier_project_cse213/minhaz/mlo-view-maintenace-tools-inventory-view.fxml");
    }


}