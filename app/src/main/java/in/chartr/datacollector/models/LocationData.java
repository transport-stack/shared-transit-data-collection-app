package in.chartr.datacollector.models;

import java.util.Date;

public class LocationData {
    private double latitude;
    private double longitude;
    private String name;    // user-provided name for this location
    private long timestamp; // or store as String if you prefer
    private String fare;
    private double accuracy;
    private String dateTime;

    public LocationData() {
    }

    public LocationData(double latitude, double longitude, String name, long timestamp, String fare, double accuracy) {
        this.latitude = latitude;
        this.longitude = longitude;
        this.name = name;
        this.timestamp = timestamp;
        this.fare = fare;
        this.accuracy = accuracy;
        this.dateTime = String.valueOf(new Date(timestamp));
    }

    public String getFare() {
        return fare;
    }

    public double getAccuracy() {
        return accuracy;
    }

    public void setAccuracy(double accuracy) {
        this.accuracy = accuracy;
    }

    public String getDateTime() {
        return dateTime;
    }

    public void setDateTime(String dateTime) {
        this.dateTime = dateTime;
    }

    public void setFare(String fare) {
        this.fare = fare;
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

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public long getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(long timestamp) {
        this.timestamp = timestamp;
    }
}
