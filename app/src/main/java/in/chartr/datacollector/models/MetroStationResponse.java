package in.chartr.datacollector.models;

import com.google.gson.annotations.SerializedName;

import java.io.Serializable;
import java.util.ArrayList;

public class MetroStationResponse implements Serializable {
    @SerializedName("message")
    private String message;
    @SerializedName("description")
    private String description;
    @SerializedName("data")
    private ArrayList<MetroStation> data;

    private int statusCode;

    public int getStatusCode() {
        return statusCode;
    }

    public void setStatusCode(int statusCode) {
        this.statusCode = statusCode;
    }



    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public ArrayList<MetroStation> getData() {
        return data;
    }

    public void setData(ArrayList<MetroStation> data) {
        this.data = data;
    }
}