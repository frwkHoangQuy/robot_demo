package com.airport.robotdemo.data.model;

import java.io.Serializable;

/**
 * Flight Entity
 * Represent thông tin chuyến bay
 *
 * Liên quan đến:
 * - BP-03: Smart Navigation
 * - BP-04: Personal Assistant
 *
 * @author Airport Robot Team
 * @version 1.0.0
 */
public class Flight implements Serializable {

    private String flightNumber;
    private String airline;
    private String destination;
    private String origin;
    private String departureTime;
    private String arrivalTime;
    private String gate;
    private String terminal;
    private String status; // On Time, Delayed, Boarding, Departed, Cancelled
    private int delayMinutes;
    private String boardingTime;

    // Constructor
    public Flight() {
    }

    public Flight(String flightNumber, String airline, String destination) {
        this.flightNumber = flightNumber;
        this.airline = airline;
        this.destination = destination;
        this.status = "On Time";
        this.delayMinutes = 0;
    }

    // Getters and Setters
    public String getFlightNumber() {
        return flightNumber;
    }

    public void setFlightNumber(String flightNumber) {
        this.flightNumber = flightNumber;
    }

    public String getAirline() {
        return airline;
    }

    public void setAirline(String airline) {
        this.airline = airline;
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public String getOrigin() {
        return origin;
    }

    public void setOrigin(String origin) {
        this.origin = origin;
    }

    public String getDepartureTime() {
        return departureTime;
    }

    public void setDepartureTime(String departureTime) {
        this.departureTime = departureTime;
    }

    public String getArrivalTime() {
        return arrivalTime;
    }

    public void setArrivalTime(String arrivalTime) {
        this.arrivalTime = arrivalTime;
    }

    public String getGate() {
        return gate;
    }

    public void setGate(String gate) {
        this.gate = gate;
    }

    public String getTerminal() {
        return terminal;
    }

    public void setTerminal(String terminal) {
        this.terminal = terminal;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public int getDelayMinutes() {
        return delayMinutes;
    }

    public void setDelayMinutes(int delayMinutes) {
        this.delayMinutes = delayMinutes;
    }

    public String getBoardingTime() {
        return boardingTime;
    }

    public void setBoardingTime(String boardingTime) {
        this.boardingTime = boardingTime;
    }

    @Override
    public String toString() {
        return "Flight{" +
                "flightNumber='" + flightNumber + '\'' +
                ", airline='" + airline + '\'' +
                ", destination='" + destination + '\'' +
                ", gate='" + gate + '\'' +
                ", status='" + status + '\'' +
                '}';
    }
}

