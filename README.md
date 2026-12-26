# Plants — Smart Irrigation Tablet App

An Android tablet app that connects to farm hardware over **USB serial**. It shows live soil and water readings, recommends crops for the soil, and controls irrigation and fertilizer pumps through irrigation programs.

Built at the UCAS Technology Incubator (UCAS-TI), Gaza, 2023.

![Android](https://img.shields.io/badge/Platform-Android%20tablet-3DDC84?logo=android&logoColor=white)
![Java](https://img.shields.io/badge/Language-Java-ED8B00?logo=openjdk&logoColor=white)
![Room](https://img.shields.io/badge/Storage-Room%20(SQLite)-4285F4)
![i18n](https://img.shields.io/badge/Locales-AR%20%7C%20EN-F59E0B)

## Features

- **Two-way USB-to-serial communication** with the controller board: the app reads sensor data and sends commands to the pumps.
- **Measurements:** pH, inside and outside temperature and humidity, and water flow (liters per minute).
- **Crop details:** crop requirements such as NPK (nitrogen, phosphorus, potassium) and temperature and humidity ranges.
- **Irrigation programs:** schedule start and end times, number of days, water quantity, and fertilizer type and quantity.
- **SCADA screen:** manual and automatic control of the main pump, the fertilizer pump and the main water line.
- **Data logger** for recorded readings.
- **Settings**, device list, and time and date setup.
- Arabic and English.

## Tech stack

| Library | Purpose |
|---|---|
| `usb-serial-for-android` | USB serial connection to the hardware |
| Room, ViewModel, LiveData | Local storage of irrigation programs and fertilizers (MVVM) |
| Material Components | UI |
| `materialdatetimepicker` | Date and time pickers |
| `sdp` / `ssp` | Tablet-friendly sizing |

## Project structure

```text
app/src/main/java/com/ucasti/plants/
├── Activities/   # home, measurements, crops, irrigation programs, SCADA, data logger, settings
├── Fragments/    # devices, serial terminal, program wizard
├── Database/     # Room entities, DAOs, repository, ViewModel
├── Adapters/
├── Listeneres/
└── Utilities/    # serial prober, hex dump, base classes
```

## Getting started

Open the project in Android Studio and run it on an Android tablet. Connect the controller board with a USB OTG cable and allow USB access when Android asks.
