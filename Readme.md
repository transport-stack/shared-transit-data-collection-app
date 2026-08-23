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
| JDK | **11** (see `compileOptions` in `app/build.gradle`) |
| Build | Gradle **8.9** (`gradle/wrapper/gradle-wrapper.properties`) |
| UI | AndroidX AppCompat, Material, ConstraintLayout |
| Location | Google Play services location |
| Networking | Retrofit + Gson |
| Backend | Firebase Realtime Database + Crashlytics |

## Prerequisites

- [Android Studio](https://developer.android.com/studio) (Hedgehog or newer recommended)
- Android SDK Platform **34** and build-tools installed via SDK Manager
- JDK **11** (Android Studio bundled JDK is fine)
- A device or emulator with **Google Play** (location + Firebase)
- Network access for metro station fetch and Firebase sync

## Clone and open

```bash
git clone https://github.com/transport-stack/shared-transit-data-collection-app.git
cd shared-transit-data-collection-app
```

Open the directory in Android Studio (**File → Open**) and let Gradle sync.

## Firebase / Google services config

The app expects a Firebase Android app for package `in.chartr.datacollector`.

1. Create (or reuse) a Firebase project and add an Android app with that package name.
2. Download `google-services.json` and place it at:

   ```text
   app/google-services.json
   ```

3. Enable **Realtime Database** (and Crashlytics if you use crash reporting).

**Do not commit production secrets.** If you need a checked-in shape for local builds, keep a redacted template only — never commit live API keys in new files. Example skeleton:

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

Signing for release builds uses the usual Android keystore flow (`signingConfigs` in Gradle). Debug builds use the default Android debug keystore — no extra files required.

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

1. **Load metro stations** — `MetroViewModel` calls  
   `GET https://dev-dmrc-ticketing-api.delhitransport.in/api/v1/dmrc/metro-stations/`  
   via Retrofit (`MetroAPI` / `ApiClient`). Dev requests send header `x-api-key: test`.
2. **Select a station / stop context** — user picks the metro station they are surveying.
3. **Start trip** — GPS samples are recorded on an interval (lat/lon/timestamp).
4. **Add stop** — user enters stop metadata; coordinates are captured automatically.
5. **End and sync** — trip payload is written to **Firebase Realtime Database**.

### Sample uploaded payload shape

```json
{
  "stopName": "Govind Puri",
  "route": "Sangam Vihar",
  "transportMode": "e-Rickshaw",
  "locations": [
    {
      "name": "AutoLocation",
      "latitude": 18.618486738672583,
      "longitude": 73.81032317876816,
      "timestamp": 1737796119779,
      "fare": "0"
    }
  ],
  "stopsLocation": [
    {
      "name": "Govind puri",
      "latitude": 18.618486738672583,
      "longitude": 73.81032317876816,
      "timestamp": 1737794919034,
      "fare": "10"
    }
  ]
}
```

(Additional fields such as frequencies, gate counts, and seasonal hours are collected in the UI when relevant.)

## Project layout

```text
app/src/main/java/in/chartr/datacollector/
  MainActivity.java          # UI entry
  models/                    # LocationData, StopRecord, MetroStation, …
  networking/                # ApiClient, MetroAPI, MetroRepository
  viewmodels/                # MetroViewModel
app/src/main/res/            # layouts, values
app/google-services.json     # local Firebase config (not for production secrets)
```

## License

See [LICENSE](LICENSE).

## Contributing

Issues and pull requests are welcome. Prefer small, focused changes and describe how you built/tested (`./gradlew assembleDebug`).