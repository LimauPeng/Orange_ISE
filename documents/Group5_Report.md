# EpicArena Tournament Management System: Final Project Report


## Section A: Cover Page

* **Assessment Name:** CMDP2061 - Introduction to Software Engineering (ISE) Final Project
* **Group Name:** Group 5
* **Group Members & Student IDs:**
* Serenity Tenang Stanly Ampah (700054101) - *Leader, Match.java, testing, debugging, documentation*
* Tania Badar Shaikh (700048719) - *JUnit test cases, documentation*
* Lee Ruo Yi (700053859) - *PlayerManager.java & TournamentManager.java code, documentation*
* Yek Mei Mei (700053596) - *Main.java & Player.java code, debugging, documentation*



## Section B: Introduction

EpicArena is a command-line Java application built to manage esports tournaments. It allows users to register players, schedule matches, record scores, and view a live leaderboard.

### Tools Used

* **OS/Environment:** WSL (Ubuntu 24.04 LTS)
* **Language:** Java (OpenJDK 21)
* **Testing:** JUnit 5 Standalone Console Engine
* **Version Control:** Git & GitHub

### Key Learnings

We learned how to clean up duplicate code using the DRY (Don't Repeat Yourself) principle, how to use JUnit to catch edge-case bugs before they cause crashes, and how to use Git branches to collaborate without breaking each other's work.



## Section C: Module Descriptions

The system splits tasks across four core classes (`Player`, `Match`, `PlayerManager`, `TournamentManager`) and a controller (`Main`).

#### Module 1: `registerPlayer`

* **Purpose:** Checks if a username is valid and unique, then saves it.
* **Inputs:** `username` (String from user input)
* **Outputs:** `boolean` (true if successful, false if it fails). Prints success or error message.
* **Assumptions:** Spaces at the start and end of the input are removed beforehand.

#### Module 2: `findPlayerIndex` *(Refactored Helper)*

* **Purpose:** Searches the player array to find where a specific player is stored.
* **Inputs:** `username` (String)
* **Outputs:** `int` (the array index if found, or `-1` if the player doesn't exist).
* **Assumptions:** The system tracks the exact number of players registered.

#### Module 3: `addMatch`

* **Purpose:** Creates a new match fixture with a unique ID after checking that both players exist.
* **Inputs:** `playerManager` object, `username1` (String), `username2` (String)
* **Outputs:** `boolean` (true if scheduled, false if blocked). Prints the generated Match ID.
* **Assumptions:** The tournament can hold a maximum of 100 matches.

#### Module 4: `findMatch` *(Refactored Helper)*

* **Purpose:** Looks up a match using its unique text ID.
* **Inputs:** `matchId` (String)
* **Outputs:** `Match` object (returns the match if found, or `null` if missing).
* **Assumptions:** All match IDs start with the letter "M" (e.g., M001).

#### Module 5: `recordMatchResult`

* **Purpose:** Sets a match as complete, picks the winner, and updates player win/loss records.
* **Inputs:** `playerManager` object, `matchId` (String), `winnerUsername` (String)
* **Outputs:** `boolean` (true if successfully updated, false if error).
* **Assumptions:** The winner's name must match one of the two players who played in that match.

#### Module 6: `viewLeaderboard`

* **Purpose:** Sorts players by total wins (highest first) and displays a ranked leaderboard table.
* **Inputs:** `playerManager` object
* **Outputs:** Prints a formatted text table of rankings directly to the screen.
* **Assumptions:** If two players have identical stats, their order depends on who registered first.

#### Module 7: `viewAllMatches`

* **Purpose:** Displays all scheduled and completed matches.
* **Inputs:** The match list stored inside `TournamentManager`.
* **Outputs:** Prints a formatted table showing match ID, player 1, player 2, and status.
* **Assumptions:** The system already stores match records in the match array/list.



## Section D: Modularity

### Explanation of Modularity Principles

We focused on **High Cohesion** and **Low Coupling**. `Main.java` only handles user menus and screen prints. It hands off all data storage and math to `PlayerManager` and `TournamentManager`. Each method does exactly one job. Classes communicate by passing objects as parameters rather than using global variables. This keeps the code clean and easy to update later.

### Code Review Checklist

1. **Single Responsibility:** Does each method do only one specific job? (Yes)
2. **Encapsulation:** Are variables kept `private` to prevent unsafe external access? (Yes)
3. **Data Redundancy (DRY):** Is the code free of duplicate loops and hardcoded values? (Yes)
4. **Input Sanitization:** Does the program block empty or invalid inputs? (Yes)
5. **Identifier Clarity:** Are names clear and descriptive? (Yes)
6. **Resource Safety:** Does the code check array bounds to prevent crash errors? (Yes)

### Review and Refactor Log

| Checklist Item | Status | Findings & Refactoring Choices |
| --- | --- | --- |
| **3. Data Redundancy (DRY)** | **FIXED** | **Finding:** We had duplicate `for` loops all over the place just to look up names or IDs.<br>

<br>**Refactor:** Created `findPlayerIndex()` and `findMatch()`. Now we call these helpers instead of rewriting loops. |
| **4. Input Sanitization** | **FIXED** | **Finding:** `Main.java` repeated the exact same `if (input.isEmpty())` check in four different methods.<br>

<br>**Refactor:** Moved this into a single `validateRequiredInput()` method that everyone shares. |

![findPlayerIndex method screenshot](Sprint/images/findPlayerIndex.png)
![findMatch method screenshot](Sprint/images/findMatch.png)
![validateRequiredInput method screenshot](Sprint/images/validateRequiredInput.png)



## Section E: Black-Box Test Cases

### Testing Approach

We used **Equivalence Partitioning (EP)** to test split inputs into good categories (valid data) and bad categories (errors). We used **Boundary Value Analysis (BVA)** to test the exact character length limits (3 to 15 characters) allowed for usernames.

#### Equivalence Partitioning (EP)

| Test ID | Module | Category | Test Data | Expected Output |
| --- | --- | --- | --- | --- |
| **EP-01** | `registerPlayer` | Valid Input | username="Serenity5410" | Account registered successfully. |
| **EP-02** | `registerPlayer` | Empty String | username="   " | Error: Username cannot be empty. |
| **EP-03** | `registerPlayer` | Special Characters | username="Gamer!" | Error: Only letters and numbers allowed. |
| **EP-04** | `registerPlayer` | Duplicate Entry | username="Serenity5410" (twice) | Error: Username is already taken. |
| **EP-05** | `addMatch` | Valid Setup | user1="Ali", user2="Ben" | Match scheduled. ID: M001. |
| **EP-06** | `addMatch` | Same Player | user1="Ali", user2="Ali" | Error: Players must be different. |
| **EP-07** | `addMatch` | Unregistered Player | user1="Ali", user2="Ghost" | Error: Player does not exist. |

#### Boundary Value Analysis (BVA)

| Test ID | Module | Boundary Limit | Test Data | Expected Output |
| --- | --- | --- | --- | --- |
| **BVA-01** | `registerPlayer` | Exact Lower Limit (3 Chars) | username="Tan" | Registered successfully. |
| **BVA-02** | `registerPlayer` | Below Lower Limit (2 Chars) | username="Ta" | Error: Must be 3–15 characters. |
| **BVA-03** | `registerPlayer` | Exact Upper Limit (15 Chars) | username="UserFifteen1234" | Registered successfully. |
| **BVA-04** | `registerPlayer` | Above Upper Limit (16 Chars) | username="UserSixteen12345" | Error: Must be 3–15 characters. |



## Section F: White-Box Test Cases

### Testing Approach

White-box testing checks the paths inside our code branches (`if` statements and loops). We mapped out the paths for `findPlayerIndex` and `recordMatchResult` to ensure every line of code gets tested at least once.

#### Modules Selected

1. **`findPlayerIndex`**: Path 1 (Null/Empty input), Path 2 (Match found in loop), Path 3 (Loop finishes with no match).
2. **`recordMatchResult`**: Path 1 (Match ID not found), Path 2 (Match already completed), Path 3 (Winner name doesn't match participants), Path 4 (Success path updates stats).

#### White-Box Test Cases Table

| Test ID | Module | Path Covered | Test Data | Expected Output |
| --- | --- | --- | --- | --- |
| **WB-01** | `findPlayerIndex` | Path 1: Null check | username=null | Returns `-1` |
| **WB-02** | `findPlayerIndex` | Path 2: Match found | username="ali" (Stored: "Ali") | Returns index position (`0`) |
| **WB-03** | `findPlayerIndex` | Path 3: No match | username="Ghost" | Returns `-1` |
| **WB-04** | `recordMatchResult` | Path 1: Bad Match ID | matchId="M999", winner="Ali" | Error: Match ID not found. |
| **WB-05** | `recordMatchResult` | Path 2: Already done | matchId="M001" (Finished), winner="Ali" | Error: Results already recorded. |
| **WB-06** | `recordMatchResult` | Path 3: Wrong player | matchId="M001", winner="Charlie" | Error: Player not in match. |
| **WB-07** | `recordMatchResult` | Path 4: Success path | matchId="M001", winner="Ali" | Returns true, updates score stats. |


## Section G: Test Implementation

### How to Run the JUnit Tests inside WSL

# 1. Compile everything
javac -cp .:lib/junit-platform-console-standalone.jar Code/*.java test/*.java

# 2. Run the tests
java -jar lib/junit-platform-console-standalone.jar --class-path . --scan-class-path



### Test Results Summary Table

| Test Suite Class | Tests Run | Passed | Failed | Success Rate |
| --- | --- | --- | --- | --- |
| `PlayerManagerTest` | 8 | 8 | 0 | 100% |
| `TournamentManagerTest` | 7 | 7 | 0 | 100% |
| **Total Pipeline** | **15** | **15** | **0** | **100%** |

### Fixes and Adjustments

Our initial duplicate-username test failed because the lookup logic used `.equals()`. This allowed `"ali"` and `"Ali"` to be registered as separate players. We fixed this by changing the code to use `.equalsIgnoreCase()`. Now, case-insensitive duplicates are blocked properly, and all 15 tests pass.

*(Note: Paste your terminal JUnit success screenshot here!)*



## Section H: Version Control

### Version Control Strategy

We used Git to collaborate safely. Our production code stayed safe on the `Main` branch. Every team member created separate feature branches (like `feature/player-registration`) to do their work. Once local code passed testing, we used Pull Requests to merge them back into `Main`.

### Git Commit History
![Terminal screenshot of git log showing recent commits](images/git-history.png)

### Git Branch Structure
![Terminal screenshot of git branch graph showing feature branches and merges](images/git-branches.png)



## Section I: Ethics and Professionalism

### 7.1 Task A: Ethical Issues

1. **Flawed Leaderboards:** If a sorting bug shows the wrong winner during a real-cash prize tournament, the real winner loses money. This opens EpicArena up to lawsuits.
2. **No Security Logs:** The app doesn't log administrative changes. A corrupt tournament organizer could manually change win/loss numbers to steal prize pools with no trail left behind.
3. **Hardcoded Array Limits:** The app crashes at 101 entries due to static arrays (max 100). If the system crashes during a live, high-stakes final, sponsors and players lose money immediately.

### 7.2 Task B: Applying Guidelines (IEEE-CS Code of Ethics)

1. **Principle 1.03 & 3.03 (Public Interest & Product Standards):** We must refactor our code to use dynamic lists (`ArrayList`) instead of fixed arrays to prevent system crashes. Code must pass automated testing before deployment to protect user investments.
2. **Principle 2.06 & 6.01 (Honesty & Profession Integrity):** We must build an automated, un-editable action log file. Every time an admin registers a score or changing ranking stats, it must save an entry showing who did it. This keeps the tournament platform fair and honest.



## Section J: Reflection

### Project Experience Reflection

* **What Went Well:** Splitting the menu code from the data processing code worked great. It let us work on different files at the same time without breaking each other's work once we finally started coding.
* **Challenges & Resolution:** Our main challenge was **time constraints and schedule management**. Balancing this project alongside other heavy university modules made it hard to find time to meet up. We fixed this by moving away from live meetings and using a shared WhatsApp group instead to leave quick updates, alongside GitHub to assign clear, independent tasks.
* **Lessons Learned:** We learned that planning code structure early saves time later. Making shared helper methods meant we didn't have to waste time fixing duplicate bugs in different places.
* **Future Improvements:** Next time, we would set our own internal deadlines 3 days before the actual due date to give ourselves a safety buffer.

### Initial vs. Final Sprint Plan Comparison

Our initial plan was to spread the work evenly across all three sprints. In reality, **Sprint 1 and Sprint 2 ended up being mostly planning and setup, meaning very little actual code was completed early on**.

Because of this delay, the vast majority of our implementation, debugging, and JUnit testing got pushed into a high-pressure **Sprint 3**. To manage this bottleneck, we had to heavily re-prioritize our tasks and work intensely over weekends to get the features working and integrated together on time. This experience taught us that initial planning is rarely perfect, and leaving the bulk of execution for the final sprint removes any safety buffers for unexpected bugs.