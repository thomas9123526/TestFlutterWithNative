# Hot reload question

**Conversation turn:** 6 &nbsp;|&nbsp; **Date:** 2026-05-22 (recovered, exact time not recorded)

## What was requested

Whether there is a hot reload to see the changes.

## Response summary

- Hot reload only works while a `flutter run` session is active.
- In that session: `r` = hot reload, `R` = hot restart, `q` = quit.
- **Important:** native code (Kotlin/Java, platform channel registration) is **not**
  picked up by hot reload or hot restart — native changes need a full rebuild.
- Pure Dart changes hot reload fine.

No files were changed (informational answer).

## User Prompt

> is there any hot reload so i can see the changes ?
