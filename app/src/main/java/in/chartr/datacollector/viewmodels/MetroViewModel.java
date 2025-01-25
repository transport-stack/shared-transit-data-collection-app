package in.chartr.datacollector.viewmodels;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModel;

import in.chartr.datacollector.models.MetroStationResponse;
import in.chartr.datacollector.networking.MetroRepository;

public class MetroViewModel extends ViewModel {
    private MetroRepository metroRepository;

    public LiveData<MetroStationResponse> getAllMetroStations() {
        metroRepository = MetroRepository.getInstance();
        return metroRepository.getAllMetroStops();
    }
}
