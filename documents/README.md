# EpicArena Tournament Management System

## Project Overview

This project is a Java console-based tournament management system developed for EpicArena. The system allows a tournament administrator to register players, schedule matches, record match results, view all matches, and display a live leaderboard.

The program was developed for the CMDP2061 Introduction to Software Engineering group project using Java, Git, GitHub, and JUnit testing.

## Group Information

**Group Name:** Group 5
**Repository Name:** Group5_ISErepo

## Main Features

The system supports the following features:

1. Register new players
2. Schedule matches between two registered players
3. Record match results
4. View all pending and completed matches
5. View leaderboard based on wins and losses
6. Exit the system safely

## File Purpose

### Code Files

| File                             | Purpose                                                                                                                       |
| -------------------------------- | ----------------------------------------------------------------------------------------------------------------------------- |
| `Code/Main.java`                 | Contains the main menu and handles user input. It connects the user interface with the player and tournament manager classes. |
| `Code/Player.java`               | Stores player details such as username, wins, and losses.                                                                     |
| `Code/Match.java`                | Stores match details such as match ID, player usernames, match status, and winner.                                            |
| `Code/PlayerManager.java`        | Handles player registration, player searching, duplicate username checking, and player data access.                           |
| `Code/TournamentManager.java`    | Handles match scheduling, match result recording, match searching, viewing all matches, and leaderboard display.              |
| `Code/test/SystemJUnitTest.java` | Contains JUnit test cases used to test the main functions of the system.                                                      |

### Documentation Files

| File / Folder                  | Purpose                                                                                                          |
| ------------------------------ | ---------------------------------------------------------------------------------------------------------------- |
| `documents/Group5_Report.md`   | Final group report containing module descriptions, modularity, testing, version control, ethics, and reflection. |
| `documents/branch-plan.md`     | Explains the team branch strategy and how branches were used.                                                    |
| `documents/product-backlog.md` | Lists the project backlog items, priorities, effort, and sprint planning information.                            |
| `documents/Sprint/`            | Contains Sprint Planning, Sprint Review, Minutes of Meeting, and screenshot evidence.                            |
| `documents/Sprint/images/`     | Stores screenshots used in the report and sprint documents.                                                      |

## How to Run the Main Program

Open WSL terminal and go to the project folder:

```bash
cd ~/Group5_ISErepo
```

Compile the Java files:

```bash
javac Code/*.java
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

To run the tests in WSL, use:

```bash
cd ~/Group5_ISErepo/Code/test
chmod +x unittest
chmod +x buildsystem/gradlew
sh unittest
```

The terminal should show the test results after running the command.

## Requirements

The system was developed and tested using:

* WSL Ubuntu
* Java OpenJDK 21
* JUnit 4
* Gradle test runner
* Git and GitHub

## Notes

* The system is console-based and does not use a graphical user interface.
* All player usernames must be unique.
* Usernames must contain only letters and numbers.
* Match IDs are generated automatically, such as `M001`, `M002`, and `M003`.
* The leaderboard ranks players by highest wins first. If players have the same wins, the player with fewer losses is ranked higher.
