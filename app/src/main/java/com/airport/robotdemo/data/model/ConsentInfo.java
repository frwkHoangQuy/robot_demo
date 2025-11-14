package com.airport.robotdemo.data.model;

import java.io.Serializable;

/**
 * Consent Information Entity
 * Represent thông tin đồng ý của hành khách
 *
 * Liên quan đến:
 * - BP-02: Consent Revocation
 *
 * @author Airport Robot Team
 * @version 1.0.0
 */
public class ConsentInfo implements Serializable {

    private String consentId;
    private String passengerId;
    private boolean faceRecognitionConsent;
    private boolean dataStorageConsent;
    private boolean marketingConsent;
    private long consentTimestamp;
    private long revokedTimestamp;
    private boolean isRevoked;
    private String revokeReason;

    // Constructor
    public ConsentInfo() {
        this.isRevoked = false;
    }

    public ConsentInfo(String passengerId) {
        this.consentId = generateId();
        this.passengerId = passengerId;
        this.faceRecognitionConsent = false;
        this.dataStorageConsent = false;
        this.marketingConsent = false;
        this.isRevoked = false;
    }

    private String generateId() {
        return "CONSENT_" + System.currentTimeMillis();
    }

    // Getters and Setters
    public String getConsentId() {
        return consentId;
    }

    public void setConsentId(String consentId) {
        this.consentId = consentId;
    }

    public String getPassengerId() {
        return passengerId;
    }

    public void setPassengerId(String passengerId) {
        this.passengerId = passengerId;
    }

    public boolean isFaceRecognitionConsent() {
        return faceRecognitionConsent;
    }

    public void setFaceRecognitionConsent(boolean faceRecognitionConsent) {
        this.faceRecognitionConsent = faceRecognitionConsent;
    }

    public boolean isDataStorageConsent() {
        return dataStorageConsent;
    }

    public void setDataStorageConsent(boolean dataStorageConsent) {
        this.dataStorageConsent = dataStorageConsent;
    }

    public boolean isMarketingConsent() {
        return marketingConsent;
    }

    public void setMarketingConsent(boolean marketingConsent) {
        this.marketingConsent = marketingConsent;
    }

    public long getConsentTimestamp() {
        return consentTimestamp;
    }

    public void setConsentTimestamp(long consentTimestamp) {
        this.consentTimestamp = consentTimestamp;
    }

    public long getRevokedTimestamp() {
        return revokedTimestamp;
    }

    public void setRevokedTimestamp(long revokedTimestamp) {
        this.revokedTimestamp = revokedTimestamp;
    }

    public boolean isRevoked() {
        return isRevoked;
    }

    public void setRevoked(boolean revoked) {
        isRevoked = revoked;
    }

    public String getRevokeReason() {
        return revokeReason;
    }

    public void setRevokeReason(String revokeReason) {
        this.revokeReason = revokeReason;
    }

    /**
     * Revoke all consents
     *
     * @param reason Reason for revocation
     */
    public void revokeAll(String reason) {
        this.faceRecognitionConsent = false;
        this.dataStorageConsent = false;
        this.marketingConsent = false;
        this.isRevoked = true;
        this.revokedTimestamp = System.currentTimeMillis();
        this.revokeReason = reason;
    }

    @Override
    public String toString() {
        return "ConsentInfo{" +
                "passengerId='" + passengerId + '\'' +
                ", faceRecognition=" + faceRecognitionConsent +
                ", dataStorage=" + dataStorageConsent +
                ", marketing=" + marketingConsent +
                ", isRevoked=" + isRevoked +
                '}';
    }
}

