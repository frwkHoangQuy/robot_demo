package com.airport.robotdemo.data.model;

import java.io.Serializable;

/**
 * Face Information Entity
 * Represent thông tin nhận diện khuôn mặt
 *
 * Liên quan đến:
 * - BP-01: Face Recognition
 *
 * @author Airport Robot Team
 * @version 1.0.0
 */
public class FaceInfo implements Serializable {

    private String faceId;
    private String passengerId;
    private float confidence;
    private String imagePath;
    private long detectedTimestamp;
    private int age;
    private String gender;
    private boolean isRecognized;

    // Constructor
    public FaceInfo() {
    }

    public FaceInfo(String faceId, float confidence) {
        this.faceId = faceId;
        this.confidence = confidence;
        this.detectedTimestamp = System.currentTimeMillis();
        this.isRecognized = false;
    }

    // Getters and Setters
    public String getFaceId() {
        return faceId;
    }

    public void setFaceId(String faceId) {
        this.faceId = faceId;
    }

    public String getPassengerId() {
        return passengerId;
    }

    public void setPassengerId(String passengerId) {
        this.passengerId = passengerId;
    }

    public float getConfidence() {
        return confidence;
    }

    public void setConfidence(float confidence) {
        this.confidence = confidence;
    }

    public String getImagePath() {
        return imagePath;
    }

    public void setImagePath(String imagePath) {
        this.imagePath = imagePath;
    }

    public long getDetectedTimestamp() {
        return detectedTimestamp;
    }

    public void setDetectedTimestamp(long detectedTimestamp) {
        this.detectedTimestamp = detectedTimestamp;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public boolean isRecognized() {
        return isRecognized;
    }

    public void setRecognized(boolean recognized) {
        isRecognized = recognized;
    }

    @Override
    public String toString() {
        return "FaceInfo{" +
                "faceId='" + faceId + '\'' +
                ", confidence=" + confidence +
                ", isRecognized=" + isRecognized +
                '}';
    }
}

