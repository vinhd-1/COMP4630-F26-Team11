# ShiftManage Employee and Shift Scheduler

COMP.4630 Mobile App Development I · Fall 2026 · Team 11

ShiftManage is a proposed Android app for a small restaurant manager who plans shifts on one device. The manager can keep employee records while staff are away and see who is scheduled on a given day.

## Project status · November 29, 2026

The November 8 proposal defines the screens, employee and shift records, scheduling rules, and task owners. The team repository now has Android ignore rules, and the setup pull request adds the proposal and team documentation. The branch currently contains planning documents and Git setup. An Android Studio project, runnable build, and ShiftManage test results are still to be added.

[Project proposal](./ShiftManage_Project_Proposal.pdf) · [Weekly development log](./DevelopmentLog.md) · [Setup pull request](https://github.com/vinhd-1/COMP4630-F26-Team11/pull/1)

## Planned features

- **Employees** — Add and edit names, roles, and contact details. Filter by active or inactive status. Keep records with linked shifts.
- **Dashboard** — Show active and inactive staff counts and today's shifts. Before deactivating someone, identify any ongoing or upcoming shifts that need reassignment or removal.
- **Schedule** — Browse shifts by date and assign same-day shifts to active employees. Check that the end time follows the start time.
- **Storage and navigation** — Store employees and shifts on the device. Connect Dashboard, Employees, and Schedule through one activity, and preserve selected dates and unfinished forms through rotation and app switching.

## Team responsibilities

| Team member | Primary responsibility |
| --- | --- |
| Quang Duong | Employee list and forms, validation, and removal |
| Alexi Montesinos | Employee status controls, filters, and dashboard |
| Kyle Moreira | Schedule, shift forms, and time validation |
| Leo Dang | Shared data models and storage, navigation, and state recovery |

All four members participate in integration, testing, and the final build. Use feature branches and have a teammate review each pull request before merging.

## Starting development

The screens share an employee ID and a shift ID. Before connecting the screens, agree on the Employee and Shift fields and how each screen will load or save a record. The first integration check is to add an active employee, assign them a shift, close the app, and reopen that date to find the saved shift.

Leo has practiced the navigation pattern in HW06 (five fragments, a toolbar, and bottom navigation) and worked with a Fragment and ViewModel in Lecture 20. These are course examples for Task 4. The ShiftManage screens and storage still need their own implementation.

## External Resources

The proposal calls for local storage and no external data service. Record each approved third-party library or API here with its provider, documentation URL, and purpose when adopted.
