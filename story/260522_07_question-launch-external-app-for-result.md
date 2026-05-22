# Question: launch external app and get a result

**Conversation turn:** 7 &nbsp;|&nbsp; **Date:** 2026-05-22 (recovered, exact time not recorded)

## What was requested

Whether tapping "Get From Another" could launch an activity in the
`com.ryongma.calculator` app and get a result back from it.

## Response summary

Yes, technically possible, but with hard constraints:

- The flow: Flutter button → MethodChannel → Kotlin builds an `Intent` →
  `startActivityForResult` → `onActivityResult` → result forwarded back to Dart.
- **The catch:** the target app must explicitly call `setResult(RESULT_OK, data)`.
  An arbitrary third-party app that was not built to return a value will just give
  `RESULT_CANCELED`.
- The target activity must be `exported="true"`; the launching app needs a
  `<queries>` entry (Android 11+); the app must be installed.
- Bottom line: clean if it is your own/controlled app; otherwise you can launch it
  but probably will not get a result.

No files were changed (informational answer).

## User Prompt

> I want ask something.
> If i click "Get From Another", launch another activity for "com.ryongma.calculator" application and get result from it?
