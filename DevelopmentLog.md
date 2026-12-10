# ShiftManage Development Log

COMP.4630 Mobile App Development I | Fall 2026 | Team 11

Updated December 6, 2026. This log retains the planning timeline from the November 8 proposal and the earlier documentation draft, and records implementation activity from dated GitHub commits and pull requests. Earlier weeks with no verified individual updates are marked as such rather than reconstructed as completed work. Team members should add their actual local work, meeting notes and challenges where records are incomplete.

Early entries are retrospective. Where a weekly plan is unavailable, next steps reflect the proposal timeline or follow-up needed as of December 6.

## Week of October 26 – November 1, 2026

- **Planning and contributions:** No dated team activity was available in the reviewed project records for this week. Individual contributions from Leo, Quang, Alexi and Kyle need confirmation.
- **Challenges:** Early planning and meeting records are incomplete.
- **Next steps:** Confirm the project idea, team responsibilities and timeline for the November 8 proposal. Add actual early planning notes if available.

## Week of November 2–8, 2026

- **Planning:** The November 8 proposal defined ShiftManage as a one-device restaurant employee and shift scheduler, with employee records, active/inactive status, a dashboard, daily schedules and local storage. Login, payroll, messaging and multi-device synchronization were outside the scope.
- **Team responsibilities:** Quang was assigned employee records; Alexi, employee status and dashboard; Kyle, scheduling; Leo, shared data, navigation and state. Individual proposal-writing contributions have not been separately verified.
- **Challenges:** The storage method had not yet been selected; shared data fields and scheduling rules needed coordination.
- **Next steps:** Attend the proposal approval meeting, agree on shared models and screen designs, then begin navigation and feature implementation after approval.

## Week of November 9–15, 2026

- **Planning:** The proposal scheduled instructor approval, scope review and initial screen/data design for this week. The actual approval meeting outcome and each member's project work are not documented in the reviewed repository.
- **Challenges:** No verified team implementation or meeting notes are available for this week.
- **Next steps:** Record actual approval/meeting details and any scope changes; begin employee forms, dashboard, schedule and storage work.

## Week of November 16–22, 2026

- **Planned work:** Quang — employee list/forms; Alexi — dashboard/status; Kyle — schedule/forms; Leo — storage/navigation. These are the proposal milestones, not verified completed work.
- **Contributions:** No dated team code or individual progress updates for this week were available in the reviewed GitHub history. Each member should confirm any local implementation or design work.
- **Challenges:** Actual progress, tests and blockers are not recorded for this week.
- **Next steps:** Coordinate the shared Employee and Shift models, finish feature operations and prepare integration tests.

## Week of November 23–29, 2026

- **Leo:** Initialized Android project ignore rules and opened [PR #1](https://github.com/vinhd-1/COMP4630-F26-Team11/pull/1) on November 29 with the proposal and documentation draft, including the team responsibilities and weekly log template. [Initial repository commit](https://github.com/vinhd-1/COMP4630-F26-Team11/commit/56a4388955fd02fb9c0b9105c80063d5f56f5b52).
- **Quang, Alexi and Kyle:** Individual activity for this week is not independently documented in the reviewed history; local contributions need confirmation.
- **Challenges:** The documentation branch did not yet contain the runnable app. Integration and feature tests remained unverified at this point.
- **Next steps:** Build the starter application, connect feature screens to shared data, collect teammate updates and test persistence/navigation.

## Week of November 30 – December 6, 2026

### November 30 — Initial implementation

- **Leo:** Created the runnable Java/XML Android starter, added View Binding and three-tab navigation, implemented the Employee model, SQLite storage and employee repository, employee list and validated add/edit form, and added the first-version README. [Starter](https://github.com/vinhd-1/COMP4630-F26-Team11/commit/3fe8081beed9aa98c7db8801b723db8236c9a760), [navigation](https://github.com/vinhd-1/COMP4630-F26-Team11/commit/1a479e7adf5707ba40b4ecf89eefe58ac2e878a7), [employee foundation](https://github.com/vinhd-1/COMP4630-F26-Team11/commit/1d75964fbd03c5eb8694669212144dad555d9c8b).

### December 4–5 — Feature development

- **Quang:** Implemented employee removal with a confirmation dialog, added an initial Honor Statement, and implemented real-time employee name search. [Removal](https://github.com/vinhd-1/COMP4630-F26-Team11/commit/09f2c9929dad10665d91f8fe858c82e619e80b76), [Honor Statement](https://github.com/vinhd-1/COMP4630-F26-Team11/commit/4886f674d73e495633fc4885909c3eceb2722c96), [search](https://github.com/vinhd-1/COMP4630-F26-Team11/commit/5887a7372bd74b5b317e40ecb36796a249ff95cb).
- **Kyle:** Implemented the date-based schedule, shift creation/editing/deletion, active employee selection, same-day time validation, Shift model, Room database, DAO, repository and schedule ViewModel. [Scheduling commit](https://github.com/vinhd-1/COMP4630-F26-Team11/commit/dcf831972d419ba39ece403db279428cfdda39fd).
- **Alexi:** Implemented total/active/inactive dashboard counts, status filters, status-specific empty states, and an Activity-scoped ViewModel with LiveData and SavedStateHandle. Integrated Leo's foundation and dashboard features into `main`. [PR #2](https://github.com/vinhd-1/COMP4630-F26-Team11/pull/2), [PR #3](https://github.com/vinhd-1/COMP4630-F26-Team11/pull/3).

### December 6 — Integration and testing

- **Alexi:** Merged Quang's and Kyle's branches, resolved shared string-resource conflicts and added protection against deleting an employee with linked shifts ([PR #4](https://github.com/vinhd-1/COMP4630-F26-Team11/pull/4)). Fixed toolbar Up navigation ([PR #5](https://github.com/vinhd-1/COMP4630-F26-Team11/pull/5)). Added today's shift list to the dashboard and prevented employee deactivation when future or ongoing shifts exist ([PR #6](https://github.com/vinhd-1/COMP4630-F26-Team11/pull/6)).
- **Reported validation:** PR #4 reports successful debug build, lint and emulator checks for search, active-only employee selection, time validation, shift CRUD, rotation, persistence and linked-shift removal protection. PR #5 reports successful build/lint and toolbar navigation tests. PR #6 reports successful build/lint/unit tests and emulator checks for today's shifts, refresh, deactivation restrictions, reassignment, reactivation and persistence. These are recorded teammate test results, not independently rerun for this log.
- **Challenges:** Integration required resolving `strings.xml` conflicts and coordinating two separate local data stores. Linked-shift deletion and deactivation checks were added to protect employee/shift consistency. Documentation still required synchronization with the integrated app. Safe Args is not yet applied in the app module; source headers and the team-specific Honor Statement need review.
- **Next steps:** Review the updated README and log; confirm all members' earlier weekly contributions; complete final compliance checks; test clean checkout, app switching, rotation and two screen sizes; prepare presentation/report and matching ZIP/APK. Optional extra-credit features (including overlapping shift detection) should only be recorded as completed after implementation and testing.

## Week of December 7–10, 2026

### December 7 — Documentation and Navigation Upgrades

- **Documentation:** Completed remaining source code documentation requirements (Manifest/XML headers, formal Javadocs) and preserved the team Honor Statement and external references (PR #10).
- **Leo:** Implemented Java Navigation Safe Args for employee and shift screens, upgrading Navigation to version 2.9.6 while preserving the Java/XML codebase (PR #11). Validated Safe Args with 14 successful manual navigation tests, 5 regression tests, 2 unit tests, successful debug build, and clean lint results.

### December 10 — UI Polish and Final Polish

- **Leo:** Polished the application UI by applying a consistent gradient background and semi-transparent rounded cards to all forms, rosters, and the dashboard (PR #13). Replaced the default launcher icon with a custom adaptive app icon generated using IconKitchen (PR #14).
- **Documentation:** Updated the final README and DevelopmentLog to reflect the completed UI redesign, the custom app icon, and the final state of the integrated features. 
- **Next steps:** All members: final regression testing, demo rehearsal, individual contribution review, presentation and final report. Confirm the presentation session (December 8 or 10) and submit the presentation PDF at least one day beforehand. Complete the final repository, Android Studio ZIP, APK and report by December 10 at 11:59 PM. Each member: complete the individual peer evaluation by December 11 at 11:59 PM.

---

Documentation update drafted with ChatGPT assistance from the original proposal, previous development log and GitHub commit/PR history. All members should verify their contributions, add missing local work and follow the course's academic integrity and attribution requirements.
