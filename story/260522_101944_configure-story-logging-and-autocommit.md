# Configure story logging and per-task auto-commit

**Date:** 2026-05-22 10:19:44

## What was requested

Configure Claude so that, after every small task:

1. It commits the changes with a commit message reporting what was done.
2. It saves the conversation for that task as a markdown file inside a `story/` folder.
3. The user's prompt is appended at the end of that markdown file.
4. The markdown filename follows `datetime_shorttitle.md`, where `datetime` is the
   current time and `shorttitle` is an abstracted conversation title (max 50 chars).

## What was done

- Created [.claude/settings.json](../.claude/settings.json) with a `UserPromptSubmit`
  hook. On every user prompt, the hook injects a standing instruction telling Claude
  to log the task to `story/` and commit when the task is finished.
- The hook is a PowerShell `command` hook that emits a JSON payload with
  `hookSpecificOutput.additionalContext` — the workflow reminder.
- Verified: `settings.json` parses, the hook command extracts correctly, and running
  it produces valid JSON (`hookEventName = UserPromptSubmit`).
- Created the `story/` folder and this first log file as a demonstration.

## Decisions / notes

- **Mechanism:** an automated "after every task" behavior must be a hook (the harness
  runs hooks reliably), but writing the report, abstracting a title, and composing the
  log need Claude's reasoning. So the hook does not do the work itself — it injects an
  instruction each turn, and Claude performs the logging + commit.
- **Timestamp format:** the request said `yymmdd_hhss`. `hhss` (hour + second, no
  minute) looked like a typo, so `yymmdd_hhmmss` (hour-minute-second) was used to keep
  the time unambiguous and collision-free. Easy to change if a different format is wanted.
- **Activation caveat:** `.claude/settings.json` did not exist when this session
  started, so the hook becomes active only after opening `/hooks` once or restarting
  Claude Code.

## User Prompt

> configure claude that it should commit changes with report that what you have done after every small task done.
>
> I want you to configure claude that save our conversation as md file to story when you do git commit for each task. Also append my prompt at the end.
> Md filename can be datetime_shorttitle.md.
> datetime means current time as yymmdd_hhss. shorttitle means abstraction title for our conversation. shorttitle length should not more than 50 letters.
