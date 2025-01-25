package in.chartr.datacollector.networking;

import androidx.lifecycle.MutableLiveData;

import org.json.JSONObject;

import in.chartr.datacollector.models.MetroStationResponse;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MetroRepository {
    private static MetroRepository metroRepository;
    public static MetroRepository getInstance() {
        if (metroRepository == null) {
            metroRepository = new MetroRepository();
        }
        return metroRepository;
    }

    private final MetroAPI metroAPI;

    private MetroRepository() {
        metroAPI = ApiClient.createServiceMetro(MetroAPI.class);
    }

    public MutableLiveData<MetroStationResponse> getAllMetroStops() {
        final MutableLiveData<MetroStationResponse> data = new MutableLiveData<>();
        metroAPI.getAllMetroStations().enqueue(new Callback<MetroStationResponse>() {
            @Override
            public void onResponse(Call<MetroStationResponse> call, Response<MetroStationResponse> response) {
                if (response.isSuccessful()) {
                    MetroStationResponse responseBody = response.body();
                    if (responseBody != null) {
                        responseBody.setStatusCode(response.code()); //
                        data.setValue(responseBody);
                    } else {
                        data.setValue(null);
                    }
                } else {
                    try {
                        JSONObject jObjError = new JSONObject(response.errorBody().string());
                        MetroStationResponse errorResponse = new MetroStationResponse();
                        errorResponse.setDescription(jObjError.getString("description"));
                        errorResponse.setMessage(jObjError.getString("message"));
                        errorResponse.setStatusCode(response.code());
                        data.setValue(errorResponse);
                    } catch (Exception e) {
                        data.setValue(null);
                    }
                }
            }

            @Override
            public void onFailure(Call<MetroStationResponse> call, Throwable t) {
                data.setValue(null);
            }
        });
        return data;
    }
}
