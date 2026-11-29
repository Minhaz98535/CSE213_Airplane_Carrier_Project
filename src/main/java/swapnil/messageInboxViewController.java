package swapnil;

import NonUser.Message;
import NonUser.Mission;
import com.example.airplane_carrier_project_cse213.Helper;
import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;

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
    private ComboBox <Integer>  selectMEssageIdCB;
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

    public messageInboxViewController() throws IOException {
    }

    public ArrayList<Message> readMessages(String binFile) throws IOException {
        ArrayList <Message> missions = new ArrayList<Message>();
        File f;
        FileInputStream fis;
        ObjectInputStream ois;
        f = new File(binFile);
        if (!f.exists() || f.length() == 0) {
            return missions;
        }
        fis = new FileInputStream(f);
        ois = new ObjectInputStream(fis);
        Message m;
        try{
            while(true){
                m = (Message) ois.readObject();
                missions.add(m);
            }
        }catch (EOFException | ClassNotFoundException e){
        }

        ois.close();
        return missions;
    }

    public void rewriteMessages(String binFile, ArrayList<Message> missions) throws IOException {
        FileOutputStream fos = new FileOutputStream(binFile);
        ObjectOutputStream oos = new ObjectOutputStream(fos);
        for (Message m : missions) {
            oos.writeObject(m);
        }
        oos.close();
    }

    ArrayList <Message> messages = readMessages("messages.bin");

    @javafx.fxml.FXML
    public void initialize() throws IOException {
        messageIdCol.setCellValueFactory(new PropertyValueFactory<>("id"));
        messaegDateCol.setCellValueFactory(new PropertyValueFactory<>("sentDate"));
        senderCol.setCellValueFactory(new PropertyValueFactory<>("sender"));
        subjectCol.setCellValueFactory(new PropertyValueFactory<>("subject"));
        urgencyLevelCol.setCellValueFactory(new PropertyValueFactory<>("urgencyLevel"));

        filterUrgencyLabelCB.getItems().addAll("Urgent", "General");
        filterStatusCB.getItems().addAll("Unread", "Read");

        for(Message m : messages){
            if(m.getDeliveryStatus().equals("Unread")){
                MessageTableView.getItems().add(m);
                selectMEssageIdCB.getItems().add(m.getId());
            }
        }


    }

    @javafx.fxml.FXML
    public void openSelectedMessaegeIdDetailsBTN(ActionEvent actionEvent) {
        for(Message m: messages){
            if(m.getId()==selectMEssageIdCB.getValue()){
                showSubjectTF.setText(m.getSubject());
                showMessageBodyTA.setText(m.getMessageContent());
                m.setDeliveryStatus("Read");
                break;
            }
        }

    }

    @javafx.fxml.FXML
    public void backToDashBoardBTN(ActionEvent actionEvent) throws IOException {
        Helper.sceneSwitcher(actionEvent, "/com/example/airplane_carrier_project_cse213/swapnil/carrierCaptainDashboard-view.fxml");
    }

    @javafx.fxml.FXML
    public void filterMEssageByFilterBTN(ActionEvent actionEvent) throws IOException {
        String fUrgency = filterUrgencyLabelCB.getValue();
        String fStatus = filterStatusCB.getValue();
        MessageTableView.getItems().clear();
        for (Message m : messages){
            if(fUrgency==null && fStatus!=null && fStatus.equals(m.getDeliveryStatus())){
                MessageTableView.getItems().add(m);
            }
            else if(fStatus==null && fUrgency!=null && fUrgency.equals(m.getUrgencyLevel())){
                MessageTableView.getItems().add(m);
            }
            else if(fStatus!=null && fUrgency!=null){
                if(fUrgency.equals(m.getUrgencyLevel()) && fUrgency.equals(m.getUrgencyLevel())){
                    MessageTableView.getItems().add(m);
                }
            }
        }
    }
}