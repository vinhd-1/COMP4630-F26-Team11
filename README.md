# ShiftManage Employee and Shift Scheduler

COMP.4630 Mobile App Development I · Fall 2026 · Team 11

ShiftManage is a proposed Android app for a small restaurant manager who plans shifts on one device. The manager can keep employee records while staff are away and see who is scheduled on a given day.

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

## External Resources

The proposal calls for local storage and no external data service. Record each approved third-party library or API here with its provider, documentation URL, and purpose when adopted.
