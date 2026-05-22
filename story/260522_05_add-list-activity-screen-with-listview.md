# Add "List Activity" button and ListView screen

**Conversation turn:** 5 &nbsp;|&nbsp; **Date:** 2026-05-22 (recovered, exact time not recorded)

## What was requested

Add a "List Activity" button that opens a new screen showing a ListView filled with
sample data, with a back button on the new screen.

## What was done

- **`lib/main.dart`** — added a "List Activity" button that pushes a new route.
- Added a `ListActivityPage` screen containing a `ListView.separated` with 10 sample
  fruit items (numbered avatar, title, subtitle) and an explicit back button in the
  AppBar that pops the route.
- `flutter analyze` passed clean.

## User Prompt

> Put another button called "List Activity"
> If tap this button , open new screens where  shows listview. fullfill the anydata for listview.
> There should be back button on new screens
