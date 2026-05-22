# Set Calculator class name and result extra key

**Conversation turn:** 9 &nbsp;|&nbsp; **Date:** 2026-05-22 (recovered, exact time not recorded)

## What was requested

The Calculator activity class name is `com.ryongma.calculator.Calculator` and the
result extra key is `extra_result`.

## What was done

- **`MainActivity.kt`** — set `TARGET_ACTIVITY` to `com.ryongma.calculator.Calculator`
  and added a `RESULT_EXTRA_KEY` constant set to `extra_result`, used when extracting
  the returned value.
- Noted that the `Calculator` activity must be `exported="true"` in that app's manifest.

## User Prompt

> class name is com.ryongma.calculator.Calculator. and the extra key is "extra_result"
