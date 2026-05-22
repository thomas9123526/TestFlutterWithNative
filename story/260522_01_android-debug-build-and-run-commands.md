# Android debug build and run commands

**Conversation turn:** 1 &nbsp;|&nbsp; **Date:** 2026-05-22 (recovered, exact time not recorded)

## What was requested

The commands to build an Android debug build and to run the debug build on an emulator.

## Response summary

For a Flutter project:

- **Build debug APK:** `flutter build apk --debug` → output at `build/app/outputs/flutter-apk/app-debug.apk`
- **Run on emulator** (debug is the default): `flutter run`
- Multi-device helpers: `flutter devices`, `flutter run -d <device-id>`,
  `flutter emulators`, `flutter emulators --launch <emulator-id>`

No files were changed (informational answer).

## User Prompt

> what is the command to build android debug?
> what is the command to run android debug on emulator
