# Integrate the Calculator app-release.aar

**Date:** 2026-05-22 16:25:17

## What was requested

Implement the calculator integration using the AAR. The user copied one AAR,
`app-release.aar`, into `android/app/libs/`.

## AAR inspection

`app-release.aar` is self-contained:

- `classes.jar` with 4 classes:
  - `com.ryongma.calculator.NativeCalc` — `static native double add/subtract(double,double)`
  - `com.example.mathops.MulDivCalculator` — `static double multiply/divide(double,double)`
  - `com.example.cryptolib.SimpleCrypto` — `static String encrypt/decrypt(String)` (unused)
  - `com.ryongma.calculator.Calculator` — the calculator Activity
- `jni/<abi>/libnativecalc.so` for arm64-v8a, armeabi-v7a, x86, x86_64
- `res/`, `AndroidManifest.xml`, `proguard.txt` (app-module resources)

The AAR already provides `NativeCalc`, so no hand-written JNI wrapper is needed.

## What was changed

- **`android/app/build.gradle.kts`** — added a `flatDir` repository pointing at
  `libs/`, and `implementation(":app-release@aar")`.
- **`MainActivity.java`** — the `MethodChannel` handler now also accepts `nativeAdd`,
  `nativeSubtract`, `jarMultiply`, `jarDivide`; new `handleCalc()` calls `NativeCalc`
  / `MulDivCalculator` from the AAR and returns the result.
- **`lib/main.dart`** — calculator section below the existing controls: A/B numeric
  fields, Add/Subtract (native) and Multiply/Divide (JAR) buttons, a result line;
  body wrapped in `SingleChildScrollView`.

## Build issue hit and fixed

First build failed: `resource style/Theme.Material3.DayNight.NoActionBar not found`.
Cause — the AAR was built from an **app module**, so it carries app resources (a
launcher activity + `activity_main.xml`) referencing Material3 / ConstraintLayout.
`flatDir` does **not** pull transitive dependencies, so they had to be declared
explicitly: added `com.google.android.material:material:1.12.0` and
`androidx.constraintlayout:constraintlayout:2.1.4`. Build then succeeded.

## Verification

- `flutter analyze` — no issues.
- `flutter build apk --debug` — succeeded.
- APK contains `libnativecalc.so` for arm64-v8a, armeabi-v7a, x86_64 (Flutter drops
  the 32-bit x86 ABI) — pulled straight from the AAR, no manual `jniLibs/`.

## Notes / open items

- The AAR being an *app*-module AAR is why it dragged in app resources and needed the
  extra dependencies. A library-module AAR would have avoided that — worth doing on
  the Calculator project side eventually.
- `SimpleCrypto.encrypt/decrypt` is available in the AAR but not yet surfaced in the
  UI — can be wired up if wanted.
- Runtime JNI behaviour can only be confirmed by running the app.

## User Prompt

> app-release.aar, one aar.
