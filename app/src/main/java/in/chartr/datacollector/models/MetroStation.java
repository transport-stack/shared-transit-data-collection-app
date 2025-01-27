package in.chartr.datacollector.models;

import com.google.gson.annotations.SerializedName;

import java.io.Serializable;

public class MetroStation implements Serializable {
    @SerializedName("station_id")
    private int station_id;
    @SerializedName("active")
    private boolean active;
    @SerializedName("created_at")
    private String created_at;
    @SerializedName("updated_at")
    private String updated_at;
    @SerializedName("name")
    private String name;
    @SerializedName("location")
    private String location;
    @SerializedName("lat")
    private double lat;
    @SerializedName("lon")
    private double lon;
    @SerializedName("gtfs_stop_id")
    private String gtfs_stop_id;

    @Override
    public String toString() {
        return name;
    }

    public String getGtfs_stop_id() {
        return gtfs_stop_id;
    }

    public void setGtfs_stop_id(String gtfs_stop_id) {
        this.gtfs_stop_id = gtfs_stop_id;
    }

    public int getStation_id() {
        return station_id;
    }

    public void setStation_id(int station_id) {
        this.station_id = station_id;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public String getCreated_at() {
        return created_at;
    }

    public void setCreated_at(String created_at) {
        this.created_at = created_at;
    }

    public String getUpdated_at() {
        return updated_at;
    }

    public void setUpdated_at(String updated_at) {
        this.updated_at = updated_at;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public double getLat() {
        return lat;
    }

    public void setLat(double lat) {
        this.lat = lat;
    }

    public double getLon() {
        return lon;
    }

    public void setLon(double lon) {
        this.lon = lon;
    }
}
