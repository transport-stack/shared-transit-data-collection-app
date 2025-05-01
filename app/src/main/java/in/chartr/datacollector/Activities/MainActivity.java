package in.chartr.datacollector.Activities;

import android.Manifest;
import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.app.TimePickerDialog;
import android.content.pm.PackageManager;
import android.location.Location;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.InputType;
import android.text.TextPaint;
import android.util.Log;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.TimePicker;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;

import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationCallback;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationResult;
import com.google.android.gms.location.LocationServices;
import com.google.android.material.textfield.TextInputEditText;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;

import in.chartr.datacollector.R;
import in.chartr.datacollector.models.LocationData;
import in.chartr.datacollector.models.MetroStation;
import in.chartr.datacollector.models.StopRecord;
import in.chartr.datacollector.viewmodels.MetroViewModel;

public class MainActivity extends AppCompatActivity {

    private static final int LOCATION_PERMISSION_REQUEST = 100;

    private AutoCompleteTextView spinnerStopName;
    private Spinner editEntryExit, editSharedOption, spinnerLineColor, editTransportMode;

    // Replaced EditText with TextInputEditText
    private TextInputEditText editGates, editFrequency, editAvgWaitTime,
            editFares, editRoute, editSummerStartWeekdays, editSummerEndWeekdays,
            editSummerStartWeekends, editSummerEndWeekends, editWinterStartWeekdays, editWinterEndWeekdays,
            editWinterStartWeekends, editWinterEndWeekends, editRemark,
            editPerRideCapacity, editAvgRidesEachMode;

    private TextView textLocations, textWaypointCount;
    private MetroViewModel metroViewModel;
    private Button buttonAddLocation, buttonSubmit, buttonFetchLocation;

    private ArrayList<LocationData> locationList = new ArrayList<>();
    private ArrayList<LocationData> stopList = new ArrayList<>();

    private DatabaseReference databaseReference;
    private FusedLocationProviderClient fusedLocationClient;

    // We always fetch location every 5s, but only store if isStoringLocation is true.
    private boolean isStoringLocation = false;
    private List<MetroStation> stationList = new ArrayList<>();
    private MetroStation selectedStation;
    private ProgressDialog progressDialog;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Firebase reference
        databaseReference = FirebaseDatabase
                .getInstance("https://data-collector-e864a-default-rtdb.asia-southeast1.firebasedatabase.app")
                .getReference("StopRecords");

        fusedLocationClient = LocationServices.getFusedLocationProviderClient(this);

        initViews();
        initialiseViewModel();

        checkLocationPermission();

        // Setup everything else
        fetchMetroStops();
        setUpSpinners();
        setupListeners();

        // 2. Setup time pickers on relevant fields
        setupTimePickers();
    }

    /**
     * Checks if FINE_LOCATION permission is granted; if not, requests it.
     */
    private void checkLocationPermission() {
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION)
                != PackageManager.PERMISSION_GRANTED) {
            // Request the permission
            ActivityCompat.requestPermissions(this,
                    new String[]{Manifest.permission.ACCESS_FINE_LOCATION},
                    LOCATION_PERMISSION_REQUEST);
        } else {
            // Permission is already granted -> start the 5s loop
            startLocationFetchingLoop();
        }
    }

    /**
     * Starts a handler that calls fetchCurrentLocation() every 5 seconds.
     * Called once we have location permission.
     */
    private void startLocationFetchingLoop() {
//        handler = new Handler(Looper.getMainLooper());
//        fetchLocationRunnable = () -> {
//            fetchCurrentLocation();
//            // schedule next
//            handler.postDelayed(fetchLocationRunnable, 5000);
//        };
//        // Start it immediately
//        handler.post(fetchLocationRunnable);

        fetchCurrentLocation();
    }

    private void initViews() {
        spinnerStopName = findViewById(R.id.spinner_stop_name);
        spinnerLineColor = findViewById(R.id.spinner_line_color);

        editGates = findViewById(R.id.edit_gates);
        editEntryExit = findViewById(R.id.edit_entry_exit);
        editTransportMode = findViewById(R.id.edit_transport_mode);
        editFrequency = findViewById(R.id.edit_frequency);
        editAvgWaitTime = findViewById(R.id.edit_avg_wait_time);
        editFares = findViewById(R.id.edit_fares);
        editSharedOption = findViewById(R.id.edit_shared_option);
        editRoute = findViewById(R.id.edit_route);

        // Summer
        editSummerStartWeekdays = findViewById(R.id.edit_summer_start_weekdays);
        editSummerEndWeekdays   = findViewById(R.id.edit_summer_end_weekdays);

        editSummerStartWeekends = findViewById(R.id.edit_summer_Start_weekends);
        editSummerEndWeekends   = findViewById(R.id.edit_summer_end_weekends);

        // Winter
        editWinterStartWeekdays = findViewById(R.id.edit_winter_start_weekdays);
        editWinterEndWeekdays   = findViewById(R.id.edit_winter_end_weekdays);

        editWinterStartWeekends = findViewById(R.id.edit_winter_start_weekends);
        editWinterEndWeekends   = findViewById(R.id.edit_winter_end_weekends);

        // Others
        editRemark = findViewById(R.id.edit_remark);
        editPerRideCapacity = findViewById(R.id.edit_per_ride_capacity);
        editAvgRidesEachMode = findViewById(R.id.edit_avg_rides);

        textLocations = findViewById(R.id.text_locations);
        textWaypointCount = findViewById(R.id.text_waypoint_count);

        buttonAddLocation = findViewById(R.id.button_add_location);
        buttonSubmit = findViewById(R.id.button_submit);
        buttonFetchLocation = findViewById(R.id.button_fetch_location);
    }

    private void initialiseViewModel() {
        metroViewModel = new MetroViewModel();
    }

    private void fetchMetroStops() {
        metroViewModel.getAllMetroStations().observe(this, metroStationResponse -> {
            if (metroStationResponse != null) {
                if (metroStationResponse.getMessage().equalsIgnoreCase("success")) {
                    stationList = metroStationResponse.getData();
                    if (stationList != null && !stationList.isEmpty()) {
                        List<String> stationNames = new ArrayList<>();
                        for (MetroStation station : stationList) {
                            stationNames.add(station.getName());
                        }
                        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                                MainActivity.this,
                                android.R.layout.simple_dropdown_item_1line,
                                stationNames
                        );
                        spinnerStopName.setAdapter(adapter);
                        setUpAutoComplete();
                    } else {
                        Toast.makeText(MainActivity.this, "No stations found", Toast.LENGTH_SHORT).show();
                    }
                } else {
                    Toast.makeText(MainActivity.this,
                            "API returned: " + metroStationResponse.getMessage(),
                            Toast.LENGTH_SHORT).show();
                }
            } else {
                Toast.makeText(MainActivity.this, "Failed to fetch Metro", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void setUpAutoComplete() {
        // Ensure the threshold is set to start showing suggestions
        spinnerStopName.setThreshold(1);

        // Set an adapter with MetroStation objects
        ArrayAdapter<MetroStation> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_dropdown_item_1line,
                stationList
        );
        spinnerStopName.setAdapter(adapter);

        // Clear the text and selection on click
        spinnerStopName.setOnClickListener(v -> {
            selectedStation = null;
            spinnerStopName.setText("");
        });

        // Handle item selection
        spinnerStopName.setOnItemClickListener((parent, view, position, id) -> {
            // Safely cast the selected item to MetroStation
            Object item = parent.getItemAtPosition(position);
            if (item instanceof MetroStation) {
                selectedStation = (MetroStation) item;
            } else {
                selectedStation = null;
            }
        });
    }


    private void setupListeners() {
        buttonAddLocation.setOnClickListener(v -> showLocationNameDialog());
        buttonSubmit.setOnClickListener(v -> submitForm());

        // Pressing this button toggles whether we store to array or not
        buttonFetchLocation.setOnClickListener(v -> toggleStoring());
    }

    // Sets up spinners
    private void setUpSpinners(){
        setUpGateStatusSpinner();
        setUpLineColorSpinner();
        setUpTransportMode();
        setUpSharingAvailability();
    }

    private void setUpTransportMode(){
        List<String> transportMode = Arrays.asList("Cycle Rickshaw", "e-Rickshaw", "Private e-Rickshaw", "Gramin-Seva", "Shared Auto", "Auto");
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, transportMode);
        editTransportMode.setAdapter(adapter);
    }

    private void setUpSharingAvailability(){
        List<String> sharingList = Arrays.asList("Private & Sharing","Only Sharing","Only Private");
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, sharingList);
        editSharedOption.setAdapter(adapter);
    }

    private void setUpLineColorSpinner(){
        List<String> lineColorsList = Arrays.asList("Red Line", "Yellow Line", "Blue Line", "Green Line", "Violet", "Pink Line", "Magenta Line", "Grey Line");
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, lineColorsList);
        spinnerLineColor.setAdapter(adapter);
    }

    private void setUpGateStatusSpinner(){
        List<String> possibleGateStatus = Arrays.asList("Entry and Exit", "Entry Only", "Exit Only");
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, possibleGateStatus);
        editEntryExit.setAdapter(adapter);
    }

    private void setupTimePickers() {
        // Summer Start Weekdays
        editSummerStartWeekdays.setFocusable(false); // so we rely on click listener
        editSummerStartWeekdays.setOnClickListener(v -> showTimePickerDialog(editSummerStartWeekdays));

        // Summer End Weekdays
        editSummerEndWeekdays.setFocusable(false);
        editSummerEndWeekdays.setOnClickListener(v -> showTimePickerDialog(editSummerEndWeekdays));

        // Summer Start Weekends
        editSummerStartWeekends.setFocusable(false);
        editSummerStartWeekends.setOnClickListener(v -> showTimePickerDialog(editSummerStartWeekends));

        // Summer End Weekends
        editSummerEndWeekends.setFocusable(false);
        editSummerEndWeekends.setOnClickListener(v -> showTimePickerDialog(editSummerEndWeekends));

        // Winter Start Weekdays
        editWinterStartWeekdays.setFocusable(false);
        editWinterStartWeekdays.setOnClickListener(v -> showTimePickerDialog(editWinterStartWeekdays));

        // Winter End Weekdays
        editWinterEndWeekdays.setFocusable(false);
        editWinterEndWeekdays.setOnClickListener(v -> showTimePickerDialog(editWinterEndWeekdays));

        // Winter Start Weekends
        editWinterStartWeekends.setFocusable(false);
        editWinterStartWeekends.setOnClickListener(v -> showTimePickerDialog(editWinterStartWeekends));

        // Winter End Weekends
        editWinterEndWeekends.setFocusable(false);
        editWinterEndWeekends.setOnClickListener(v -> showTimePickerDialog(editWinterEndWeekends));
    }


    private void showTimePickerDialog(TextInputEditText targetEditText) {
        Calendar c = Calendar.getInstance();
        int hour = c.get(Calendar.HOUR_OF_DAY);
        int minute = c.get(Calendar.MINUTE);

        TimePickerDialog timePickerDialog = new TimePickerDialog(
                this,
                (TimePicker view, int hourOfDay, int minuteOfHour) -> {
                    String timeFormatted = String.format(Locale.getDefault(), "%02d:%02d", hourOfDay, minuteOfHour);
                    targetEditText.setText(timeFormatted);
                },
                hour,
                minute,
                true // true for 24-hour mode, false for 12-hour
        );
        timePickerDialog.show();
    }

    private void showLocationNameDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Enter Details");

        // Create a container layout
        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(50, 40, 50, 10);

        final EditText stopName = new EditText(this);
        final EditText fare = new EditText(this);

        stopName.setHint("Stop name");
        fare.setHint("Fare in ₹");
        fare.setInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL);

        layout.addView(stopName);
        layout.addView(fare);

        builder.setView(layout);

        builder.setPositiveButton("OK", (dialog, which) -> {
            String locationName = stopName.getText().toString().trim();
            String fareText = fare.getText().toString().trim();
            captureCurrentLocation(locationName, fareText);
        });
        builder.setNegativeButton("Cancel", (dialog, which) -> dialog.cancel());

        builder.show();
    }

    /**
     * Manual location with user-provided name/fare
     */
    private void captureCurrentLocation(String locationName, String fare) {
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION)
                != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this,
                    new String[]{Manifest.permission.ACCESS_FINE_LOCATION}, LOCATION_PERMISSION_REQUEST);
            return;
        }

        fusedLocationClient.getLastLocation()
                .addOnSuccessListener(this, location -> {
                    if (location != null) {
                        double lat = location.getLatitude();
                        double lng = location.getLongitude();
                        double accuracy = location.getAccuracy();
                        long timestamp = System.currentTimeMillis();

                        LocationData locData = new LocationData(lat, lng, locationName, timestamp, fare, accuracy);
                        stopList.add(locData);
                        updateLocationTextView();
                    } else {
                        Toast.makeText(this, "Unable to get current location", Toast.LENGTH_SHORT).show();
                    }
                });
    }

    /**
     * Called every 5s by the fetchLocationRunnable.
     * We only store if isStoringLocation == true.
     */

    private void fetchCurrentLocation() {
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION)
                != PackageManager.PERMISSION_GRANTED) {
            // Request permission if not granted
            ActivityCompat.requestPermissions(this,
                    new String[]{Manifest.permission.ACCESS_FINE_LOCATION}, 100);
            return;
        }

        // Create a high-accuracy request that tries for one fresh fix
        LocationRequest locationRequest = LocationRequest.create()
                .setPriority(LocationRequest.PRIORITY_HIGH_ACCURACY)
                .setInterval(5000)        // how often to check
                .setFastestInterval(2000); // Only want 1 fresh location

        LocationCallback locationCallback = new LocationCallback() {
            @Override
            public void onLocationResult(@NonNull LocationResult locationResult) {
                super.onLocationResult(locationResult);
//                fusedLocationClient.removeLocationUpdates(this);
                if (!locationResult.getLocations().isEmpty()){
                    buttonFetchLocation.setTextColor(getColor(R.color.green));
                }else {
                    buttonFetchLocation.setTextColor(getColor(R.color.white));
                }

                if (!locationResult.getLocations().isEmpty() && isStoringLocation) {
                    Location location = locationResult.getLastLocation();
                    if (location != null) {
                        double lat = location.getLatitude();
                        double lng = location.getLongitude();
                        double accuracy = location.getAccuracy();
                        long timestamp = System.currentTimeMillis();
                        LocationData locData = new LocationData(lat, lng, "AutoLocation", timestamp, null, accuracy);
                        locationList.add(locData);
                        updateLocationTextView();
                    }
                }
            }
        };

        // Finally, request location updates
        fusedLocationClient.requestLocationUpdates(locationRequest, locationCallback, Looper.getMainLooper());
    }


    private void updateLocationTextView() {
        StringBuilder sb = new StringBuilder();
        for (LocationData ld : stopList) {
            sb.append(ld.getName()).append(", ₹")
                    .append(ld.getFare())
                    .append(" [")
                    .append(ld.getLatitude()).append(", ")
                    .append(ld.getLongitude())
                    .append("]\n");
        }
        textLocations.setText(sb.toString());

        textWaypointCount.setText("Waypoint count: " + locationList.size());
    }

    private void submitForm() {
        progressDialog = new ProgressDialog(this);
        progressDialog.setMessage("Submitting...");
        progressDialog.show();

        String stopName, stopId;
        try {
            if (selectedStation != null && selectedStation.getName() != null && !selectedStation.getName().isEmpty()) {
                stopName = selectedStation.getName();
                stopId = String.valueOf(selectedStation.getStation_id());
            }
            else {
                stopName = spinnerStopName.getText().toString().trim();
                stopId = "";
            }
        }catch (Exception e){
            stopName = spinnerStopName.getText().toString().trim();
            stopId = "";
        }

        String gates = editGates.getText().toString().trim();
        String lineColor = spinnerLineColor.getSelectedItem().toString();
        String entryOrExitVal = editEntryExit.getSelectedItem().toString().trim();
        String transportModeVal = editTransportMode.getSelectedItem().toString().trim();
        String frequency = editFrequency.getText().toString().trim();
        String avgWaitTime = editAvgWaitTime.getText().toString().trim();
        String faresVal = editFares.getText().toString().trim();
        String sharedOptionAvailable = editSharedOption.getSelectedItem().toString().trim();
        String route = editRoute.getText().toString().trim();

        // Gather the times from our fields
        String summerStartWkd = editSummerStartWeekdays.getText().toString().trim();
        String summerEndWkd = editSummerEndWeekdays.getText().toString().trim();

        String summerStartWke = editSummerStartWeekends.getText().toString().trim();
        String summerEndWke = editSummerEndWeekends.getText().toString().trim();

        String winterStartWkd = editWinterStartWeekdays.getText().toString().trim();
        String winterEndWkd = editWinterEndWeekdays.getText().toString().trim();

        String winterStartWke = editWinterStartWeekends.getText().toString().trim();
        String winterEndWke = editWinterEndWeekends.getText().toString().trim();

        String remark = editRemark.getText().toString().trim();
        String capacity = editPerRideCapacity.getText().toString().trim();
        String avgRides = editAvgRidesEachMode.getText().toString().trim();

        StopRecord record = new StopRecord(stopId,
                stopName, lineColor, gates, entryOrExitVal, transportModeVal,
                frequency, avgWaitTime, faresVal, sharedOptionAvailable,
                route, summerStartWkd, summerEndWkd, summerStartWke,
                summerEndWke, winterStartWkd, winterEndWkd, winterStartWke, winterEndWke,
                remark, capacity, avgRides,
                locationList,
                stopList
        );

        String key = databaseReference.push().getKey();
        if (key != null) {
            databaseReference.child(key).setValue(record)
                    .addOnCompleteListener(task -> {
                        dismissDialog();
                        if (task.isSuccessful()) {
                            Toast.makeText(MainActivity.this,
                                    "Data submitted successfully",
                                    Toast.LENGTH_SHORT).show();
                            finish();
                        } else {
                            Toast.makeText(MainActivity.this,
                                    "Failed to submit data",
                                    Toast.LENGTH_SHORT).show();
                        }
                    })
                    .addOnFailureListener(e -> {
                        dismissDialog();
                        Toast.makeText(MainActivity.this, "Unable to Submit, please try again", Toast.LENGTH_SHORT).show();
                        Toast.makeText(MainActivity.this, e.toString(), Toast.LENGTH_LONG).show();
                    });
        } else {
            dismissDialog();
            Toast.makeText(this, "Key is null", Toast.LENGTH_SHORT).show();
        }
    }

    private void dismissDialog(){
        if (progressDialog != null)
            progressDialog.dismiss();
    }

    /**
     * Toggling the storing of waypoints in the array.
     * The 5s fetch cycle is always running once we have permission,
     * but we only store if isStoringLocation == true.
     */
    private void toggleStoring() {
        if (!isStoringLocation) {
            // Start storing
            isStoringLocation = true;
            buttonFetchLocation.setText("Stop Storing Location");
        } else {
            // Stop storing
            isStoringLocation = false;
            buttonFetchLocation.setText("Start Storing Location");
        }
    }

    // Handle permission result
    @Override
    public void onRequestPermissionsResult(int requestCode,
                                           @NonNull String[] permissions,
                                           @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == LOCATION_PERMISSION_REQUEST) {
            if (grantResults.length > 0
                    && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                // Now we can safely start the location fetch loop
                startLocationFetchingLoop();
            } else {
                Toast.makeText(this,
                        "Location permission denied", Toast.LENGTH_SHORT).show();
            }
        }
    }
}
