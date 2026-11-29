package sifat7175;

import NonUser.NavigationReport;
import com.example.airplane_carrier_project_cse213.Helper;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

public class CarrierNavigationCreateNavigationReport {

    @FXML
    private ComboBox<String> priorityCMB;
    @FXML
    private TextField reportidTF;
    @FXML
    private TextField reporttypeTF;
    @FXML
    private TextArea navigationreporttextarea;

    @FXML
    public void initialize() {
        priorityCMB.getItems().addAll("High", "Medium", "Low");
    }

    @FXML
    public void sendbuttonOAC(ActionEvent actionEvent) throws IOException {
        String id = reportidTF.getText();
        String type = reporttypeTF.getText();
        String priority = priorityCMB.getValue();
        String desc = navigationreporttextarea.getText();

        if (id.isEmpty() || type.isEmpty() || priority == null || desc.isEmpty()) {
            return;
        }

        NavigationReport nr = new NavigationReport(id, type, priority, desc);
        File f = new File("navigation.bin");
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

        oos.writeObject(nr);
        oos.close();

        reportidTF.clear();
        reporttypeTF.clear();
        priorityCMB.setValue(null);
        navigationreporttextarea.clear();
    }

    @FXML
    public void backOnActionButton(ActionEvent actionEvent) throws IOException {
        Helper.sceneSwitcher(actionEvent, "/com/example/airplane_carrier_project_cse213/sifat7175/carrierNavigationDashboard.fxml");
    }
}