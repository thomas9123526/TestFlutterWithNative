# Fix "Get From Another" — launch WrappedActivity as a local activity

**Date:** 2026-05-22 17:28:33

## Problem reported

Tapping "Get From Another" failed:

```
PlatformException code=NOT_FOUND message=Calculator activity not found:
Unable to find explicit activity class
{com.ryongma.calculator/com.ryongma.calculator.WrappedActivity};
have you declared this activity in your AndroidManifest.xml?
```

## Diagnosis

- The AAR on disk now contains `WrappedActivity` (its `classes.jar` has
  `WrappedActivity.class`, and its manifest declares it). After AAR integration the
  app's *merged* manifest declares `com.ryongma.calculator.WrappedActivity` too — so
  the activity is bundled **inside this app** (`com.example.flutter_text_input`).
- `launchCalculator` built the Intent with
  `setClassName("com.ryongma.calculator", "...WrappedActivity")`. The **first argument
  is the installed application package**, so Android looked for an *external app*
  `com.ryongma.calculator` — which is not installed → `ActivityNotFoundException`.
- The activity's Java package (`com.ryongma.calculator`) is unrelated to which app it
  ships in; with the AAR it ships in our app.
- The follow-up log line "no pending result to deliver" was just a side effect of the
  failed launch; it disappears once the launch succeeds.

## What was changed (`MainActivity.java`)

- Launch `WrappedActivity` as a **local** activity:
  `new Intent(this, WrappedActivity.class)` instead of
  `setClassName(TARGET_PACKAGE, TARGET_ACTIVITY)`.
- Added `import com.ryongma.calculator.WrappedActivity;` (the class is on the compile
  classpath via the AAR dependency).
- Removed the now-unused `TARGET_PACKAGE` / `TARGET_ACTIVITY` constants and updated
  the STEP 3 log to print `intent.getComponent()`.

## Verification

`flutter build apk --debug` succeeded — the `WrappedActivity` import resolves from
the AAR.

## Notes

- The `<queries><package name="com.ryongma.calculator"/>` entry in
  `AndroidManifest.xml` is now dead config (no external app is launched) — harmless,
  can be removed later.
- Whether `WrappedActivity` returns a result via `setResult(..., extra_result)` is the
  AAR's behaviour and can only be confirmed by running the app.

## User Prompt

> at com.android.internal.os.ZygoteInit.main(ZygoteInit.java:767)
> I/flutter (22202): [GetFromAnother] STEP 8 (dart): PlatformException code=NOT_FOUND message=Calculator activity not found: Unable to find explicit activity class {com.ryongma.calculator/com.ryongma.calculator.WrappedActivity}; have you declared this activity in your AndroidManifest.xml?
> D/GetFromAnother(22202): STEP 5 (native): onActivityResult requestCode=1001 resultCode=0
> W/GetFromAnother(22202): STEP 5 (native): no pending result to deliver
