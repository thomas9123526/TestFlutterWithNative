# Add "Get From Another" button

**Conversation turn:** 4 &nbsp;|&nbsp; **Date:** 2026-05-22 (recovered, exact time not recorded)

## What was requested

Add a button called "Get From Another".

## What was done

Given the project (`TestFlutterWithNative`, with native Kotlin), the button was
interpreted as fetching a value from the native Android side via a platform channel.

- **`lib/main.dart`** — added a `MethodChannel('com.example.flutter_text_input/native')`,
  a `_getFromAnother()` handler that invokes `getText` and shows the result, and the
  new button. The three buttons were moved into a `Wrap` to avoid overflow.
- **`MainActivity.kt`** — registered the channel and responded to `getText` with
  `"Hello from Android native!"`.
- `flutter analyze` passed clean.

## User Prompt

> I want put button called "Get From Another"
