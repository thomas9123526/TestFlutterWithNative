# Reuse Calculator project C++ native and JAR code — the correct way

**Date:** 2026-05-22 10:34:04

## What was requested

How to correctly use functions from the Calculator project's C++ native code (`.so`)
and Java code (`.jar` / `.java`) inside this Flutter project. The user can copy
`.so`, `.jar`, `.java` files but wants the correct approach, not a copy-paste hack.

## Response summary

Key facts:

- A `.jar` holds only Java/Kotlin classes — it **cannot** carry `.so` native libraries.
- The correct Android artifact for "Java + native `.so` + resources together" is an
  **AAR (Android Archive)**.
- A `.so` is useless without its matching Java class: JNI symbol names are derived
  from the fully-qualified Java class name, so the Java wrapper class **must keep its
  original package** (`com.ryongma.calculator...`).
- `.so` files are per-ABI — need `arm64-v8a`, `armeabi-v7a`, `x86_64`.

Recommended approaches, in order:

1. **AAR** — build the Calculator's reusable code as an Android library module
   (`com.android.library`), `assembleRelease` to produce one `.aar` that bundles
   compiled Java + all-ABI `.so` + manifest. Drop it in `android/app/libs/` and add
   `implementation(files("libs/calculator-lib-release.aar"))`.
2. **Gradle module** — if the source is available and will keep changing: add the
   library module to `settings.gradle.kts` (`include`) and depend via
   `implementation(project(":calculator-lib"))`; Gradle compiles the C++ itself.
3. **Fallback (loose files)** — `.so` → `src/main/jniLibs/<abi>/`, JNI Java class
   copied with its original package, pure-Java `.jar` → `app/libs/` +
   `implementation(files(...))`, loaded via `System.loadLibrary`.

Caveats: do not move JNI `.java` to a different package; watch resource references;
use the AAR `release` variant; check `minSdk`. The Flutter side only needs a new
`MethodChannel` method to bridge results to Dart.

No project files were changed — this was advisory.

## User Prompt

> let's go next.
> I want use the function inside c++ native and jar files of the Calculator project.
> Suggest me how can i achieve? I can copy .so,.jar,.java files from Calculator project. But I want the correct way.
