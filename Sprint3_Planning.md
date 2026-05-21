# Sprint 3 Planning

## Sprint Information

* Sprint: Sprint 3
* Duration: 18 May 2026 – 31 May 2026

---

# Sprint Goal

The goal of Sprint 3 is to complete the implementation of the EpicArena tournament management system, integrate all core features together, and begin testing using JUnit.

The team will focus on completing the Java console application functionality while improving code quality, modularity, and Git collaboration practices.

---

# Selected Tasks

# Sprint 3 Task Distribution

| Task ID | Branch Name                 | Task Description                                  | Responsible Member | Estimated Hours |
| ------- | --------------------------- | ------------------------------------------------- | ------------------ | --------------- |
| SP3-01  | feature/player-registration | Implement player registration feature             | Tania              | 5 hrs           |
| SP3-02  | feature/match-scheduling    | Implement match scheduling feature                | Tania              | 5 hrs           |
| SP3-03  | feature/match-results       | Implement recording of match results              | Rouyi              | 4 hrs           |
| SP3-04  | feature/leaderboard         | Implement leaderboard display and sorting         | Rouyi              | 4 hrs           |
| SP3-05  | feature/view-matches        | Implement viewing all scheduled/completed matches | Meimei             | 4 hrs           |
| SP3-06  | feature/error-handling      | Handle invalid inputs and system errors           | Meimei             | 3 hrs           |
| SP3-07  | testing/player-tests        | Create JUnit tests for player-related modules     | Serenity           | 4 hrs           |
| SP3-08  | testing/match-tests         | Create JUnit tests for match-related modules      | Serenity           | 4 hrs           |
| SP3-09  | testing/system-tests        | Perform final integration and system testing      | Serenity           | 3 hrs           |
| SP3-10  | main                        | Merge reviewed features into main branch          | All Members        | 2 hrs           |

---

# Git Workflow Plan

* Each member will work on their assigned feature branch separately.
* Features will only be merged into the `main` branch after testing and review.
* Testing branches will be used to implement and verify JUnit test cases.
* Merge conflicts will be discussed during team meetings before integration.
* The `main` branch will always contain the most stable working version of the project.


---

# Current Progress

At the beginning of Sprint 3, the team has already:

* Completed most planning and documentation tasks
* Designed the system modules and repository structure
* Prepared the testing approach and Git workflow
* Started implementing several Java classes and methods

Current implementation work is ongoing for:

* Player management
* Match scheduling
* Main menu integration
* Input validation

---

# Planned Deliverables

* Fully functional Java console application
* Integrated tournament management features
* Initial JUnit testing implementation
* Refactored and reviewed code
* Updated project documentation
* Completed Git branches merged into main

---

# Risks and Concerns

| Risk                                      | Mitigation                                                         |
| ----------------------------------------- | ------------------------------------------------------------------ |
| Integration conflicts between branches    | Merge regularly and communicate changes clearly                    |
| Bugs appearing during feature integration | Perform continuous testing after each feature implementation       |
| Time pressure near submission week        | Prioritise core functionality first before additional improvements |
| Incomplete JUnit knowledge                | Use simple test cases first and expand gradually                   |

---

# Sprint Success Criteria

Sprint 3 will be considered successful if:

* All core features are implemented and functional
* The application runs without major errors
* JUnit tests are implemented for key modules
* Git commits and branch usage are properly maintained
* Most backlog tasks are moved to “Done” on the Kanban board
