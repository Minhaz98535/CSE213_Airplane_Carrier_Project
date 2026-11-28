
package sohan;
import NonUser.preFlightChecklist;
import javafx.fxml.FXML;
import javafx.event.ActionEvent;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;

public class preflightCheaklistController {

    @FXML
    private CheckBox fuellevelcheakedBox;

    @FXML
    private CheckBox enginecheakedcheakbox;

    @FXML
    private CheckBox communicationsystemcheaked;

    @FXML
    private Label preflightCheakedlistfxid;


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


        // Check all checklist items
        if (!fuelChecked ||
                !engineChecked ||
                !communicationChecked) {

            preflightCheakedlistfxid.setText(
                    "Please complete all checklist items!"
            );

            return;
        }


        preflightCheakedlistfxid.setText(
                "Pre-flight checklist completed!"
        );
    }
}
