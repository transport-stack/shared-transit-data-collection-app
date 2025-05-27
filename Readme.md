# Data Collection App – README

## Overview

**Data Collection App** is a mobile application built for transportation agencies and field surveyors to **collect stop locations**, **log trip data**, and **capture GPS coordinates** in real-time. It simplifies the process of building and refining transit routes, validating stop locations, and feeding accurate data into systems like **GTFS (General Transit Feed Specification)**.

---

## Key Features

-  **Real-time GPS Tracking:** Automatically logs latitude, longitude, and timestamps.
-  **Stop Collection:** Add bus stop locations on-the-go.
-  **Route & Trip Notes:** Capture route names, operator info, stop details, and timings.
-  **Data Upload:** Seamless data sync to **Firebase Realtime Database**.

---

##  Tech Stack

- **Platform:** Android (Java/Kotlin)
- **Location Services:** FusedLocationProvider (Google Play Services)
- **Storage:**
  - **Local:** SQLite / SharedPreferences
  - **Cloud:** Firebase Realtime Database (for real-time data syncing)

---

##  Getting Started

###  Prerequisites

- Android phone with **GPS enabled**
- Android **7.0 (API 24)** or above
- Internet connection (for syncing data)

### 📦 Installation

1. Clone the repository:
```bash
   git clone https://github.com/your-org/data-collection-app.git

2. Open the project in Android Studio

3. Build and install the APK on your device

How to Use
1. Select Metro Station
Choose the station for which you're collecting data.

2. Start Trip
The app begins recording GPS coordinates and timestamps at regular intervals.

3. Add Stop
Tap "Add Stop" when at a stop.

Enter stop name, timings, transport mode, and other relevant details.

GPS coordinates are auto-captured.

4️4. End & Sync
When the trip ends, tap "End Trip" to sync the data to Firebase in real time.

5. Sample Data Format
Here’s what the uploaded data structure looks like in Firebase:

   {
  "avgRidesEachMode": "10",
  "avgWaitTime": "10",
  "entryOrExit": "Entry and Exit",
  "fares": "",
  "frequency": "5",
  "gates": "2",
  "lineColor": "Violet",
  "locations": [
    {
      "fare": "0",
      "latitude": 18.618486738672583,
      "longitude": 73.81032317876816,
      "name": "AutoLocation",
      "timestamp": 1737796119779
    }
  ],
  "perRideCapacity": "5",
  "remark": "In early morning and late night avg 2-3 e-rickshaw available",
  "route": "Sangam Vihar",
  "sharedOptionAvailable": "Only Sharing",
  "stopName": "Govind Puri",
  "stopsLocation": [
    {
      "fare": "10",
      "latitude": 18.618486738672583,
      "longitude": 73.81032317876816,
      "name": "Govind puri",
      "timestamp": 1737794919034
    },
    {
      "fare": "20",
      "latitude": 18.618486738672583,
      "longitude": 73.81032317876816,
      "name": "Tara Apartment",
      "timestamp": 1737794970617
    }
  ],
  "summerEndWeekdays": "00:00",
  "summerEndWeekends": "00:00",
  "summerStartWeekdays": "06:00",
  "summerStartWeekends": "06:00",
  "transportMode": "e-Rickshaw",
  "winterEndWeekdays": "00:00",
  "winterEndWeekends": "00:00",
  "winterStartWeekdays": "06:00",
  "winterStartWeekends": "06:00"
}