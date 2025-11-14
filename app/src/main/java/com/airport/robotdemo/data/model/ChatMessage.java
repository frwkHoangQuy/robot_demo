package com.airport.robotdemo.data.model;

import java.io.Serializable;

/**
 * Chat Message Entity
 * Represent tin nhắn trong AI Chatbot
 *
 * Liên quan đến:
 * - BP-07: AI Chatbot Support
 *
 * @author Airport Robot Team
 * @version 1.0.0
 */
public class ChatMessage implements Serializable {

    public static final int TYPE_USER = 1;
    public static final int TYPE_BOT = 2;
    public static final int TYPE_SYSTEM = 3;

    private String messageId;
    private String text;
    private int type; // USER, BOT, SYSTEM
    private long timestamp;
    private String language;

    // Constructor
    public ChatMessage() {
    }

    public ChatMessage(String text, int type) {
        this.messageId = generateId();
        this.text = text;
        this.type = type;
        this.timestamp = System.currentTimeMillis();
    }

    private String generateId() {
        return "MSG_" + System.currentTimeMillis();
    }

    // Getters and Setters
    public String getMessageId() {
        return messageId;
    }

    public void setMessageId(String messageId) {
        this.messageId = messageId;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public int getType() {
        return type;
    }

    public void setType(int type) {
        this.type = type;
    }

    public long getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(long timestamp) {
        this.timestamp = timestamp;
    }

    public String getLanguage() {
        return language;
    }

    public void setLanguage(String language) {
        this.language = language;
    }

    public boolean isUserMessage() {
        return type == TYPE_USER;
    }

    public boolean isBotMessage() {
        return type == TYPE_BOT;
    }

    @Override
    public String toString() {
        return "ChatMessage{" +
                "text='" + text + '\'' +
                ", type=" + (type == TYPE_USER ? "USER" : "BOT") +
                ", timestamp=" + timestamp +
                '}';
    }
}

