package com.bus.busservice.model;

public class BusStop {

    private String stopName;
    private int order;
    private String arrivalTime;
    private String departureTime;

    public BusStop() {}

    public BusStop(String stopName, int order, String arrivalTime, String departureTime) {
        this.stopName = stopName;
        this.order = order;
        this.arrivalTime = arrivalTime;
        this.departureTime = departureTime;
    }

    public String getStopName() {
        return stopName;
    }

    public void setStopName(String stopName) {
        this.stopName = stopName;
    }

    public int getOrder() {
        return order;
    }

    public void setOrder(int order) {
        this.order = order;
    }

    public String getArrivalTime() {
        return arrivalTime;
    }

    public void setArrivalTime(String arrivalTime) {
        this.arrivalTime = arrivalTime;
    }

    public String getDepartureTime() {
        return departureTime;
    }

    public void setDepartureTime(String departureTime) {
        this.departureTime = departureTime;
    }
}
