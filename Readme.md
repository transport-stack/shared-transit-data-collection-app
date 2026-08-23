# Shared Transit Data Collection App

Android app for transportation agencies and field surveyors to **collect stop locations**, **log trip data**, and **capture GPS coordinates** in real time. Data can feed systems such as **GTFS** (General Transit Feed Specification).

## Features

- Real-time GPS tracking (latitude, longitude, timestamps via Fused Location Provider)
- Stop collection while on a route/trip
- Route and trip notes (mode, fares, frequencies, remarks)
- Cloud sync to **Firebase Realtime Database**
- Metro station list from the Delhi Transport metro API (for stop selection)

## Tech stack

| Layer | Choice |
|-------|--------|
| Language | Java |
| Min SDK | **24** (Android 7.0) |
| Compile / target SDK | **34** |
| JDK (Gradle / AGP runtime) | **17** (required by AGP 8.7.1 + Gradle 8.9) |
| Java language level | **11** (`compileOptions` / source & target compatibility in `app/build.gradle`) |
| Build | Gradle **8.9** (`gradle/wrapper/gradle-wrapper.properties`) |
| UI | AndroidX AppCompat, Material, ConstraintLayout |
| Location | Google Play services location |
| Networking | Retrofit + Gson |
| Backend | Firebase Realtime Database + Crashlytics |

## Prerequisites

- [Android Studio](https://developer.android.com/studio) **Ladybug 2024.2.1 or newer** (AGP 8.7.x; Hedgehog only goes through AGP 8.2)
- Android SDK Platform **34** and build-tools installed via SDK Manager
- **JDK 17** to *run* Gradle / AGP 8.7.1 (Android Studio's bundled JBR is fine). App `compileOptions` remain **Java 11**.
- A device or emulator with **Google Play** (location + Firebase)
- Network access for metro station fetch and Firebase sync

## Clone and open

```bash
git clone https://github.com/transport-stack/shared-transit-data-collection-app.git
cd shared-transit-data-collection-app
```

Open the directory in Android Studio (**File â†’ Open**) and let Gradle sync.

## Firebase / Google services config

The app expects a Firebase Android app for package `in.chartr.datacollector`.

1. Create (or reuse) a Firebase project and add an Android app with that package name.
2. Download `google-services.json` and place it at:

   ```text
   app/google-services.json
   ```

3. Enable **Realtime Database** (and Crashlytics if you use crash reporting).

**Do not commit `app/google-services.json`.** It is gitignored. Keep a redacted template only â€” never commit live API keys in new files. Example skeleton:

```json
{
  "project_info": {
    "project_number": "YOUR_PROJECT_NUMBER",
    "project_id": "YOUR_PROJECT_ID",
    "storage_bucket": "YOUR_PROJECT_ID.appspot.com"
  },
  "client": [
    {
      "client_info": {
        "mobilesdk_app_id": "1:YOUR_PROJECT_NUMBER:android:YOUR_APP_ID",
        "android_client_info": {
          "package_name": "in.chartr.datacollector"
        }
      },
      "api_key": [
        { "current_key": "YOUR_ANDROID_API_KEY" }
      ]
    }
  ],
  "configuration_version": "1"
}
```

Debug builds use the default Android debug keystore â€” no extra files required. This repository does **not** define a release `signingConfig` in `app/build.gradle`; configure release signing locally (or in CI secrets) before shipping a release APK.

## Build with Gradle

From the repo root (Git Bash, macOS/Linux, or Windows with the wrapper):

```bash
# Debug APK
./gradlew assembleDebug

# Install on a connected device/emulator
./gradlew installDebug

# Unit tests
./gradlew test

# Instrumented tests (device required)
./gradlew connectedAndroidTest
```

On Windows PowerShell you can use `.\gradlew.bat` instead of `./gradlew`.

Debug APK output:

```text
app/build/outputs/apk/debug/app-debug.apk
```

## App flow

1. **Load metro stations** â€” `MetroViewModel` calls  
   `GET https://dev-dmrc-ticketing-api.delhitransport.in/api/v1/dmrc/metro-stations/`  
   via Retrofit (`MetroAPI` / `ApiClient`). Dev requests send header `x-api-key: test`.
2. **Select a station / stop context** â€” user picks the metro station they are surveying. There is no separate stop-ID text field; `stopid` is taken from `selectedStation.getStation_id()` (or `""` if none is selected).
3. **Start trip** â€” GPS samples are recorded on an interval (lat/lon/timestamp, plus accuracy/dateTime).
4. **Add stop** â€” user enters stop metadata; coordinates are captured automatically into `stopsLocation`.
5. **End and sync** â€” one write of the full `StopRecord` (including `locations` and `stopsLocation`) via `setValue(record)` to **Firebase Realtime Database** path `StopRecords/{pushKey}`.

### Sample uploaded payload shape

```json
{
  "stopName": "Govind Puri",
  "route": "Violet Line feeder",
  "transportMode": "e-Rickshaw",
  "stopid": "123",
  "locations": [
    {
      "name": "AutoLocation",
      "latitude": 28.5444,
      "longitude": 77.2642,
      "timestamp": 1737796119779,
      "accuracy": 8.5,
      "dateTime": "2025-01-25T10:28:39.779Z",
      "fare": null
    }
  ],
  "stopsLocation": [
    {
      "name": "Govind Puri",
      "latitude": 28.5444,
      "longitude": 77.2642,
      "timestamp": 1737794919034,
      "accuracy": 5.0,
      "dateTime": "2025-01-25T10:08:39.034Z",
      "fare": "10"
    }
  ]
}
```

Coordinates above are illustrative Delhi-area values for the Govind Puri label (not live survey data).  
`AutoLocation` rows use `fare: null`; manual stop rows may carry a fare string.  
(Additional fields such as frequencies, gate counts, and seasonal hours are collected in the UI when relevant.)

## Project layout

```text
app/src/main/java/in/chartr/datacollector/
  Activities/MainActivity.java   # UI entry
  models/                    # LocationData, StopRecord, MetroStation, â€¦
  networking/                # ApiClient, MetroAPI, MetroRepository
  viewmodels/                # MetroViewModel
app/src/main/res/            # layouts, values
app/google-services.json     # local Firebase config (not for production secrets)
```

## License

See [LICENSE](LICENSE).

## Contributing

Issues and pull requests are welcome. Prefer small, focused changes and describe how you built/tested (`./gradlew assembleDebug`).