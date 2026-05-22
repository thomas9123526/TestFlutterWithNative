# Plan: switch to AAR integration, step by step

**Date:** 2026-05-22 15:20:43

## Context

The project was reset (hard) back to commit `5dd6758`, discarding the earlier
loose-file integration (`muldiv.jar`, `libnativecalc.so`, `NativeCalc.java`, the
Gradle/Java/Dart wiring). The user now has AAR files ready and wants to redo the
integration the correct way — with AAR — and asked for one-by-one guidance.

## State found

- HEAD = `5dd6758`; working tree clean.
- No `.aar` files in the project yet; no `libs/`, `jniLibs/`, or `NativeCalc.java`.

## What was done this turn

- Created `android/app/libs/` so the user has a place to drop the AAR file(s).
- Gave a step-by-step plan:
  1. **(user)** Copy the `.aar` file(s) into `android/app/libs/`. No separate `.so`,
     `jniLibs/`, loose `.jar`, or hand-written JNI wrapper is needed — an AAR already
     bundles compiled Java/Kotlin + native `.so` (all ABIs) + manifest.
  2. Register the AAR as a dependency (flatDir repository + `implementation`) in
     `android/app/build.gradle.kts`.
  3. Inspect the AAR to discover its class/method API.
  4. Call the AAR functions from `MainActivity.java` over the MethodChannel.
  5. Add calculator UI controls in `lib/main.dart`.
  6. Build & verify.

## Waiting on

The user to copy the AAR file(s) into `android/app/libs/` and report the
filenames / count, so steps 2–6 can proceed.

## User Prompt

> I want implement with aar now. I have aar files ready. What do i have to do first? guide me one by one
