# How to run an Android emulator

**Conversation turn:** 2 &nbsp;|&nbsp; **Date:** 2026-05-22 (recovered, exact time not recorded)

## What was requested

How to run an Android emulator.

## Response summary

- **List emulators:** `flutter emulators`
- **Launch one:** `flutter emulators --launch <emulator-id>`
- **Via Android SDK directly:** `emulator -list-avds`, then `emulator -avd <avd-name>`
  (the `emulator` binary lives in `%LOCALAPPDATA%\Android\Sdk\emulator`)
- **If no emulator exists:** create one in Android Studio Device Manager, or with
  `avdmanager create avd ...`
- Once launched, `flutter run` detects it automatically.

No files were changed (informational answer).

## User Prompt

> how to run android emulator
