package com.example.flutter_text_input

import android.app.Activity
import android.content.ActivityNotFoundException
import android.content.Intent
import android.util.Log
import io.flutter.embedding.android.FlutterActivity
import io.flutter.embedding.engine.FlutterEngine
import io.flutter.plugin.common.MethodChannel

class MainActivity : FlutterActivity() {
    companion object {
        private const val TAG = "GetFromAnother"
        private const val CHANNEL = "com.example.flutter_text_input/native"
        private const val REQUEST_CALCULATOR = 1001

        // The external app and activity to launch.
        private const val TARGET_PACKAGE = "com.ryongma.calculator"
        private const val TARGET_ACTIVITY = "com.ryongma.calculator.Calculator"
        private const val RESULT_EXTRA_KEY = "extra_result"
    }

    // Holds the Flutter callback until the Calculator activity returns a result.
    private var pendingResult: MethodChannel.Result? = null

    override fun configureFlutterEngine(flutterEngine: FlutterEngine) {
        super.configureFlutterEngine(flutterEngine)
        MethodChannel(flutterEngine.dartExecutor.binaryMessenger, CHANNEL)
            .setMethodCallHandler { call, result ->
                when (call.method) {
                    "launchCalculator" -> launchCalculator(result)
                    else -> result.notImplemented()
                }
            }
    }

    private fun launchCalculator(result: MethodChannel.Result) {
        Log.d(TAG, "STEP 2 (native): launchCalculator received from Flutter")

        if (pendingResult != null) {
            Log.w(TAG, "STEP 2 (native): a launch is already pending, rejecting")
            result.error("IN_PROGRESS", "Another launch is already pending", null)
            return
        }

        val intent = Intent().apply {
            setClassName(TARGET_PACKAGE, TARGET_ACTIVITY)
        }
        Log.d(TAG, "STEP 3 (native): built explicit Intent -> $TARGET_PACKAGE / $TARGET_ACTIVITY")

        try {
            pendingResult = result
            Log.d(TAG, "STEP 4 (native): calling startActivityForResult (requestCode=$REQUEST_CALCULATOR)")
            startActivityForResult(intent, REQUEST_CALCULATOR)
        } catch (e: ActivityNotFoundException) {
            Log.e(TAG, "STEP 4 (native): FAILED - activity not found", e)
            pendingResult = null
            result.error("NOT_FOUND", "Calculator activity not found: ${e.message}", null)
        }
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        Log.d(TAG, "STEP 5 (native): onActivityResult requestCode=$requestCode resultCode=$resultCode")

        if (requestCode != REQUEST_CALCULATOR) return

        val result = pendingResult
        pendingResult = null
        if (result == null) {
            Log.w(TAG, "STEP 5 (native): no pending result to deliver")
            return
        }

        if (resultCode == Activity.RESULT_OK && data != null) {
            val extras = data.extras
            Log.d(TAG, "STEP 6 (native): RESULT_OK, extra keys = ${extras?.keySet()?.joinToString()}")
            extras?.keySet()?.forEach { key ->
                Log.d(TAG, "STEP 6 (native):    extra[$key] = ${extras.get(key)}")
            }
            val value = data.getStringExtra(RESULT_EXTRA_KEY)
                ?: extras?.keySet()?.joinToString { "$it=${extras.get(it)}" }
                ?: "(no data returned)"
            Log.d(TAG, "STEP 7 (native): sending value back to Flutter = $value")
            result.success(value)
        } else {
            Log.d(TAG, "STEP 6 (native): cancelled or no data (resultCode=$resultCode)")
            result.success("Cancelled (resultCode=$resultCode)")
        }
    }
}
