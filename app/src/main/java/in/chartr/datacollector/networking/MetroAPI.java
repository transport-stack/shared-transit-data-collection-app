package in.chartr.datacollector.networking;

import in.chartr.datacollector.models.MetroStationResponse;
import retrofit2.Call;
import retrofit2.http.GET;

public interface MetroAPI {
    @GET("api/v1/dmrc/metro-stations/")
    Call<MetroStationResponse> getAllMetroStations();

}
