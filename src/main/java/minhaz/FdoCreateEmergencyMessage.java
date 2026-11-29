package minhaz;

import NonUser.InventoryItem;
import NonUser.Message;
import com.example.airplane_carrier_project_cse213.AppendableObjectOutputStream;
import com.example.airplane_carrier_project_cse213.Helper;
import javafx.event.ActionEvent;
import javafx.scene.control.*;

import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;

public class FdoCreateEmergencyMessage
{
    @javafx.fxml.FXML
    private Button backToDashboardButton;
    @javafx.fxml.FXML
    private ComboBox<String> urgencyLevelComboBox;
    @javafx.fxml.FXML
    private TextArea messageContentTextArea;
    @javafx.fxml.FXML
    private Label statusLabel;
    @javafx.fxml.FXML
    private Button sendButton;
    @javafx.fxml.FXML
    private TextArea subjectTextArea;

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
    public ArrayList<Message> readMessages(String binFile) throws IOException {
        ArrayList <Message> messageArrayList = new ArrayList<>();
        File f;
        FileInputStream fis;
        ObjectInputStream ois;
        f = new File(binFile);
        if (!f.exists() || f.length() == 0) {
            return messageArrayList;
        }
        fis = new FileInputStream(f);
        ois = new ObjectInputStream(fis);
        Message m;
        try{
            while(true){
                m = (Message) ois.readObject();
                messageArrayList.add(m);
            }
        }catch (EOFException | ClassNotFoundException e){
        }

        ois.close();
        return messageArrayList;
    }

    @javafx.fxml.FXML
    public void initialize() {
        urgencyLevelComboBox.getItems().addAll("Emergency", "Non-Urgent");
    }

    @javafx.fxml.FXML
    public void sendButtonOnAction(ActionEvent actionEvent) throws IOException {

        String subject = subjectTextArea.getText();
        String messageContent = messageContentTextArea.getText();
        String urgencyLevel = urgencyLevelComboBox.getValue();
        LocalDate sendingDate = LocalDate.now();
        int id = 100;
        ArrayList<Message> messages = readMessages("messages.bin");
        for(Message m : messages){
            id++;
        }

        Message m = new Message(
                id, subject, "Flight Deck Officer", messageContent, urgencyLevel, "Received", sendingDate
        );
        writeToBin("messages.bin", m);
        Alert a = new Alert(Alert.AlertType.CONFIRMATION);
        a.setContentText("Message Sent");
        a.showAndWait();
        statusLabel.setText("Sent");
        messageContentTextArea.clear();

    }

    @javafx.fxml.FXML
    public void backToDashboardButtonOnAction(ActionEvent actionEvent) throws IOException {
        Helper.sceneSwitcher(actionEvent,"/com/example/airplane_carrier_project_cse213/minhaz/flight-deck-officer-dashboard.fxml");

    }
}