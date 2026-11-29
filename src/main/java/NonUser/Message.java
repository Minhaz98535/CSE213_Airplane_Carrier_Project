package NonUser;

import java.io.Serializable;
import java.time.LocalDate;

public class Message implements Serializable {
    private final int id;
    private String subject;
    private final String sender;
    private String messageContent;
    private String urgencyLevel;
    private String deliveryStatus;
    private final LocalDate sentDate;


    public Message(int id, String subject, String sender, String messageContent, String urgencyLevel, String deliveryStatus, LocalDate sentDate) {
        this.id = id;
        this.subject = subject;
        this.sender= sender;
        this.messageContent = messageContent;
        this.urgencyLevel = urgencyLevel;
        this.deliveryStatus = deliveryStatus;
        this.sentDate = sentDate;
    }

    public int getId() {
        return id;
    }

    public String getSender() {
        return sender;
    }

    public String getMessageContent() {
        return messageContent;
    }

    public String getUrgencyLevel() {
        return urgencyLevel;
    }

    public String getDeliveryStatus() {
        return deliveryStatus;
    }

    public LocalDate getSentDate() {
        return sentDate;
    }

    public void setDeliveryStatus(String deliveryStatus) {
        this.deliveryStatus = deliveryStatus;
    }

    public void setUrgencyLevel(String urgencyLevel) {
        this.urgencyLevel = urgencyLevel;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }
}

