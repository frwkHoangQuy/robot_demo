package com.airport.robotdemo.data.model;

import java.io.Serializable;

/**
 * Navigation Point Entity
 * Represent điểm điều hướng của robot
 *
 * Liên quan đến:
 * - BP-03: Smart Navigation
 *
 * @author Airport Robot Team
 * @version 1.0.0
 */
public class NavigationPoint implements Serializable {

    private String pointId;
    private String name;
    private double x;
    private double y;
    private double theta; // Orientation angle
    private String mapId;
    private String type; // waypoint, destination, charging_station
    private boolean isReachable;

    // Constructor
    public NavigationPoint() {
    }

    public NavigationPoint(String pointId, String name, double x, double y) {
        this.pointId = pointId;
        this.name = name;
        this.x = x;
        this.y = y;
        this.theta = 0.0;
        this.type = "destination";
        this.isReachable = true;
    }

    // Getters and Setters
    public String getPointId() {
        return pointId;
    }

    public void setPointId(String pointId) {
        this.pointId = pointId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getX() {
        return x;
    }

    public void setX(double x) {
        this.x = x;
    }

    public double getY() {
        return y;
    }

    public void setY(double y) {
        this.y = y;
    }

    public double getTheta() {
        return theta;
    }

    public void setTheta(double theta) {
        this.theta = theta;
    }

    public String getMapId() {
        return mapId;
    }

    public void setMapId(String mapId) {
        this.mapId = mapId;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public boolean isReachable() {
        return isReachable;
    }

    public void setReachable(boolean reachable) {
        isReachable = reachable;
    }

    @Override
    public String toString() {
        return "NavigationPoint{" +
                "pointId='" + pointId + '\'' +
                ", name='" + name + '\'' +
                ", x=" + x +
                ", y=" + y +
                '}';
    }
}

