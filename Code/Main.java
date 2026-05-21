import java.util.Scanner;

public class Main {
    // Instantiate the core manager class to handle business logic, keeping Main clean
    private static final TournamentManager manager = new TournamentManager();

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        System.out.println("=== Welcome to the EpicArena Tournament Management System ===");

        while (running) {
            printMenu();
            System.out.print("Please select an option (1-6): ");
            
            // Use nextLine() to prevent the program from crashing on non-integer inputs
            String input = scanner.nextLine().trim();
            System.out.println(); // Empty line for better readability

            switch (input) {
                case "1":
                    handleRegisterPlayer(scanner);
                    break;
                case "2":
                    handleScheduleMatch(scanner);
                    break;
                case "3":
                    handleRecordResult(scanner);
                    break;
                case "4":
                    manager.viewAllMatches();
                    break;
                case "5":
                    manager.viewLeaderboard();
                    break;
                case "6":
                    System.out.println("Thank you for using the EpicArena system. Goodbye!");
                    running = false;
                    break;
                default:
                    System.out.println("[Error] Invalid option. Please enter a number between 1 and 6.\n");
                    break;
            }
        }
        scanner.close();
    }

    /**
     * Prints the main menu options.
     */
    private static void printMenu() {
        System.out.println("---------------------------------------");
        System.out.println("1. Register Player");
        System.out.println("2. Schedule Match");
        System.out.println("3. Record Match Result");
        System.out.println("4. View All Matches");
        System.out.println("5. View Leaderboard");
        System.out.println("6. Exit");
        System.out.println("---------------------------------------");
    }

    /**
     * Handles the user interaction for registering a player.
     */
    private static void handleRegisterPlayer(Scanner scanner) {
        System.out.print("Enter the username of the new player: ");
        String username = scanner.nextLine().trim();
        if (username.isEmpty()) {
            System.out.println("[Error] Username cannot be empty!\n");
            return;
        }
        // Route to the manager class
        manager.registerPlayer(username);
    }

    /**
     * Handles the user interaction for scheduling a match.
     */
    private static void handleScheduleMatch(Scanner scanner) {
        System.out.print("Enter Player A's username: ");
        String playerA = scanner.nextLine().trim();
        System.out.print("Enter Player B's username: ");
        String playerB = scanner.nextLine().trim();
        
        if (playerA.isEmpty() || playerB.isEmpty()) {
            System.out.println("[Error] Usernames cannot be empty!\n");
            return;
        }
        // Route to the manager class
        manager.scheduleMatch(playerA, playerB);
    }

    /**
     * Handles the user interaction for recording a match result.
     */
    private static void handleRecordResult(Scanner scanner) {
        System.out.print("Enter the Match ID: ");
        String matchId = scanner.nextLine().trim();
        System.out.print("Enter the winner's username: ");
        String winner = scanner.nextLine().trim();
        
        if (matchId.isEmpty() || winner.isEmpty()) {
            System.out.println("[Error] Inputs cannot be empty!\n");
            return;
        }
        // Route to the manager class
        manager.recordMatchResult(matchId, winner);
    }
}