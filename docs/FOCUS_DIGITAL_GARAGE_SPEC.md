# Focus Digital Garage — Product Specification

## Target vehicle
- Ford Focus, model year 2008
- Engine: 1.6 L (exact engine code/variant to be verified against the vehicle identification and factory workshop documentation)
- Transmission: automatic
- Primary platform: native Android application (APK), Arabic-first RTL, offline-capable

## Product definition
This is a vehicle workshop and customization application, not a web page wrapped in an APK. The primary experience is an interactive, independently selectable exploded 3D assembly of the complete vehicle.

## Core experience
1. Exploded 3D vehicle view with progressive explode/reassemble controls.
2. Selectable assemblies and parts, isolate/hide/show, rotate, pan and zoom.
3. Part information panel: Arabic name, OEM designation/part number when verified, function, location, related systems, service notes and source references.
4. Arabic audio narration for selected parts, with text transcript and a mute/replay control.
5. Searchable system catalogue and maintenance/service library.
6. Local vehicle profile and maintenance history, usable offline.

## Vehicle systems to cover
- Body, chassis, closures, glass and exterior trim
- Engine assembly and engine accessories
- Automatic transmission and torque converter
- Drivetrain, axles and mounts
- Suspension, steering, hubs and wheels
- Service brakes and parking brake
- Cooling, lubrication, intake, fuel and exhaust
- Electrical distribution, wiring harnesses, starting/charging and control modules
- HVAC, dashboard, seats, restraints, carpets and interior trim

## Customization and performance lab
Keep this separate from factory documentation. It should support visual preview and a compatibility checklist for:
- Paint, body trim, bumpers, lighting, wheels and tires
- Seats, upholstery, dashboard trim and interior colors
- Suspension, brakes and steering upgrades
- Turbocharger, supercharger, intake, exhaust, intercooler, fuel delivery, ECU calibration and engine internals
- Automatic-transmission cooling and upgrade considerations

Every proposed change must be labelled as one of:
- Concept preview only
- Compatibility not yet verified
- Supported by cited technical documentation
- Validated by physical test

Do not claim horsepower, torque, reliability, legal road compliance, or fitment without supporting data. Flag interactions with the automatic transmission and drivetrain where relevant.

## Engineering and evidence rules
- Never present a manual-transmission wiring diagram as correct for the automatic vehicle.
- Do not infer exact engine code, trim, market specification, wiring, connector pinout or OEM part number from model year alone.
- Separate factory-confirmed data from explanatory content and user-entered notes.
- Every factory-specific diagram or procedure should record document title, section/page, applicability and revision when available.
- Use placeholders for unavailable CAD geometry; never label a generic model as an exact OEM vehicle model.
- The 3D model must ultimately use independently addressable mesh parts/assemblies, not a single rotating car mesh.

## Delivery milestones
### M0 — Android foundation
Native Android app shell, Arabic RTL navigation, offline storage, build workflow and installable debug APK artifact.

### M1 — Exploded 3D proof of concept
A clearly labelled prototype assembly with independent selectable parts, explode/reassemble animation, isolate/hide/show, touch controls and Arabic part information. Generic geometry must be marked as a prototype until replaced with verified Focus-specific CAD.

### M2 — Vehicle systems catalogue
Structured parts and systems catalogue, source references, search and maintenance history.

### M3 — Factory-verified Focus 2008 automatic data
Populate only after confirming exact engine variant, market/trim and factory documentation applicability. Add automatic-transmission-specific electrical and mechanical procedures.

### M4 — Customization and performance lab
Visual modification previews, compatibility checklists, risk notes and source-backed technical claims.

### M5 — Release APK
Signed release build, versioning, installation instructions, offline asset package and regression checks.

## Acceptance criteria for the first meaningful APK
- Installs and launches as a native Android app.
- Arabic RTL interface is usable on a phone.
- 3D scene can be rotated, zoomed and panned.
- At least one assembly can be exploded and reassembled.
- Parts are independently selectable and display Arabic descriptions.
- No false claim that prototype geometry or unverified data is factory-accurate.
- CI produces an APK artifact and reports build/test status.
