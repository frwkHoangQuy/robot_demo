package com.airport.robotdemo.data.model;

import java.io.Serializable;

/**
 * Location Entity
 * Represent địa điểm trong sân bay
 *
 * Liên quan đến:
 * - BP-03: Smart Navigation
 * - BP-05: Promotions at Airport
 *
 * @author Airport Robot Team
 * @version 1.0.0
 */
public class Location implements Serializable {

    private String locationId;
    private String name;
    private String type; // Gate, Restaurant, Shop, Toilet, Info, Security, etc.
    private String terminal;
    private String floor;
    private double latitude;
    private double longitude;
    private String description;
    private String imageUrl;
    private boolean isOpen;

    // Constructor
    public Location() {
    }

    public Location(String locationId, String name, String type) {
        this.locationId = locationId;
        this.name = name;
        this.type = type;
        this.isOpen = true;
    }

    // Getters and Setters
    public String getLocationId() {
        return locationId;
    }

    public void setLocationId(String locationId) {
        this.locationId = locationId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getTerminal() {
        return terminal;
    }

    public void setTerminal(String terminal) {
        this.terminal = terminal;
    }

    public String getFloor() {
        return floor;
    }

    public void setFloor(String floor) {
        this.floor = floor;
    }

    public double getLatitude() {
        return latitude;
    }

    public void setLatitude(double latitude) {
        this.latitude = latitude;
    }

    public double getLongitude() {
        return longitude;
    }

    public void setLongitude(double longitude) {
        this.longitude = longitude;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public boolean isOpen() {
        return isOpen;
    }

    public void setOpen(boolean open) {
        isOpen = open;
    }

    @Override
    public String toString() {
        return "Location{" +
                "locationId='" + locationId + '\'' +
                ", name='" + name + '\'' +
                ", type='" + type + '\'' +
                ", terminal='" + terminal + '\'' +
                '}';
    }
}

