package com.airport.robotdemo.data.model;

import java.io.Serializable;

/**
 * Voice Command Entity
 * Represent lệnh giọng nói từ người dùng
 *
 * Liên quan đến:
 * - BP-06: Multilingual Interaction
 * - BP-07: AI Chatbot
 *
 * @author Airport Robot Team
 * @version 1.0.0
 */
public class VoiceCommand implements Serializable {

    private String commandId;
    private String text;
    private String language;
    private float confidence;
    private String intent; // navigate, flight_info, help, greeting, etc.
    private String[] entities;
    private long timestamp;
    private int wakeupAngle;

    // Constructor
    public VoiceCommand() {
    }

    public VoiceCommand(String text, String language, float confidence) {
        this.commandId = generateId();
        this.text = text;
        this.language = language;
        this.confidence = confidence;
        this.timestamp = System.currentTimeMillis();
    }

    private String generateId() {
        return "CMD_" + System.currentTimeMillis();
    }

    // Getters and Setters
    public String getCommandId() {
        return commandId;
    }

    public void setCommandId(String commandId) {
        this.commandId = commandId;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public String getLanguage() {
        return language;
    }

    public void setLanguage(String language) {
        this.language = language;
    }

    public float getConfidence() {
        return confidence;
    }

    public void setConfidence(float confidence) {
        this.confidence = confidence;
    }

    public String getIntent() {
        return intent;
    }

    public void setIntent(String intent) {
        this.intent = intent;
    }

    public String[] getEntities() {
        return entities;
    }

    public void setEntities(String[] entities) {
        this.entities = entities;
    }

    public long getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(long timestamp) {
        this.timestamp = timestamp;
    }

    public int getWakeupAngle() {
        return wakeupAngle;
    }

    public void setWakeupAngle(int wakeupAngle) {
        this.wakeupAngle = wakeupAngle;
    }

    @Override
    public String toString() {
        return "VoiceCommand{" +
                "text='" + text + '\'' +
                ", language='" + language + '\'' +
                ", intent='" + intent + '\'' +
                ", confidence=" + confidence +
                '}';
    }
}

