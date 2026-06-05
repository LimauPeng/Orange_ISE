# EpicArena Tournament Management System

## Project Overview

EpicArena Tournament Management System is a Java console-based application developed for the CMDP2061 Introduction to Software Engineering group project. The system is designed to help a tournament administrator manage an esports tournament.

The system allows the administrator to register players, schedule matches, record match results, view all matches, and display a live leaderboard.

## Group Information

**Group Name:** Group 5
**Repository Name:** Group5_ISErepo
**Project:** CMDP2061 Introduction to Software Engineering Final Project

## Main Features

The system provides the following functions:

1. Register a new player
2. Schedule a match between two registered players
3. Record match result
4. View all pending and completed matches
5. View leaderboard based on wins and losses
6. Exit the system safely

## File Purpose

### Code Files

| File                             | Purpose                                                                                                                  |
| -------------------------------- | ------------------------------------------------------------------------------------------------------------------------ |
| `Code/Main.java`                 | Contains the main method, main menu, user input handling, and connects the menu to the manager classes.                  |
| `Code/Player.java`               | Stores player details such as username, wins, and losses.                                                                |
| `Code/Match.java`                | Stores match details such as match ID, player usernames, status, and winner.                                             |
| `Code/PlayerManager.java`        | Handles player registration, player searching, duplicate username checking, and player data access.                      |
| `Code/TournamentManager.java`    | Handles match scheduling, match searching, recording match results, viewing all matches, and displaying the leaderboard. |
| `Code/test/SystemJUnitTest.java` | Contains JUnit test cases for testing the main features of the system.                                                   |

### Documentation Files

| File / Folder                  | Purpose                                                                                                                        |
| ------------------------------ | ------------------------------------------------------------------------------------------------------------------------------ |
| `documents/Group5_Report.md`   | Final group report containing introduction, module descriptions, modularity, testing, version control, ethics, and reflection. |
| `documents/branch-plan.md`     | Explains the team branch strategy and how branches were used in the project.                                                   |
| `documents/product-backlog.md` | Contains the product backlog items, priorities, estimated effort, and planned sprint.                                          |
| `documents/Sprint/`            | Contains Sprint Planning documents, Sprint Review documents, Minutes of Meeting, and sprint evidence.                          |
| `documents/Sprint/images/`     | Stores screenshots used in the report and sprint documents.                                                                    |

## How to Run the Main Program

Open WSL terminal and go to the project folder:

```bash
cd ~/Group5_ISErepo
```

Compile the Java files:

```bash
javac -d . Code/*.java
```

Run the program:

```bash
java Code.Main
```

After running the program, the main menu will appear:

```text
1. Register Player
2. Schedule Match
3. Record Match Result
4. View All Matches
5. View Leaderboard
6. Exit
```

Enter a number from 1 to 6 to use the system.

## How to Run the JUnit Tests

The JUnit test file is located in:

```text
Code/test/SystemJUnitTest.java
```

To run the JUnit tests in WSL, use the following commands:

```bash
cd ~/Group5_ISErepo/Code/test
chmod +x unittest
chmod +x buildsystem/gradlew
sh unittest
```

The terminal will display the test results after the command is executed.

## Requirements

The system was developed and tested using:

* WSL Ubuntu
* Java OpenJDK
* JUnit 4
* Gradle test runner
* Git and GitHub

## Notes

* The system is console-based and does not use a graphical user interface.
* All player usernames must be unique.
* Usernames must contain only letters and numbers.
* Match IDs are generated automatically, such as `M001`, `M002`, and `M003`.
* The leaderboard ranks players by highest wins first.
* If two players have the same number of wins, the player with fewer losses is ranked higher.
