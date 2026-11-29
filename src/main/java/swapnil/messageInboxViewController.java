package swapnil;

import NonUser.Message;
import javafx.event.ActionEvent;
import javafx.scene.control.*;

import java.time.LocalDate;

public class messageInboxViewController
{
    @javafx.fxml.FXML
    private TableColumn <Message, LocalDate> messaegDateCol;
    @javafx.fxml.FXML
    private TableColumn <Message, String> senderCol;
    @javafx.fxml.FXML
    private TextField showSubjectTF;
    @javafx.fxml.FXML
    private TableColumn <Message, Integer> messageIdCol;
    @javafx.fxml.FXML
    private TextArea showMessageBodyTA;
    @javafx.fxml.FXML
    private ComboBox <String>  selectMEssageIdCB;
    @javafx.fxml.FXML
    private TableColumn <Message, String>  subjectCol;
    @javafx.fxml.FXML
    private TableView <Message> MessageTableView;
    @javafx.fxml.FXML
    private TableColumn <Message, String>  urgencyLevelCol;
    @javafx.fxml.FXML
    private ComboBox <String> filterStatusCB;
    @javafx.fxml.FXML
    private ComboBox <String> filterUrgencyLabelCB;

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void openSelectedMessaegeIdDetailsBTN(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void backToDashBoardBTN(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void filterMEssageByFilterBTN(ActionEvent actionEvent) {
    }
}