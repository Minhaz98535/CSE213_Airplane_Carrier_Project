package sifat7175;

import NonUser.PatientCase;
import com.example.airplane_carrier_project_cse213.Helper;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.time.LocalDate;

public class MedicalOfficerDailyMedicalReportViewController {

    @FXML
    private Label totalcountLabel;
    @FXML
    private DatePicker dateDatePicker;
    @FXML
    private TextField departmentTF;

    @FXML
    public void initialize() {
    }

    @FXML
    public void loadbuttonOAC(ActionEvent actionEvent) {
        LocalDate selectedDate = dateDatePicker.getValue();
        String dept = departmentTF.getText();

        if (selectedDate == null) {
            totalcountLabel.setText("Please select a date first!");
            return;
        }

        int count = 0;
        File f = new File("patient_cases.bin");

        if (!f.exists()) {
            totalcountLabel.setText("Total Count: 0");
            return;
        }

        try {
            FileInputStream fis = new FileInputStream(f);
            ObjectInputStream ois = new ObjectInputStream(fis);

            while (true) {
                try {
                    PatientCase pc = (PatientCase) ois.readObject();

                    // যদি ডিপার্টমেন্ট ফাঁকা থাকে তবে শুধু তারিখ মিলাবে, আর লিখলে দুটোই মিলাবে
                    if (dept.isEmpty()) {
                        if (pc.getDate().equals(selectedDate)) {
                            count++;
                        }
                    } else {
                        if (pc.getDate().equals(selectedDate) && pc.getDepartment().equalsIgnoreCase(dept)) {
                            count++;
                        }
                    }

                } catch (EOFException e) {
                    break;
                }
            }
            ois.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

        totalcountLabel.setText("Total Count: " + count);
    }

    @FXML
    public void backOnActionButton(ActionEvent actionEvent) throws IOException {
        Helper.sceneSwitcher(actionEvent, "/com/example/airplane_carrier_project_cse213/sifat7175/medicalofficerDashboard.fxml");
    }
}