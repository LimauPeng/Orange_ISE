Got it. Here are the updated **Sprint 3 Planning** and **Section J: Reflection** modules, adjusted to remove the manual path configurations since Gradle is handling your JUnit builds automatically.

---

# Sprint 3 Planning

## 1. Sprint Information

* **Sprint:** Sprint 3
* **Duration:** 18 May 2026 – 31 May 2026
* **Status:** Intensive Development & Testing

---

## 2. Sprint Goal

Because no production code was written in previous sprints, the goal of Sprint 3 is to build the entire EpicArena system from scratch. We will code all features, use Gradle to compile and run our JUnit test suites, fix integration bugs, and merge everything into a working final product before the submission deadline.

---

## 3. Selected Tasks

| Task ID | Branch Name | Task Description | Responsible Member | Estimated Hours |
| --- | --- | --- | --- | --- |
| **SP3-01** | `feature/player-registration` | Code player registration features | Tania | 5 hrs |
| **SP3-02** | `feature/match-scheduling` | Code match scheduling features | Tania | 5 hrs |
| **SP3-03** | `feature/match-results` | Code match scoring features | Rouyi | 4 hrs |
| **SP3-04** | `feature/leaderboard` | Code leaderboard sorting logic | Rouyi | 4 hrs |
| **SP3-05** | `feature/view-matches` | Code match history displays | Meimei | 4 hrs |
| **SP3-06** | `feature/error-handling` | Code input validation checks | Meimei | 3 hrs |
| **SP3-07** | `testing/player-tests` | Write JUnit tests for players | Serenity | 4 hrs |
| **SP3-08** | `testing/match-tests` | Write JUnit tests for matches | Serenity | 4 hrs |
| **SP3-09** | `testing/system-tests` | Run Gradle test builds & fix bugs | Serenity | 3 hrs |
| **SP3-10** | `main` | Review and merge all branches | All Members | 2 hrs |

---

## 4. Git Workflow Plan

* Everyone codes independently on their specific feature branch to save time.
* Drop quick status alerts in the **WhatsApp** group before opening a Pull Request.
* Serenity reviews the code and runs the Gradle test pipeline before merging changes into `Main`.
* If a merge conflict happens, fix it immediately over WhatsApp text coordination.

---

## 5. Current Progress

At the start of Sprint 3, there is **zero working production code** due to severe time constraints in Sprints 1 and 2. Only the documentation tables, module outlines, and repository folders are ready. **All coding and testing tasks are starting from scratch right now.**

---

## 6. Planned Deliverables

* Complete Java console application that runs without crashing.
* Working registration, scheduling, scoring, and leaderboard modules.
* 15 automated JUnit tests passing via Gradle.
* Cleaned-up, refactored methods with all duplicate loops removed.
* All branches successfully merged into a stable `Main` branch.

---

## 7. Risks and Concerns

| Risk | Simple Mitigation Strategy |
| --- | --- |
| **Extreme Time Pressure** (Due to the massive coding backlog) | Cut out non-essential feature ideas. Focus completely on the core requirement logic first. |
| **Code Clashes / Merge Conflicts** | Keep methods small and modular. Use WhatsApp to warn the team before merging major updates. |
| **Gradle Testing Suite Failures** | Ensure local test directories exactly match the standard Gradle build file expectations to prevent path crashes. |

---

## 8. Sprint Success Criteria

This final sprint is a success only if the app is fully coded, all 15 JUnit tests pass perfectly via Gradle task execution, and the finished software can be demonstrated with zero runtime crashes before the final assignment deadline.

---

## Section J: Reflection

### Project Experience Reflection

* **What Went Well:** Splitting the menu code from the data processing code worked great. It let us work on different files at the same time without breaking each other's work once we finally started coding.
* **Challenges & Resolution:** Our main challenge was **time constraints and schedule management**. Balancing this project alongside other heavy university modules made it hard to find time to meet up. We fixed this by moving away from live meetings and using a shared WhatsApp group instead to leave quick updates, alongside GitHub to assign clear, independent tasks.
* **Lessons Learned:** We learned that planning code structure early saves time later. Making shared helper methods meant we didn't have to waste time fixing duplicate bugs in different places.
* **Future Improvements:** Next time, we would set our own internal deadlines 3 days before the actual due date to give ourselves a safety buffer.

### Initial vs. Final Sprint Plan Comparison

Our initial plan was to spread the work evenly across all three sprints. In reality, **Sprint 1 and Sprint 2 ended up being mostly planning and setup, meaning very little actual code was completed early on**.

Because of this delay, the vast majority of our implementation, debugging, and JUnit testing got pushed into a high-pressure **Sprint 3**. To manage this bottleneck, we had to heavily re-prioritize our tasks and work intensely over weekends to get the features working and integrated together on time using Gradle to automate our test pipeline. This experience taught us that initial planning is rarely perfect, and leaving the bulk of execution for the final sprint removes any safety buffers for unexpected bugs.