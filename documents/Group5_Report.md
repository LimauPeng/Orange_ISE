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
* **Testing:** JUnit 4 with Gradle test runner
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

Our system applies modularity by separating the program into different classes with clear responsibilities. `Main.java` handles the menu, user input, and screen interaction. `PlayerManager.java` manages player registration, player searching, and leaderboard display. `TournamentManager.java` manages match scheduling, match searching, match results, and match display. `Player.java` stores player details, while `Match.java` stores match details.

This structure improves **high cohesion** because each class focuses on one main area of responsibility. It also improves **low coupling** because the classes communicate through method calls and parameters instead of directly changing each other's internal data. Most fields are kept private, so the data is protected and updated through methods. Helper methods such as `findPlayerIndex()`, `findMatch()`, and `validateRequiredInput()` were also used to reduce repeated code and make the program easier to maintain.

### Code Review Checklist

| No. | Checklist Question                                              | Result | Comment                                                                                                                                                                                                                   |
| --- | --------------------------------------------------------------- | ------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| 1   | Does each method do only one specific job?                      | Yes    | Most methods have one clear purpose, such as registering players, adding matches, recording results, or displaying records.                                                                                               |
| 2   | Are variables kept `private` to prevent unsafe external access? | Yes    | The main data fields in `Player`, `Match`, `PlayerManager`, and `TournamentManager` are private and accessed through methods.                                                                                             |
| 3   | Is the code free of duplicate loops and hardcoded values?       | No     | The original code had repeated search logic and still has some hardcoded limits such as username length and maximum array size. This was improved by adding helper methods such as `findPlayerIndex()` and `findMatch()`. |
| 4   | Does the program block empty or invalid inputs in all parts?    | No     | Some validation already existed, but input checking was not fully consistent in every part of the program. This was improved by using `validateRequiredInput()` and validation checks in `registerPlayer()`.              |
| 5   | Are method and variable names clear and descriptive?            | Yes    | Names such as `registerPlayer`, `addMatch`, `recordMatchResult`, `viewAllMatches`, and `viewLeaderboard` clearly show the purpose of each method.                                                                         |
| 6   | Does the code check array limits to prevent crash errors?       | Yes    | The code checks the player limit and match limit before adding new players or matches.                                                                                                                                    |

### Code Review Result by Module

| Module / Class            | Result       | Comment                                                                                                                                                                                                                     |
| ------------------------- | ------------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `Player`                  | Pass         | The class stores player information such as username, wins, and losses. Its fields are private and updated using methods.                                                                                                   |
| `Match`                   | Pass         | The class stores match information such as match ID, player names, status, and winner. It keeps match-related logic in one place.                                                                                           |
| `registerPlayer()`        | Pass         | The method checks empty usernames, username length, special characters, duplicate usernames, and player limit before registering a player.                                                                                  |
| `findPlayerIndex()`       | Pass         | This helper method reduces duplicate search loops by placing player searching logic in one reusable method.                                                                                                                 |
| `playerExists()`          | Pass         | This method reuses `findPlayerIndex()` instead of repeating player search logic.                                                                                                                                            |
| `getPlayerAt()`           | Pass         | This method reuses `findPlayerIndex()` to return the correct player object or `null` if the player does not exist.                                                                                                          |
| `addMatch()`              | Partial Pass | The method checks whether both players exist, whether the players are different, whether the match already exists, and whether the match list is full. However, it still depends on valid input being passed from the menu. |
| `findMatch()`             | Pass         | This helper method reduces repeated match searching code by using one reusable method to find a match by match ID.                                                                                                          |
| `recordMatchResult()`     | Partial Pass | The method checks invalid match ID, completed match, and invalid winner before updating scores. However, it still depends on the menu to block some empty input cases.                                                      |
| `viewAllMatches()`        | Pass         | The method displays pending and completed matches clearly and handles the case where no matches exist.                                                                                                                      |
| `viewLeaderboard()`       | Pass         | The method sorts players by wins and losses and displays the leaderboard clearly.                                                                                                                                           |
| `validateRequiredInput()` | Pass         | This helper method reduces repeated empty input checks in `Main.java` and improves input validation consistency.                                                                                                            |

### Review and Refactor Log

| Checklist Item           | Status   | Findings and Refactoring Choices                                                                                                                                                                                                                                                                                                                                                                                                                   |
| ------------------------ | -------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| 3. Data Redundancy (DRY) | Fixed    | The original code had repeated searching logic for players and matches. To improve this, `findPlayerIndex()` was created in `PlayerManager.java` and `findMatch()` was created in `TournamentManager.java`. These helper methods allow other methods to reuse the same search logic instead of writing similar loops repeatedly.                                                                                                                   |
| 4. Input Sanitization    | Improved | The original input checking was not fully consistent. To improve this, `validateRequiredInput()` was added in `Main.java` to block empty input before calling the manager methods. The `registerPlayer()` method also checks empty usernames, username length, invalid characters, duplicate usernames, and player array limits. This improves input safety, although some manager methods still depend on valid input being passed from the menu. |

### Refactoring Evidence

The screenshots below show the helper methods that were added or used to improve modularity, reduce repeated code, and improve input validation.

![findPlayerIndex helper method screenshot](Sprint/images/findPlayerIndex.png)

![findMatch helper method screenshot](Sprint/images/findMatch.png)

![validateRequiredInput helper method screenshot](Sprint/images/validateRequiredInput.png)

### Explanation of Why the Refactoring Is Better

The refactoring makes the program easier to read, test, and maintain. Before refactoring, similar searching and checking logic could appear in multiple places. This made the code longer and increased the risk of fixing one part but forgetting another part. After refactoring, player searching is handled by `findPlayerIndex()`, match searching is handled by `findMatch()`, and empty input checking is handled by `validateRequiredInput()`.

This improves reuse because the same helper methods can be called by different parts of the system. It also improves cohesion because each helper method has one clear purpose. The code is now easier to update because future changes only need to be made in one method instead of many repeated sections.



## Section E: Black-Box Test Cases

### Testing Approach

We used **Equivalence Partitioning (EP)** to divide the inputs into valid and invalid groups. This helps us test whether the system accepts correct data and rejects incorrect data. We used **Boundary Value Analysis (BVA)** mainly for username length because usernames must follow a minimum and maximum length rule.

The test data includes student last names and the last four digits of student IDs, such as `Lee3859` and `Ampah4101`.

### Equivalence Partitioning (EP)

| Test ID   | Module              | Category                                     | Test Data                                                    | Expected Output                                                                   |
| --------- | ------------------- | -------------------------------------------- | ------------------------------------------------------------ | --------------------------------------------------------------------------------- |
| **EP-01** | `registerPlayer`    | Valid username                               | username = `"Lee3859"`                                       | Player is registered successfully.                                                |
| **EP-02** | `registerPlayer`    | Valid username using last name and ID digits | username = `"Ampah4101"`                                     | Player is registered successfully.                                                |
| **EP-03** | `registerPlayer`    | Empty username                               | username = `""`                                              | Error message is displayed because username cannot be empty.                      |
| **EP-04** | `registerPlayer`    | Invalid symbol                               | username = `"Gamer!"`                                        | Error message is displayed because username can only contain letters and numbers. |
| **EP-05** | `registerPlayer`    | Duplicate username                           | username = `"Lee3859"` registered twice                      | Error message is displayed because the username is already taken.                 |
| **EP-06** | `playerExists`      | Existing player                              | stored username = `"Lee3859"`, search username = `"Lee3859"` | Returns `true`.                                                                   |
| **EP-07** | `playerExists`      | Non-existing player                          | search username = `"Ghost"`                                  | Returns `false`.                                                                  |
| **EP-08** | `addMatch`          | Valid match                                  | player1 = `"Lee3859"`, player2 = `"Ampah4101"`               | Match is scheduled successfully with match ID `M001`.                             |
| **EP-09** | `addMatch`          | Same player selected                         | player1 = `"Lee3859"`, player2 = `"Lee3859"`                 | Error message is displayed because players must be different.                     |
| **EP-10** | `addMatch`          | Unregistered player                          | player1 = `"Lee3859"`, player2 = `"Ghost"`                   | Error message is displayed because one or both players are not registered.        |
| **EP-11** | `addMatch`          | Duplicate pending match                      | `Lee3859` vs `Ampah4101`, then `Ampah4101` vs `Lee3859`      | Error message is displayed because the match is already scheduled.                |
| **EP-12** | `recordMatchResult` | Valid result                                 | matchId = `"M001"`, winner = `"Lee3859"`                     | Result is recorded. Winner gains 1 win and loser gains 1 loss.                    |
| **EP-13** | `recordMatchResult` | Invalid match ID                             | matchId = `"M999"`, winner = `"Lee3859"`                     | Error message is displayed because the match ID is not found.                     |
| **EP-14** | `recordMatchResult` | Winner not in match                          | matchId = `"M001"`, winner = `"Promity"`                     | Error message is displayed because the winner is not one of the match players.    |
| **EP-15** | `recordMatchResult` | Result recorded twice                        | Record result for `M001` two times                           | Error message is displayed because the result has already been recorded.          |
| **EP-16** | `viewAllMatches`    | No matches                                   | No match has been scheduled                                  | The system displays that there are no matches found.                              |
| **EP-17** | `viewAllMatches`    | Match exists                                 | One pending match exists                                     | The system displays match ID, player 1, player 2, and pending status.             |
| **EP-18** | `viewLeaderboard`   | No players                                   | No registered players                                        | The system displays that no players are registered.                               |
| **EP-19** | `viewLeaderboard`   | Players with results                         | `Lee3859` beats `Ampah4101`                                  | The system displays the leaderboard with player names, wins, and losses.          |
| **EP-20** | `viewLeaderboard`   | Same wins but different losses               | Player A has 2 wins 0 losses, Player B has 2 wins 1 loss     | Player A is ranked higher because they have fewer losses.                         |

### Boundary Value Analysis (BVA)

| Test ID    | Module              | Boundary Limit                          | Test Data                                           | Expected Output                                                                  |
| ---------- | ------------------- | --------------------------------------- | --------------------------------------------------- | -------------------------------------------------------------------------------- |
| **BVA-01** | `registerPlayer`    | Exact lower limit, 3 characters         | username = `"Lee"`                                  | Player is registered successfully.                                               |
| **BVA-02** | `registerPlayer`    | Below lower limit, 2 characters         | username = `"Li"`                                   | Error message is displayed because username must be between 3 and 15 characters. |
| **BVA-03** | `registerPlayer`    | Exact upper limit, 15 characters        | username = `"TaniaShaikh1234"`                      | Player is registered successfully.                                               |
| **BVA-04** | `registerPlayer`    | Above upper limit, 16 characters        | username = `"TaniaShaikh12345"`                     | Error message is displayed because username must be between 3 and 15 characters. |
| **BVA-05** | `addMatch`          | Minimum valid registered players        | 2 registered players: `"Lee3859"` and `"Ampah4101"` | Match can be scheduled successfully.                                             |
| **BVA-06** | `addMatch`          | Below minimum players                   | Only 1 registered player: `"Lee3859"`               | Match cannot be scheduled because two different registered players are required. |
| **BVA-07** | `recordMatchResult` | First valid match ID                    | matchId = `"M001"`, winner = `"Lee3859"`            | Result is recorded successfully.                                                 |
| **BVA-08** | `recordMatchResult` | Invalid match ID outside existing range | matchId = `"M000"` or `"M999"`                      | Error message is displayed because the match ID is not found.                    |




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

The JUnit test file is saved inside the `Code/test/` folder as `SystemJUnitTest.java`. The test suite uses JUnit 4 and a Gradle test runner. The tests were written to check player registration, match scheduling, match result recording, leaderboard display, and match display.

To run the test code in WSL, use the following commands:

```bash
cd Code/test
chmod +x unittest
chmod +x buildsystem/gradlew
sh unittest
```

### Test Results Summary Table

| Test Suite Class  | Tests Run | Passed | Failed | Success Rate |
| ----------------- | --------- | ------ | ------ | ------------ |
| `SystemJUnitTest` | 25        | 25     | 0      | 100%         |

### Test Summary Table

| Module Name         | BB: EP Design | BB: BVA Design | WB Design | EP Tests Code       | BVA Tests Run       | WB Tests Run        |
| ------------------- | ------------- | -------------- | --------- | ------------------- | ------------------- | ------------------- |
| `Player`            | Done          | Not done       | Done      | Implemented and run | Not implemented     | Implemented and run |
| `registerPlayer`    | Done          | Done           | Done      | Implemented and run | Implemented and run | Implemented and run |
| `playerExists`      | Done          | Not done       | Done      | Implemented and run | Not implemented     | Implemented and run |
| `Match`             | Done          | Not done       | Done      | Implemented and run | Not implemented     | Implemented and run |
| `addMatch`          | Done          | Done           | Done      | Implemented and run | Implemented and run | Implemented and run |
| `recordMatchResult` | Done          | Done           | Done      | Implemented and run | Implemented and run | Implemented and run |
| `viewAllMatches`    | Done          | Not done       | Not done  | Implemented and run | Not implemented     | Not implemented     |
| `viewLeaderboard`   | Done          | Not done       | Done      | Implemented and run | Not implemented     | Implemented and run |

### JUnit Test Result Screenshot

![JUnit test result screenshot](Sprint/images/junit-result.png)

### Discussion of Test Results

All JUnit tests passed successfully. The tests covered different parts of the system, including valid input, invalid input, duplicate usernames, same-player matches, invalid match IDs, completed match results, and leaderboard ranking. This shows that the main features of the EpicArena Tournament Management System worked as expected.

The tests also helped us confirm that the system handles errors without crashing. For example, invalid usernames were rejected, duplicate usernames were blocked, unregistered players could not be scheduled into matches, and match results could not be recorded twice.

### Fixes and Adjustments

During testing, the duplicate username test showed that usernames with different letter cases could be treated as different players. For example, `"Ali"` and `"ali"` could be accepted as separate usernames if normal `.equals()` comparison was used. This was fixed by using `.equalsIgnoreCase()` in the player searching logic.

Some tests also required checking match data without directly accessing private fields. To support this while still keeping encapsulation, getter methods such as `getMatchCount()` and `getMatchAt()` were added to `TournamentManager`. This allowed the test cases to check match results properly while keeping the match array private.



## Section H: Version Control

### Version Control Strategy

We used Git to collaborate safely. Our production code stayed safe on the `Main` branch. Every team member created separate feature branches (like `feature/player-registration`) to do their work. Once local code passed testing, we used Pull Requests to merge them back into `Main`.

![Terminal screenshot of git log showing recent commits](Sprint/images/git-history.png)

![Terminal screenshot of git branch graph showing feature branches and merges](Sprint/images/git-branches.png)



## Section I: Ethics and Professionalism

### 7.1 Task A: Ethical Issues

#### 1. Incorrect Leaderboard and Unfair Prize Distribution

One ethical issue is the possibility of an incorrect leaderboard. EpicArena may be used for tournaments with real cash prizes in the future. If the sorting logic has an error, the leaderboard may rank the wrong player as the winner. For example, a player with more wins may be placed below another player because the system does not sort wins and losses correctly.

This can cause serious harm because the real winner may lose prize money, ranking points, or public recognition. It can also damage the trust between players and EpicArena. Players may feel that the system is unfair, even if the mistake was caused by a software bug and not by human cheating. In a large tournament, this could lead to complaints, disputes, refund requests, or legal issues. Therefore, leaderboard accuracy is not only a technical issue but also an ethical issue because it affects fairness and user trust.

#### 2. Lack of Security Logs and Accountability

Another ethical issue is the lack of security logs. If the system does not record administrative actions, it is difficult to know who changed a match result, when the change happened, and what was changed. For example, a tournament admin could enter the wrong winner or purposely change a result to help a friend win. Without logs, EpicArena would not have clear evidence to investigate the problem.

This can harm both players and the company. Honest players may lose their correct ranking or prize because of unfair changes. The company may also lose credibility because it cannot prove whether the result was correct or manipulated. In tournaments involving money, every change to match results should be traceable. Without accountability, the system becomes easier to abuse and harder to audit.

#### 3. System Crash Due to Hardcoded Array Limits

The current system uses fixed array limits, such as a maximum of 100 players or matches. This can become an ethical issue if EpicArena expands and the system is used for larger tournaments. If more than 100 players or matches are added, the system may reject new entries or crash during an important event.

This can cause harm because players may be unable to register even though they are eligible. If the system crashes during a live tournament, match results may be delayed, lost, or recorded incorrectly. Sponsors, players, and organisers may lose time and money. This issue is related to professional responsibility because software developers should design systems that are reliable enough for the expected real-world use. If the team knows the system may grow but keeps a weak design, it could be unfair to future users.

#### 4. Incomplete Input Validation and Human Error

A further ethical issue is incomplete input validation. Tournament admins may accidentally enter wrong usernames, wrong match IDs, or invalid winner names. If the system does not check all invalid inputs carefully, incorrect data may be accepted. For example, the admin may record a winner who is not part of the match, or schedule the same players repeatedly.

This can harm the tournament because the stored data becomes unreliable. Once wrong results enter the system, the leaderboard, match history, and player statistics may all become incorrect. This can affect player reputation and tournament fairness. Even if the mistake is accidental, the impact is still serious because players depend on the system to keep correct records. Therefore, the system should guide the admin clearly and reject invalid actions before they affect tournament data.

### 7.2 Task B: Applying Guidelines (IEEE-CS Code of Ethics)

#### 1. Principle 1.03 and Principle 3.03: Public Interest and Product Standards

IEEE-CS Principle 1.03 focuses on approving software only when it is safe and meets proper standards. Principle 3.03 focuses on identifying and addressing ethical, economic, cultural, legal, and environmental issues related to software projects. These principles are important for the EpicArena system because tournament results can affect rankings, prizes, and player trust.

To follow these guidelines, our team should improve reliability before the system is used in a real tournament. For example, the leaderboard sorting logic should be tested carefully with different cases, such as players with different wins, players with the same wins, and players with different losses. The system should also be refactored to use dynamic data structures such as `ArrayList` instead of fixed-size arrays. This would reduce the risk of system failure when the number of players or matches increases.

Applying these guidelines helps protect the public interest because players depend on the system to produce fair and accurate results. If the software is not tested properly, a player may lose a prize or ranking unfairly. Therefore, automated testing, code review, and proper data structure choices are professional responsibilities, not just optional improvements.

#### 2. Principle 2.06 and Principle 6.01: Honesty, Accountability, and Professional Integrity

IEEE-CS Principle 2.06 focuses on identifying and reporting risks that may cause harm. Principle 6.01 focuses on supporting an ethical professional environment. These principles apply to EpicArena because the system handles tournament records, match results, and leaderboard positions. If results can be changed without tracking, the system becomes less transparent and easier to misuse.

To follow these guidelines, our team should add an audit log feature. Every important admin action should be recorded, such as registering a player, scheduling a match, recording a result, or changing a match status. The log should include the action, date and time, and the admin who performed it. This makes the system more accountable because suspicious changes can be reviewed later.

This suggestion helps prevent dishonest behaviour and protects fair competition. If a player complains about an incorrect result, EpicArena can check the log instead of relying only on memory or screenshots. It also encourages professional behaviour because admins know that important actions are traceable. This makes the system more trustworthy for players, organisers, and sponsors.

### Summary of Ethics Improvements

Overall, the main ethical risks in the EpicArena system are unfair ranking, lack of accountability, system reliability limits, and invalid input handling. These problems can affect real players, especially if the tournament involves cash prizes or public rankings. To reduce these risks, the system should include stronger testing, better input validation, dynamic data storage, and a clear audit log. These improvements help the team follow professional software engineering standards and protect fairness in the tournament environment.




## Section J: Reflection

### Project Experience Reflection

* **What Went Well:** Splitting the menu code from the data processing code worked great. It let us work on different files at the same time without breaking each other's work once we finally started coding.
* **Challenges & Resolution:** Our main challenge was **time constraints and schedule management**. Balancing this project alongside other heavy university modules made it hard to find time to meet up. We fixed this by moving away from live meetings and using a shared WhatsApp group instead to leave quick updates, alongside GitHub to assign clear, independent tasks.
* **Lessons Learned:** We learned that planning code structure early saves time later. Making shared helper methods meant we didn't have to waste time fixing duplicate bugs in different places.
* **Future Improvements:** Next time, we would set our own internal deadlines 3 days before the actual due date to give ourselves a safety buffer.

### Initial vs. Final Sprint Plan Comparison

Our initial plan was to spread the work evenly across all three sprints. In reality, **Sprint 1 and Sprint 2 ended up being mostly planning and setup, meaning very little actual code was completed early on**.

Because of this delay, the vast majority of our implementation, debugging, and JUnit testing got pushed into a high-pressure **Sprint 3**. To manage this bottleneck, we had to heavily re-prioritize our tasks and work intensely over weekends to get the features working and integrated together on time. This experience taught us that initial planning is rarely perfect, and leaving the bulk of execution for the final sprint removes any safety buffers for unexpected bugs.