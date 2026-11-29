# ShiftManage development log

COMP.4630 · Team 11 · Updated November 29, 2026

This log covers the [November 8 proposal](./ShiftManage_Project_Proposal.pdf), the [team setup pull request](https://github.com/vinhd-1/COMP4630-F26-Team11/pull/1), and dated coursework relevant to Leo's navigation and state work. A plan from the proposal identifies what was scheduled. Each owner can add what actually happened, including work done locally.

## Week of October 26–November 1

**Team update pending.** All four members should check their messages or notes for this week. Add any project ideas discussed, decisions reached, who contributed, any difficulty, and the next step agreed at the time. The first dated project document available for this log is the November 8 proposal.

## Week of November 2–8

**Project planning.** The November 8 proposal describes one manager scheduling restaurant staff on one device. It specifies that inactive employees cannot receive new shifts, and that linked shifts must be handled before an employee can be removed. It also assigns the employee records work to Quang, status and dashboard to Alexi, scheduling to Kyle, and data and navigation to Leo. Individual drafting contributions still need confirmation.

**Open decision and next steps.** The proposal leaves the local storage method open until the team reviews the course persistence options. For the following week it schedules an approval meeting, agreement on shared data structures and screen sketches, and navigation setup after approval.

**Leo's related coursework.** On November 2, Leo committed five fragments, a toolbar, and bottom navigation for HW06, followed by the Lights Out homework commit on November 3. The navigation setup is a reference for connecting ShiftManage's three tabs. [HW06 navigation commit](https://github.com/LeoQDang98-code/COMP4630-F2026/commit/b6f445d0962491ee2549cd33632f5bd7933f941c)

## Week of November 9–15

**Team update pending.** The proposal scheduled approval and screen-design work this week. The team still needs to record the meeting outcome, any scope changes, individual contributions, and blockers. The next scheduled work was employee forms, the dashboard, schedule screens, and the start of local storage.

**Leo's related coursework.** Leo committed Lecture 19 on November 9. His November 13 Lecture 20 commit changed GameFragment, GameViewModel, and MainActivity in the class exercise. This gives him a concrete example for deciding which ShiftManage screen state belongs in a ViewModel. [Lecture 20 commit](https://github.com/LeoQDang98-code/COMP4630-F2026/commit/7f6f94d83b315dfe5d9532c410cca7ef901e66b6)

## Week of November 16–22

**Team update pending.** Quang (employee forms), Alexi (dashboard and status), Kyle (schedule and shift form), and Leo (storage and navigation) should each record what they worked on, what they tested, and any obstacle. The proposal lists these as milestones. Implementation and test results for this week still need confirmation.

**Plan for the following week.** Finish shift operations and employee status rules, connect screens to shared storage, and test an employee-to-shift workflow.

## Week of November 23–29

**Completed.** On November 29, Leo initialized the team repository with Android ignore rules and opened PR #1 with the proposal, README, and first weekly log template. The README records each member's assigned work. Quang, Alexi, and Kyle's individual progress for this week still needs their input. [Setup pull request](https://github.com/vinhd-1/COMP4630-F26-Team11/pull/1)

**Integration blocker.** The reviewed team branch contains documentation and Git setup. It has no Android Studio project to build, so the proposed employee-to-shift workflow and state recovery tests are still unverified.

**Next steps.** Review the setup PR, collect any app work already on teammates' machines, and agree on the shared Employee and Shift fields before connecting screens. Once a team build is available, create an employee and shift, relaunch the app to check persistence, and rotate a partially filled form to check state recovery. Record the build and test results in the next weekly entry.
