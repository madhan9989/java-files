package com.example.app;

public class Message {
    private String id;
    private String senderId;
    private String receiverId;
    private String messageText;
    private String timestamp;

    public Message(String id, String senderId, String receiverId, String messageText, String timestamp) {
        this.id = id;
        this.senderId = senderId;
        this.receiverId = receiverId;
        this.messageText = messageText;
        this.timestamp = timestamp;
    }

    public String getId() { return id; }
    public String getSenderId() { return senderId; }
    public String getReceiverId() { return receiverId; }
    public String getMessageText() { return messageText; }
    public String getTimestamp() { return timestamp; }
}
