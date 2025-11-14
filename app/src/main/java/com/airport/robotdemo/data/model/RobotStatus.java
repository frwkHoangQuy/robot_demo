package com.airport.robotdemo.data.model;

import java.io.Serializable;

/**
 * Robot Status Entity
 * Represent trạng thái hiện tại của robot
 *
 * @author Airport Robot Team
 * @version 1.0.0
 */
public class RobotStatus implements Serializable {

    private String robotId;
    private String state; // idle, moving, navigating, charging, error
    private int batteryLevel; // 0-100
    private boolean isCharging;
    private double currentX;
    private double currentY;
    private double currentTheta;
    private String currentMapId;
    private boolean isObstacleDetected;
    private String errorMessage;
    private long lastUpdateTimestamp;

    // Constructor
    public RobotStatus() {
        this.state = "idle";
        this.batteryLevel = 100;
        this.isCharging = false;
        this.isObstacleDetected = false;
        this.lastUpdateTimestamp = System.currentTimeMillis();
    }

    // Getters and Setters
    public String getRobotId() {
        return robotId;
    }

    public void setRobotId(String robotId) {
        this.robotId = robotId;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public int getBatteryLevel() {
        return batteryLevel;
    }

    public void setBatteryLevel(int batteryLevel) {
        this.batteryLevel = batteryLevel;
    }

    public boolean isCharging() {
        return isCharging;
    }

    public void setCharging(boolean charging) {
        isCharging = charging;
    }

    public double getCurrentX() {
        return currentX;
    }

    public void setCurrentX(double currentX) {
        this.currentX = currentX;
    }

    public double getCurrentY() {
        return currentY;
    }

    public void setCurrentY(double currentY) {
        this.currentY = currentY;
    }

    public double getCurrentTheta() {
        return currentTheta;
    }

    public void setCurrentTheta(double currentTheta) {
        this.currentTheta = currentTheta;
    }

    public String getCurrentMapId() {
        return currentMapId;
    }

    public void setCurrentMapId(String currentMapId) {
        this.currentMapId = currentMapId;
    }

    public boolean isObstacleDetected() {
        return isObstacleDetected;
    }

    public void setObstacleDetected(boolean obstacleDetected) {
        isObstacleDetected = obstacleDetected;
    }

    public String getErrorMessage() {
        return errorMessage;
    }

    public void setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
    }

    public long getLastUpdateTimestamp() {
        return lastUpdateTimestamp;
    }

    public void setLastUpdateTimestamp(long lastUpdateTimestamp) {
        this.lastUpdateTimestamp = lastUpdateTimestamp;
    }

    @Override
    public String toString() {
        return "RobotStatus{" +
                "state='" + state + '\'' +
                ", batteryLevel=" + batteryLevel +
                ", isCharging=" + isCharging +
                ", position=(" + currentX + ", " + currentY + ")" +
                '}';
    }
}

