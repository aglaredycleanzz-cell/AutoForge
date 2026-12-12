# AutoForge — ورشة فورد

An Arabic-first native Android workshop foundation, currently configured around the owner's Ford Focus Sedan 2008, 1.6L automatic.

## Version 0.2.0

- Native Android application written in Java.
- Right-to-left Arabic interface with a dark workshop identity.
- Vehicle profile: Ford Focus Sedan 2008, 1.6L automatic. Full VIN is intentionally excluded from public source.
- Guided dashboard-warning notes, including the photographed "Transmission malfunction" message.
- Safety-first triage notes: engine oil-pressure warning, severe transmission symptoms, and the need to preserve diagnostic trouble codes.
- Offline maintenance log stored locally on the device using Android SharedPreferences.
- Maintenance entries support date, odometer, DTC codes, notes, and deletion.
- Vehicle systems index and evidence/limitations labels.
- Minimum Android version: Android 7.0 (API 24); target SDK: API 35.

## Important diagnostic limits

This release is an offline guide and record keeper. It does **not** connect to an OBD-II adapter, read PCM/TCM modules, decode a VIN online, run active tests, or diagnose a failed component. A message such as "Transmission malfunction" is not enough to identify a failed part. Preserve the actual diagnostic trouble codes and freeze-frame data before clearing anything or replacing parts.

The vehicle profile is an owner-supplied identifier. Factory wiring diagrams, exact transmission code/specification, OEM part lookup, torque specifications, repair procedures, exploded diagrams, and interactive 3D content are not yet integrated or verified against this VIN and market.

## Build APK

Open **Actions → Build AutoForge Android APK** or run the workflow manually. After a successful run, download the `AutoForge-Android-APK` artifact.

The workflow builds a debug APK on pushes to `main` and manual workflow dispatch.