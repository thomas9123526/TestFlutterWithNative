package com.example.flutter_text_input;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;

import io.flutter.embedding.android.FlutterActivity;
import io.flutter.embedding.engine.FlutterEngine;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;

import com.example.mathops.MulDivCalculator;
import com.ryongma.calculator.NativeCalc;

public class MainActivity extends FlutterActivity {
    private static final String TAG = "GetFromAnother";
    private static final String CHANNEL = "com.example.flutter_text_input/native";
    private static final int REQUEST_CALCULATOR = 1001;

    // The external app and activity to launch.
    private static final String TARGET_PACKAGE = "com.ryongma.calculator";
    private static final String TARGET_ACTIVITY = "com.ryongma.calculator.Calculator";
    private static final String RESULT_EXTRA_KEY = "extra_result";

    // Holds the Flutter callback until the Calculator activity returns a result.
    private MethodChannel.Result pendingResult;

    @Override
    public void configureFlutterEngine(FlutterEngine flutterEngine) {
        super.configureFlutterEngine(flutterEngine);
        new MethodChannel(flutterEngine.getDartExecutor().getBinaryMessenger(), CHANNEL)
                .setMethodCallHandler((call, result) -> {
                    switch (call.method) {
                        case "launchCalculator":
                            launchCalculator(result);
                            break;
                        case "nativeAdd":
                        case "nativeSubtract":
                        case "jarMultiply":
                        case "jarDivide":
                            handleCalc(call.method, call, result);
                            break;
                        default:
                            result.notImplemented();
                    }
                });
    }

    /**
     * Runs a calculator operation using the Calculator AAR:
     * nativeAdd/nativeSubtract go through libnativecalc.so (via NativeCalc),
     * jarMultiply/jarDivide through MulDivCalculator. Operands "a" and "b"
     * are passed from Dart as doubles.
     */
    private void handleCalc(String method, MethodCall call, MethodChannel.Result result) {
        Double a = call.argument("a");
        Double b = call.argument("b");
        if (a == null || b == null) {
            result.error("BAD_ARGS", "Operands 'a' and 'b' are required", null);
            return;
        }
        try {
            double value;
            switch (method) {
                case "nativeAdd":
                    value = NativeCalc.add(a, b);
                    break;
                case "nativeSubtract":
                    value = NativeCalc.subtract(a, b);
                    break;
                case "jarMultiply":
                    value = MulDivCalculator.multiply(a, b);
                    break;
                case "jarDivide":
                    value = MulDivCalculator.divide(a, b);
                    break;
                default:
                    result.notImplemented();
                    return;
            }
            Log.d(TAG, "calc " + method + "(" + a + ", " + b + ") = " + value);
            result.success(value);
        } catch (UnsatisfiedLinkError e) {
            Log.e(TAG, "native library failed for " + method, e);
            result.error("NATIVE_ERROR", "Native library error: " + e.getMessage(), null);
        } catch (Exception e) {
            Log.e(TAG, "calc failed for " + method, e);
            result.error("CALC_ERROR", String.valueOf(e.getMessage()), null);
        }
    }

    private void launchCalculator(MethodChannel.Result result) {
        Log.d(TAG, "STEP 2 (native): launchCalculator received from Flutter");

        if (pendingResult != null) {
            Log.w(TAG, "STEP 2 (native): a launch is already pending, rejecting");
            result.error("IN_PROGRESS", "Another launch is already pending", null);
            return;
        }

        Intent intent = new Intent();
        intent.setClassName(TARGET_PACKAGE, TARGET_ACTIVITY);
        Log.d(TAG, "STEP 3 (native): built explicit Intent -> "
                + TARGET_PACKAGE + " / " + TARGET_ACTIVITY);

        try {
            pendingResult = result;
            Log.d(TAG, "STEP 4 (native): calling startActivityForResult (requestCode="
                    + REQUEST_CALCULATOR + ")");
            startActivityForResult(intent, REQUEST_CALCULATOR);
        } catch (ActivityNotFoundException e) {
            Log.e(TAG, "STEP 4 (native): FAILED - activity not found", e);
            pendingResult = null;
            result.error("NOT_FOUND", "Calculator activity not found: " + e.getMessage(), null);
        }
    }

    @Override
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        Log.d(TAG, "STEP 5 (native): onActivityResult requestCode="
                + requestCode + " resultCode=" + resultCode);

        if (requestCode != REQUEST_CALCULATOR) {
            return;
        }

        MethodChannel.Result result = pendingResult;
        pendingResult = null;
        if (result == null) {
            Log.w(TAG, "STEP 5 (native): no pending result to deliver");
            return;
        }

        if (resultCode == Activity.RESULT_OK && data != null) {
            Bundle extras = data.getExtras();
            if (extras != null) {
                Log.d(TAG, "STEP 6 (native): RESULT_OK, extra keys = " + extras.keySet());
                for (String key : extras.keySet()) {
                    Log.d(TAG, "STEP 6 (native):    extra[" + key + "] = " + extras.get(key));
                }
            } else {
                Log.d(TAG, "STEP 6 (native): RESULT_OK but no extras");
            }

            String value = data.getStringExtra(RESULT_EXTRA_KEY);
            if (value == null) {
                value = (extras != null && !extras.isEmpty())
                        ? extras.toString()
                        : "(no data returned)";
            }
            Log.d(TAG, "STEP 7 (native): sending value back to Flutter = " + value);
            result.success(value);
        } else {
            Log.d(TAG, "STEP 6 (native): cancelled or no data (resultCode=" + resultCode + ")");
            result.success("Cancelled (resultCode=" + resultCode + ")");
        }
    }
}
