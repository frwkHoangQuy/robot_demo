package com.airport.robotdemo.data.model;

import java.io.Serializable;

/**
 * Passenger Entity
 * Represent thông tin hành khách
 *
 * Liên quan đến:
 * - BP-01: Face Recognition
 * - BP-04: Personal Assistant
 *
 * @author Airport Robot Team
 * @version 1.0.0
 */
public class Passenger implements Serializable {

    private String passengerId;
    private String name;
    private String faceId;
    private String email;
    private String phoneNumber;
    private String preferredLanguage;
    private String nationality;
    private boolean hasConsent;
    private long consentTimestamp;

    // Constructor
    public Passenger() {
    }

    public Passenger(String passengerId, String name, String faceId) {
        this.passengerId = passengerId;
        this.name = name;
        this.faceId = faceId;
        this.hasConsent = false;
        this.preferredLanguage = "en";
    }

    // Getters and Setters
    public String getPassengerId() {
        return passengerId;
    }

    public void setPassengerId(String passengerId) {
        this.passengerId = passengerId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getFaceId() {
        return faceId;
    }

    public void setFaceId(String faceId) {
        this.faceId = faceId;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getPreferredLanguage() {
        return preferredLanguage;
    }

    public void setPreferredLanguage(String preferredLanguage) {
        this.preferredLanguage = preferredLanguage;
    }

    public String getNationality() {
        return nationality;
    }

    public void setNationality(String nationality) {
        this.nationality = nationality;
    }

    public boolean isHasConsent() {
        return hasConsent;
    }

    public void setHasConsent(boolean hasConsent) {
        this.hasConsent = hasConsent;
    }

    public long getConsentTimestamp() {
        return consentTimestamp;
    }

    public void setConsentTimestamp(long consentTimestamp) {
        this.consentTimestamp = consentTimestamp;
    }

    @Override
    public String toString() {
        return "Passenger{" +
                "passengerId='" + passengerId + '\'' +
                ", name='" + name + '\'' +
                ", faceId='" + faceId + '\'' +
                ", preferredLanguage='" + preferredLanguage + '\'' +
                ", hasConsent=" + hasConsent +
                '}';
    }
}
