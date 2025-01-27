package in.chartr.datacollector.models;

import java.util.ArrayList;

public class StopRecord {
    private String stopName;
    private String stopid;
    private String gates;
    private String entryOrExit;
    private String transportMode;
    private String frequency;
    private String avgWaitTime;
    private String fares;
    private String sharedOptionAvailable;
    private String route;
    private String summerStartWeekdays;
    private String summerEndWeekdays;
    private String summerStartWeekends;
    private String summerEndWeekends;
    private String winterStartWeekdays;
    private String winterEndWeekdays;
    private String winterStartWeekends;
    private String winterEndWeekends;
    private String remark;
    private String perRideCapacity;
    private String avgRidesEachDay;
    private String lineColor;

    private ArrayList<LocationData> locations;
    private ArrayList<LocationData> stopsLocation;

    public StopRecord() {
    }

    public StopRecord(String stopId, String stopName, String lineColor, String gates, String entryOrExit, String transportMode,
                      String frequency, String avgWaitTime, String fares,
                      String sharedOptionAvailable, String route,
                      String summerStartWeekdays,
                      String summerEndWeekdays,
                      String summerStartWeekends,
                      String summerEndWeekends,
                      String winterStartWeekdays,
                      String winterEndWeekdays,
                      String winterStartWeekends,
                      String winterEndWeekends,
                      String remark, String perRideCapacity,
                      String avgRidesEachDay,
                      ArrayList<LocationData> locations,
                      ArrayList<LocationData> stopsLocation) {
        this.stopid= stopId;
        this.stopName = stopName;
        this.lineColor = lineColor;
        this.gates = gates;
        this.entryOrExit = entryOrExit;
        this.transportMode = transportMode;
        this.frequency = frequency;
        this.avgWaitTime = avgWaitTime;
        this.fares = fares;
        this.sharedOptionAvailable = sharedOptionAvailable;
        this.route = route;
        this.summerStartWeekdays = summerStartWeekdays;
        this.summerStartWeekends = summerStartWeekends;
        this.winterStartWeekdays = winterStartWeekdays;
        this.winterStartWeekends = winterStartWeekends;
        this.remark = remark;
        this.perRideCapacity = perRideCapacity;
        this.avgRidesEachDay = avgRidesEachDay;
        this.locations = locations;
        this.summerEndWeekdays = summerEndWeekdays;
        this.summerEndWeekends = summerEndWeekends;
        this.winterEndWeekdays = winterEndWeekdays;
        this.winterEndWeekends = winterEndWeekends;
        this.stopsLocation = stopsLocation;
    }

    public String getStopid() {
        return stopid;
    }

    public void setStopid(String stopid) {
        this.stopid = stopid;
    }

    public ArrayList<LocationData> getStopsLocation() {
        return stopsLocation;
    }

    public void setStopsLocation(ArrayList<LocationData> stopsLocation) {
        this.stopsLocation = stopsLocation;
    }

    public String getSummerEndWeekdays() {
        return summerEndWeekdays;
    }

    public void setSummerEndWeekdays(String summerEndWeekdays) {
        this.summerEndWeekdays = summerEndWeekdays;
    }

    public String getSummerEndWeekends() {
        return summerEndWeekends;
    }

    public void setSummerEndWeekends(String summerEndWeekends) {
        this.summerEndWeekends = summerEndWeekends;
    }

    public String getWinterEndWeekdays() {
        return winterEndWeekdays;
    }

    public void setWinterEndWeekdays(String winterEndWeekdays) {
        this.winterEndWeekdays = winterEndWeekdays;
    }

    public String getWinterEndWeekends() {
        return winterEndWeekends;
    }

    public void setWinterEndWeekends(String winterEndWeekends) {
        this.winterEndWeekends = winterEndWeekends;
    }

    public String getLineColor() {
        return lineColor;
    }

    public void setLineColor(String lineColor) {
        this.lineColor = lineColor;
    }

    public String getAvgRidesEachDay() {
        return avgRidesEachDay;
    }

    public void setAvgRidesEachDay(String avgRidesEachDay) {
        this.avgRidesEachDay = avgRidesEachDay;
    }

    public String getAvgWaitTime() {
        return avgWaitTime;
    }

    public void setAvgWaitTime(String avgWaitTime) {
        this.avgWaitTime = avgWaitTime;
    }

    public String getEntryOrExit() {
        return entryOrExit;
    }

    public void setEntryOrExit(String entryOrExit) {
        this.entryOrExit = entryOrExit;
    }

    public String getFares() {
        return fares;
    }

    public void setFares(String fares) {
        this.fares = fares;
    }

    public String getFrequency() {
        return frequency;
    }

    public void setFrequency(String frequency) {
        this.frequency = frequency;
    }

    public String getGates() {
        return gates;
    }

    public void setGates(String gates) {
        this.gates = gates;
    }

    public ArrayList<LocationData> getLocations() {
        return locations;
    }

    public void setLocations(ArrayList<LocationData> locations) {
        this.locations = locations;
    }

    public String getPerRideCapacity() {
        return perRideCapacity;
    }

    public void setPerRideCapacity(String perRideCapacity) {
        this.perRideCapacity = perRideCapacity;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    public String getRoute() {
        return route;
    }

    public void setRoute(String route) {
        this.route = route;
    }

    public String getSharedOptionAvailable() {
        return sharedOptionAvailable;
    }

    public void setSharedOptionAvailable(String sharedOptionAvailable) {
        this.sharedOptionAvailable = sharedOptionAvailable;
    }

    public String getStopName() {
        return stopName;
    }

    public void setStopName(String stopName) {
        this.stopName = stopName;
    }

    public String getSummerStartWeekdays() {
        return summerStartWeekdays;
    }

    public void setSummerStartWeekdays(String summerStartWeekdays) {
        this.summerStartWeekdays = summerStartWeekdays;
    }

    public String getSummerStartWeekends() {
        return summerStartWeekends;
    }

    public void setSummerStartWeekends(String summerStartWeekends) {
        this.summerStartWeekends = summerStartWeekends;
    }

    public String getTransportMode() {
        return transportMode;
    }

    public void setTransportMode(String transportMode) {
        this.transportMode = transportMode;
    }

    public String getWinterStartWeekdays() {
        return winterStartWeekdays;
    }

    public void setWinterStartWeekdays(String winterStartWeekdays) {
        this.winterStartWeekdays = winterStartWeekdays;
    }

    public String getWinterStartWeekends() {
        return winterStartWeekends;
    }

    public void setWinterStartWeekends(String winterStartWeekends) {
        this.winterStartWeekends = winterStartWeekends;
    }
}
