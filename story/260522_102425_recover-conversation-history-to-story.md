# Recover conversation history into the story folder

**Date:** 2026-05-22 10:24:25

## What was requested

Recover all conversations by prompt turns, from the first turn, and save them to the
`story/` folder.

## What was done

Reconstructed every prior prompt turn from the conversation context and wrote one
markdown file per turn into `story/`:

| File | Turn |
|------|------|
| `260522_01_android-debug-build-and-run-commands.md` | 1 |
| `260522_02_how-to-run-android-emulator.md` | 2 |
| `260522_03_list-available-flutter-emulators.md` | 3 |
| `260522_04_add-get-from-another-button.md` | 4 |
| `260522_05_add-list-activity-screen-with-listview.md` | 5 |
| `260522_06_hot-reload-question.md` | 6 |
| `260522_07_question-launch-external-app-for-result.md` | 7 |
| `260522_08_launch-calculator-with-step-logs.md` | 8 |
| `260522_09_set-calculator-class-and-extra-key.md` | 9 |
| `260522_10_convert-mainactivity-kotlin-to-java.md` | 10 |
| `260522_11_describe-launch-and-result-process.md` | 11 |
| `260522_101944_configure-story-logging-and-autocommit.md` | 12 (created earlier, live) |

## Decisions / notes

- **Naming for recovered turns:** exact per-turn timestamps were not recorded, so the
  recovered files use `260522_NN_<shorttitle>.md` where `NN` is the turn number. This
  keeps them correctly ordered and visibly distinguishes reconstructed logs from
  live-logged ones (which use the real `yymmdd_hhmmss` time).
- Each file contains a summary of the request and response/changes, ending with the
  user's verbatim prompt — the same structure the going-forward workflow uses.

## User Prompt

> can  you recover all conversatons by prompt turns from the first and save to story folder?
