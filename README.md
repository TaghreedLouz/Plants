# Plants — Smart Irrigation Tablet App

An Android tablet app that connects to farm hardware over **USB serial**. It shows live water, fertilizer and soil readings, stores irrigation programs, and switches the irrigation pump, the fertilizer pump and the valves.

Built at the UCAS Technology Incubator (UCAS-TI), Gaza, 2023.

![Android](https://img.shields.io/badge/Platform-Android%20tablet-3DDC84?logo=android&logoColor=white)
![Java](https://img.shields.io/badge/Language-Java-ED8B00?logo=openjdk&logoColor=white)
![Room](https://img.shields.io/badge/Storage-Room%20(SQLite)-4285F4)
![i18n](https://img.shields.io/badge/Locales-AR%20%7C%20EN-F59E0B)

## Features

- **Two-way USB-to-serial communication** with the controller board: the app decodes sensor packets from the board and sends command packets to it.
- **Live measurements:** the app decodes each 22-byte packet into live readings, including:
  - main water line flow rate and quantity;
  - flow and quantity for the N, P and K fertilizer lines;
  - inside and outside temperature and humidity;
  - pH and soil N, P and K.
- **Irrigation programs (Room):** you can add, edit and delete programs. Each program has:
  - start and end date and time;
  - number of days and irrigation cycle;
  - water quantity;
  - target temperature, humidity, pH and EC;
  - a list of fertilizers with their quantities.
- **Pump and valve control (Settings):** in the manual tab, switches turn the main pump, the fertilizer pump, the air valve and three fertilizer valves on and off over serial. The automatic tab locks these switches.
- **Data logger:** lists the connected USB devices and opens a serial terminal to send and receive raw data.
- **Time and date** setup.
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
├── Activities/   # home, measurements, irrigation programs, time and date, settings (pump control), data logger
├── Fragments/    # devices, serial terminal, program wizard, manual/automatic control tabs
├── Database/     # Room entities, DAOs, repository, ViewModel
├── Adapters/
├── Listeneres/
└── Utilities/    # serial prober, hex dump, base classes
```

## Getting started

Open the project in Android Studio and run it on an Android tablet. Connect the controller board with a USB OTG cable and allow USB access when Android asks.
