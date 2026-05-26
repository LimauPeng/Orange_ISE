Here is the direct and simplified **Sprint 3 Review**. It shows that the team worked intensely to finish 100% of the coding, integration, and Gradle automated testing, leaving only the final paperwork to wrap up the project.

---

# Sprint 3 Review

## 1. Sprint Information

* **Sprint:** Sprint 3
* **Duration:** 18 May 2026 – 31 May 2026
* **Status:** Completed

---

## 2. What Was Completed

* **Core Java Coding:** Written and finalized all classes (`Player`, `Match`, `PlayerManager`, `TournamentManager`, `Main`).
* **Feature Integration:** Successfully tied all player registration, match scheduling, scoring, and leaderboard logic together into a single running console application.
* **Automated Testing:** Implemented all 15 JUnit test cases and ran them successfully using Gradle.
* **Code Refactoring:** Performed code reviews to remove duplicate loops and centralized inputs into shared helper methods (`findPlayerIndex`, `findMatch`).
* **Git Clean-up:** Reviewed, approved, and merged all individual feature and testing branches into the `Main` branch.

---

## 3. What Was NOT Completed

* **Nothing (0 Remaining Coding Tasks):** All technical modules, testing code, and feature requirements are 100% complete.
* *Note: The only remaining tasks are assembling the final report pages and submitting the project files.*

---

## 4. Demonstration Summary

At the end of Sprint 3, the EpicArena system is fully operational. The application successfully boots up a command-line interface, allows full player registration with boundary validations, schedules non-duplicate matches, records results to update player statistics, and prints a dynamically sorted leaderboard.

All 15 JUnit test cases compile and pass perfectly through Gradle with a 100% success rate.

---

## 5. Issues Encountered

* **High-Pressure Workload:** Because coding was delayed until this sprint, the team had to compress all development into a tight, intense window.
* **Integration Bugs:** Capitalization differences initially allowed duplicate user profiles (e.g., `"ali"` vs `"Ali"`). We quickly caught this during testing and updated our search helper to use `.equalsIgnoreCase()`.

---

## 6. Improvements for Future Projects

* **Avoid Backlog Piling:** Never push the entirety of development tasks to the final sprint. Future milestones should require a working skeleton code by Sprint 1.
* **Keep Code Modular:** Relying on independent helper methods early on made it incredibly easy to fix bugs quickly when under tight deadlines.

---

## 7. Kanban Board Summary

### Overall Progress

The team successfully cleared the entire development backlog. All feature branches, exception-handling blocks, and testing scripts have been moved out of "In Progress" and placed securely into the **"Done"** column.

### Tasks Completed vs Remaining

* **Completed:** All code development, JUnit test setup, Gradle test execution, refactoring, and Git merging.
* **Remaining:** Polishing the final report document and submitting.

### Kanban Board Status
![Jira Kanban Board End of Sprint 3](images/Kanban_Sprint3.png)