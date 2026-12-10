# ShiftManage — Employee and Shift Scheduler

COMP.4630 Mobile App Development I | Fall 2026 | Team 11

ShiftManage is an Android application for small restaurant managers who need to organize employee records and work schedules on one device. Managers can retain records for staff who are temporarily away, assign shifts to active employees, and view daily staffing information without an online account or external data service.

## Current features

As of December 10, 2026, the following features are integrated into `main`:

- **Employees:** add, view, edit and remove employee records; validate required fields; search by name; filter by active or inactive status; confirm removal. Employees with linked shifts cannot be removed until those shifts are handled.
- **Employee status:** deactivate or reactivate employees. Deactivation is blocked if an employee has a future or ongoing shift. Active status means available for scheduling, not currently clocked in.
- **Schedule:** select a date and create, edit or delete same-day shifts for active employees. Required fields, dates and start/end time order are validated.
- **Dashboard:** view total, active and inactive employee counts and today's scheduled shifts with employee names and times.
- **UI & Icon:** uniform semi-transparent rounded cards, gradient backgrounds, responsive spacing, and a customized adaptive application icon.
- **Local persistence:** employee records use SQLite and shift records use Room; both are stored on the device.
- **Navigation and state:** one MainActivity hosts the Dashboard, Employees and Schedule fragments using bottom navigation, a toolbar, Navigation UI and View Binding. ViewModels and LiveData help maintain screen state; SavedStateHandle retains the employee status filter. Navigation arguments use Java Safe Args (Navigation 2.9.6) with generated Directions and Args classes.

## Team members and responsibilities

| Member | Original responsibility | Contributions documented in GitHub |
| --- | --- | --- |
| Leo Dang | Shared models, storage, navigation and state recovery | Initial Android project, three-tab navigation, View Binding, Employee model, SQLite employee storage and repository, employee list/adapter, validated add/edit form, proposal upload, documentation setup, Safe Args implementation and testing, UI redesign (gradient background/rounded cards), and custom adaptive app icon. |
| Quang Duong | Employee records, forms, validation and removal | Employee removal and confirmation, real-time employee name search, initial Honor Statement entry. |
| Alexi Montesinos | Employee status, filters and dashboard | Status filters, dashboard counts and today's shifts, EmployeeStatusViewModel, linked-shift removal protection, deactivation rules, toolbar navigation fix, branch integration and reported regression testing. |
| Kyle Moreira | Schedule, shift forms and scheduling validation | Date-based schedule, shift creation/editing/deletion, active employee selection, time validation, Shift model, Room database, DAO, repository and ScheduleViewModel. |

All members share responsibility for integration, testing, the final report, presentation and final build. The table distinguishes the original proposal assignments from actual recorded contributions, including work that crossed task boundaries.

## Architecture

- Java and XML layouts; Android Studio and Gradle.
- MainActivity, Fragments, Navigation Component and View Binding.
- EmployeeRepository / EmployeeDatabaseHelper: employee records in SQLite.
- ShiftRepository / ShiftDao / ShiftDatabase: shift records in Room.
- EmployeeStatusViewModel and ScheduleViewModel: shared screen data and selected state.
- LiveData observers: update dashboard, employee and scheduling views as data changes.
- Minimum Android API level: 24. Compile and target SDK: 37 (as configured in `app/build.gradle.kts`).

## Build and run

1. Clone the repository and check out `main`:

   ```bash
   git clone https://github.com/vinhd-1/COMP4630-F26-Team11.git
   cd COMP4630-F26-Team11
   git checkout main
   ```

2. Open the `ShiftManage` folder in Android Studio (the folder containing `settings.gradle.kts`).
3. Install the SDK and compatible Gradle/JDK components requested by Android Studio, then sync Gradle.
4. Select an emulator or Android device and run the `app` configuration.
5. Add an active employee in Employees, assign a shift in Schedule, and review the result in Dashboard when the shift is scheduled for today.

No account, API key or paid external service is required by the current implementation.

## Testing and project status

The integrated build and lint checks, unit tests, and emulator workflow tests were reported as passing in [PR #4](https://github.com/vinhd-1/COMP4630-F26-Team11/pull/4), [PR #5](https://github.com/vinhd-1/COMP4630-F26-Team11/pull/5) and [PR #6](https://github.com/vinhd-1/COMP4630-F26-Team11/pull/6). Additional verification for the Safe Args implementation included 14 successful manual navigation tests, 5 regression tests, 2 unit tests, a successful debug build, and clean lint results.

Before final submission, verify a clean checkout builds, test rotation/app switching and two screen sizes, check the project-specific Honor Statement and developer headers, and confirm that the final ZIP and APK match the repository. Safe Args has been successfully implemented across all form navigation paths.

## Future work / optional extra credit

Overlapping shift detection was proposed as a stretch goal. Weekly scheduled-hours summaries, employee shift history and additional employee search/sort options are possible improvements. These are not claimed as completed or approved for extra credit in this README.

## Development history

See [DevelopmentLog.md](./DevelopmentLog.md) for dated planning, contributions, reported tests, challenges and next steps. The main implementation is recorded in [PR #2](https://github.com/vinhd-1/COMP4630-F26-Team11/pull/2) through [PR #6](https://github.com/vinhd-1/COMP4630-F26-Team11/pull/6).

## External Resources

The project uses local Android storage rather than a third-party data API. The libraries listed below are declared in the project configuration; this list does not imply separate instructor approval.

| Resource | Provider | Documentation | Purpose |
| --- | --- | --- | --- |
| AndroidX Navigation (2.9.6) | Google | https://developer.android.com/guide/navigation | Fragment navigation, toolbar/bottom navigation integration, and Safe Args |
| AndroidX Room (2.8.4) | Google | https://developer.android.com/training/data-storage/room | Local shift persistence and observable queries |
| AndroidX AppCompat | Google | https://developer.android.com/jetpack/androidx/releases/appcompat | Compatible activity and toolbar support |
| AndroidX Activity | Google | https://developer.android.com/jetpack/androidx/releases/activity | Activity lifecycle and integration |
| AndroidX ConstraintLayout | Google | https://developer.android.com/develop/ui/views/layout/constraint-layout | Responsive XML layouts |
| Material Components for Android | Google | https://github.com/material-components/material-components-android | Material input fields, switches and navigation controls |
| JUnit 4 | JUnit project | https://junit.org/junit4/ | Local unit testing |
| AndroidX Test / Espresso | Google | https://developer.android.com/training/testing/espresso | Android instrumentation and UI testing |
| IconKitchen | Roman Nurik | https://icon.kitchen/ | Custom application adaptive launcher icon generation |

Standard Android APIs and course techniques include SQLiteOpenHelper, View Binding, Fragments, ViewModel, LiveData and Bundle. Any borrowed code or additional assistance must be acknowledged in the relevant source files in accordance with the course policy. Documentation for this update was drafted with ChatGPT and Gemini (Android Studio Agent) assistance using the project proposal and GitHub history; team members should review it for accuracy before submission.
