# UI controls using native (.so) and JAR functions

**Date:** 2026-05-22 12:29:33

## What was requested

Add UI controls below the existing controls on the main screen that use the native
functions and the JAR functions to execute operations and show the result.

## API discovery

Inspected the copied artifacts to find their real APIs:

- **`muldiv.jar`** → `com.example.mathops.MulDivCalculator`
  - `static double multiply(double, double)`
  - `static double divide(double, double)`
- **`libnativecalc.so`** → exports JNI symbols
  `Java_com_ryongma_calculator_NativeCalc_add` and `..._subtract`, so it requires a
  Java class `com.ryongma.calculator.NativeCalc` with native `add` / `subtract`.

## What was done

- **`android/app/src/main/java/com/ryongma/calculator/NativeCalc.java`** (new) — JNI
  wrapper class. Kept in package `com.ryongma.calculator` (mandatory — the `.so`
  symbols are bound to that fully-qualified name). Declares
  `native double add(double, double)` / `subtract`, with a static
  `System.loadLibrary("nativecalc")`.
- **`android/app/src/main/java/.../MainActivity.java`** — the `MethodChannel` handler
  now also accepts `nativeAdd`, `nativeSubtract`, `jarMultiply`, `jarDivide`. A new
  `handleCalc()` reads operands `a`/`b` from Dart, calls `NativeCalc` or
  `MulDivCalculator`, and returns the result (with `UnsatisfiedLinkError` / generic
  error handling).
- **`lib/main.dart`** — below the existing controls (after "You entered"), added a
  "Calculator (native .so + JAR)" section: two numeric input fields (A, B), four
  buttons — Add/Subtract (native), Multiply/Divide (JAR) — and a result line. Added a
  `_calc()` method and the operand controllers/state. The page body is now wrapped in
  a `SingleChildScrollView` to avoid vertical overflow.

## Verification

- `flutter analyze` — no issues.
- `flutter build apk --debug` — build succeeded; JAR classes resolved, `NativeCalc`
  compiled, `.so` files bundled.

## Assumption / open item

The native `add`/`subtract` signatures were **inferred as `double`** to match the
JAR's API — the `.so` symbol name does not encode parameter types. If the native side
actually uses `int`, results will be wrong; adjust `NativeCalc.java` and `handleCalc`.
Runtime behavior (JNI linkage of the `.so`) can only be confirmed by running the app
on a device/emulator.

## User Prompt

> Put some ui controls on MainActivity and use native functions and jar functions to execute operations and show result.
> You can put ui controls below the existing controls on MainActivity
