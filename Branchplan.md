# Branch Plan

## 1. Introduction

This document explains the branch strategy used for the EpicArena Tournament Management System project. The team will use Git and GitHub to manage code, documents, testing, and collaboration throughout all sprints.

---

## 2. Main Branches

| Branch Name | Purpose |
|-------------|---------|
| main | Stores the final stable version of the project |
| develop | Used to combine completed features before merging into main |

---

## 3. Feature Branches

| Branch Name | Purpose | Responsible Member |
|-------------|---------|-------------------|
| feature/player-registration | Register player feature | Member 1 |
| feature/match-scheduling | Schedule matches feature | Member 2 |
| feature/match-results | Record match results | Member 2 |
| feature/leaderboard | Leaderboard display and sorting | Member 3 |
| feature/view-matches | Display all matches | Member 3 |
| feature/error-handling | Handle invalid input and errors | Member 4 |

---

## 4. Testing Branches

| Branch Name | Purpose | Responsible Member |
|-------------|---------|-------------------|
| testing/player-tests | JUnit tests for player features | Member 4 |
| testing/match-tests | JUnit tests for match features | Member 4 |
| testing/system-tests | Final system testing | All Members |

---

## 5. Documentation Branches

| Branch Name | Purpose |
|-------------|---------|
| docs/sprint-planning | Sprint Planning documents |
| docs/mom | Minutes of Meeting (MoM) |
| docs/sprint-review | Sprint Review documents |
| docs/final-report | Final group report |

---

## 6. Merge Strategy

- Members will develop features in separate branches.
- Completed features will first be merged into `develop`.
- Only tested and stable work will be merged into `main`.
- Direct commits to `main` are not allowed.

---

## 7. Commit Strategy

The team will:
- Commit work regularly
- Use meaningful commit messages
- Avoid vague messages like:
  - "update"
  - "done"
  - "fix"

Examples of good commit messages:
- Add player registration feature
- Create Sprint 1 Planning document
- Fix duplicate username validation

---

## 8. Additional Notes

- All code will be stored in the `code/` folder.
- All Agile documents will be stored in the `documents/` folder.
- Branches will be deleted after merging if no longer needed.
