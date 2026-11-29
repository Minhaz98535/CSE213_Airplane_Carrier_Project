package sohan;

import NonUser.preFlightChecklist;
import javafx.fxml.FXML;
import javafx.event.ActionEvent;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;

import java.io.*;
import java.util.ArrayList;
import java.time.LocalDateTime;

public class preflightCheaklistController {

    private static final String BIN_FILE =
            "data/preFlightChecklist.bin";

    @FXML
    private CheckBox fuellevelcheakedBox;

    @FXML
    private CheckBox enginecheakedcheakbox;

    @FXML
    private CheckBox communicationsystemcheaked;

    @FXML
    private Label preflightCheakedlistfxid;


    // Read all checklist records from BIN file
    public ArrayList<preFlightChecklist> readChecklist(
            String binFile) throws IOException {

        ArrayList<preFlightChecklist> checklistList =
                new ArrayList<>();

        File file = new File(binFile);

        if (!file.exists() || file.length() == 0) {
            return checklistList;
        }

        try (ObjectInputStream ois =
                     new ObjectInputStream(
                             new FileInputStream(file))) {

            while (true) {
                try {
                    preFlightChecklist checklist =
                            (preFlightChecklist) ois.readObject();

                    checklistList.add(checklist);

                } catch (EOFException e) {
                    break;

                } catch (ClassNotFoundException e) {
                    throw new IOException(
                            "Checklist class not found.", e
                    );
                }
            }
        }

        return checklistList;
    }


    // Save all checklist records into BIN file
    public void rewriteChecklist(
            String binFile,
            ArrayList<preFlightChecklist> checklistList
    ) throws IOException {

        File file = new File(binFile);
        File parent = file.getParentFile();

        if (parent != null && !parent.exists()) {
            if (!parent.mkdirs()) {
                throw new IOException(
                        "Could not create data directory."
                );
            }
        }

        try (ObjectOutputStream oos =
                     new ObjectOutputStream(
                             new FileOutputStream(file))) {

            for (preFlightChecklist checklist : checklistList) {
                oos.writeObject(checklist);
            }
        }
    }


    @FXML
    public void initialize() {
        preflightCheakedlistfxid.setText(
                "Pre-Flight Checklist"
        );
    }


    @FXML
    public void cancelbutton(ActionEvent actionEvent) {

        fuellevelcheakedBox.setSelected(false);
        enginecheakedcheakbox.setSelected(false);
        communicationsystemcheaked.setSelected(false);

        preflightCheakedlistfxid.setText(
                "Pre-Flight Checklist"
        );
    }


    @FXML
    public void submitbutton(ActionEvent actionEvent) {

        boolean fuelChecked =
                fuellevelcheakedBox.isSelected();

        boolean engineChecked =
                enginecheakedcheakbox.isSelected();

        boolean communicationChecked =
                communicationsystemcheaked.isSelected();

        // Validate checklist
        if (!fuelChecked ||
                !engineChecked ||
                !communicationChecked) {

            preflightCheakedlistfxid.setText(
                    "Please complete all checklist items!"
            );
            return;
        }

        try {
            // Read previous records
            ArrayList<preFlightChecklist> checklistList =
                    readChecklist(BIN_FILE);

            // Create a new record
            preFlightChecklist checklist =
                    new preFlightChecklist(
                            fuelChecked,
                            engineChecked,
                            communicationChecked,
                            LocalDateTime.now().toString()
                    );

            // Add the new record
            checklistList.add(checklist);

            // Save all records
            rewriteChecklist(BIN_FILE, checklistList);

            preflightCheakedlistfxid.setText(
                    "Pre-flight checklist saved successfully!"
            );

            System.out.println("Checklist saved successfully!");
            System.out.println(
                    "Total records: " + checklistList.size()
            );

        } catch (IOException e) {
            preflightCheakedlistfxid.setText(
                    "Error saving checklist!"
            );
            e.printStackTrace();
        }
    }
}