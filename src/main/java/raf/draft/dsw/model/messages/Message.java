package raf.draft.dsw.model.messages;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Message {
    private String sadrzaj;
    private String messageType;
    private String timestamp;
    public Message(String m , String type) {
        this.sadrzaj= m;
        this.messageType= type;
        this.timestamp= LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm"));
    }

    @Override
    public String toString() {
        return String.format("[%s][%s] %s", messageType, timestamp, sadrzaj);
    }

    public String getSadrzaj() {
        return sadrzaj;
    }

    public void setSadrzaj(String sadrzaj) {
        this.sadrzaj = sadrzaj;
    }

    public String getMessageType() {
        return messageType;
    }

    public void setMessageType(String messageType) {
        this.messageType = messageType;
    }

    public String getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(String timestamp) {
        this.timestamp = timestamp;
    }
}
