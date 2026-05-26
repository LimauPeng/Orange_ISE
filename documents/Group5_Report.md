# 5. Modularity

### 5.1 Task A & Task B (Step 5): Final Revised Module Descriptions
The system architecture is decoupled into four highly cohesive classes (`Player`, `Match`, `PlayerManager`, and `TournamentManager`) alongside a single interaction boundary controller (`Main`). Below are the finalized module descriptions representing the production state of the codebase.

#### Module 1: `registerPlayer`
* **Module Name:** `registerPlayer`
* **Purpose:** Validates formatting boundaries for a new player entry and appends them to the storage tracking array if unique.
* **Inputs:** `username` (String, via method Parameter sourced from keyboard input in `Main`).
* **Outputs:** Returns a `boolean` (true if added successfully, false if validation fails). Prints success or specific error status to the screen.
* **Assumptions:** The input string has already been trimmed of trailing or leading external white spaces before format scanning begins.

#### Module 2: `findPlayerIndex` *(Refactored Helper)*
* **Module Name:** `findPlayerIndex`
* **Purpose:** Runs a case-insensitive linear search through the registered player array to locate a player's physical storage index.
* **Inputs:** `username` (String, via method Parameter).
* **Outputs:** Returns an `int` representing the array index location if found; returns `-1` if the player does not exist.
* **Assumptions:** The internal player tracking count variable (`playerCount`) accurately represents the true occupied bounds of the array.

#### Module 3: `addMatch`
* **Module Name:** `addMatch`
* **Purpose:** Verifies competitor conditions (existence, non-identity, and non-duplication) and schedules a new tournament fixture with a zero-padded match ID.
* **Inputs:** `playerManager` (PlayerManager reference object parameter), `username1` (String parameter), `username2` (String parameter).
* **Outputs:** Returns a `boolean` (true if scheduled, false if blocked). Prints status statements and generated Match IDs to the screen.
* **Assumptions:** The underlying `Match` array has a fixed capacity bound of 100 entries.

#### Module 4: `findMatch` *(Refactored Helper)*
* **Module Name:** `findMatch`
* **Purpose:** Centralizes lookup mechanics by scanning the tournament database for a matching text ID string.
* **Inputs:** `matchId` (String, via method Parameter).
* **Outputs:** Returns a `Match` object reference if located; returns `null` if the ID is missing.
* **Assumptions:** Match IDs follow a predictable sequential alphanumeric format starting with "M".

#### Module 5: `recordMatchResult`
* **Module Name:** `recordMatchResult`
* **Purpose:** Processes the outcome of an ongoing match by marking its status completed, determining the loser, and updating player record statistics.
* **Inputs:** `playerManager` (PlayerManager object parameter), `matchId` (String parameter), `winnerUsername` (String parameter).
* **Outputs:** Returns a `boolean` (true if database variables successfully increment, false if an error occurs). Prints confirmation to screen.
* **Assumptions:** The incoming winner username string matches the exact case-insensitive spelling of one of the two original participants.

#### Module 6: `viewLeaderboard`
* **Module Name:** `viewLeaderboard`
* **Purpose:** Clones active player references, sorts them descending by wins (with an ascending loss tie-breaker), and displays a ranked tournament table.
* **Inputs:** `playerManager` (PlayerManager reference object parameter).
* **Outputs:** Prints a formatted ASCII text table displaying rankings, wins, and losses directly to the screen.
* **Assumptions:** If two players share identical win and loss metrics, their relative ordering defaults safely to their initial registration positions.

---

### 5.2 Task B: Implement, Review, and Refactor

#### Step 2: Explanation of Modularity Principles
Our group applied defensive modular design principles by emphasizing **High Cohesion** and **Low Coupling**. Instead of creating a monolithic structure inside `Main.java`, the program is decoupled into logical tiers. `Main.java` acts strictly as an I/O interaction boundary, handling user input formatting and switch menus. It completely delegates data state operations to `PlayerManager` and `TournamentManager`. 

Each method is designed to perform a single atomic task (for instance, `generateMatchId` only handles string generation, while `addMatch` handles validation rules). We completely eliminated structural coupling between management classes by passing objects as reference parameters (`PlayerManager playerManager`) instead of exposing raw internal arrays globally. This ensures data encapsulation is maintained; if our storage mechanism scales up from local arrays to an external database down the line, the user interface code will require zero changes.

#### Step 3: Create a Code Review Checklist
The following checklist was constructed based on Topic 8 Modularity guidelines to evaluate our implementation before final integration testing:

1. **Single Responsibility:** Does each method focus exclusively on executing one single, specific logical task? (Yes/No)
2. **Encapsulation:** Are class state variables declared with `private` visibility modifiers to prevent unsafe external access? (Yes/No)
3. **Data Redundancy (DRY):** Is the code free of duplicate iteration loops or hardcoded values across modules? (Yes/No)
4. **Input Sanitization:** Does the system guard against bad inputs (empty parameters, numerical crashes, mismatched string cases)? (Yes/No)
5. **Identifier Clarity:** Are all class, method, and variable names semantic, explicit, and self-documenting? (Yes/No)
6. **Resource Safety:** Are array size allocations bound-checked to prevent runtime exceptions (`ArrayIndexOutOfBoundsException`)? (Yes/No)

---

#### Step 4: Review and Refactor Log
We evaluated our initial draft against our checklist and performed critical refactoring to address identified structural duplication. 

| Checklist Item | Status | Initial Assessment Findings & Refactoring Choices |
| :--- | :--- | :--- |
| **1. Single Responsibility** | **PASS** | Every method successfully isolates its focus. Validation and data transformations happen separately. |
| **2. Encapsulation** | **PASS** | Variables like `players`, `matches`, `wins`, and `losses` are strictly `private`. Inter-class data flows occur via public getters and setters. |
| **3. Data Redundancy (DRY)** | **FAIL ➔ PASS** | **Finding:** `PlayerManager` and `TournamentManager` both had duplicate loop constructs written out manually to locate items by names/IDs.<br>**Refactor:** Extracted the private helper utilities `findPlayerIndex()` and `findMatch()`. Reused these across registration checks, duplication checks, and scoring validations to eliminate duplicate blocks. |
| **4. Input Sanitization** | **FAIL ➔ PASS** | **Finding:** `Main.java` was using repeated `if (username.isEmpty())` error blocks inside every handling method, creating duplicate lines. `PlayerManager` had redundant space checks separate from character checks.<br>**Refactor:** Built a generic `validateRequiredInput()` utility method in `Main` to handle emptiness checks uniformly. Combined the space and symbol checks in `PlayerManager` into a single regex string match pass (`[!username.matches("[a-zA-Z0-9]+")]`). |
| **5. Identifier Clarity** | **PASS** | Variable structures explicitly self-document their purpose (e.g., changing general indices to `playerCount`, `nextMatchNumber`, `player1Username`). |
| **6. Resource Safety** | **PASS** | Explicit size evaluations (`playerCount >= players.length` and `matchCount >= matches.length`) safely abort execution before array capacities blow out. |

**Refactoring Rationale:** By replacing the individual loop states with dedicated `find` helpers, we consolidated code maintenance into single locations. If a search rule changes (like making match ID lookups case-sensitive), we only have to edit one block instead of three different files. Furthermore, simplifying conditional blocks directly reduced our program's cyclomatic complexity. This allows cleaner white-box branch coverage testing tracks with fewer test data permutations, ensuring high stability.