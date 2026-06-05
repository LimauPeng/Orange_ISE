import java.util.Scanner;

public class Main {
    private static final PlayerManager playerManager = new PlayerManager();
    private static final TournamentManager tournamentManager = new TournamentManager();

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        System.out.println("=== Welcome to the EpicArena Tournament Management System ===");

        while (running) {
            printMenu();
            System.out.print("Please select an option (1-6): ");
            String input = scanner.nextLine().trim();
            System.out.println(); 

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
                    tournamentManager.viewAllMatches();
                    break;
                case "5":
                    tournamentManager.viewLeaderboard(playerManager);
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

    private static void handleRegisterPlayer(Scanner scanner) {
        System.out.print("Enter the username of the new player: ");
        String username = scanner.nextLine().trim();
        if (validateRequiredInput(username)) {
            playerManager.registerPlayer(username);
        }
    }

    private static void handleScheduleMatch(Scanner scanner) {
        System.out.print("Enter Player 1's username: ");
        String playerA = scanner.nextLine().trim();
        System.out.print("Enter Player 2's username: ");
        String playerB = scanner.nextLine().trim();
        
        if (validateRequiredInput(playerA) && validateRequiredInput(playerB)) {
            tournamentManager.addMatch(playerManager, playerA, playerB);
        }
    }

    private static void handleRecordResult(Scanner scanner) {
        System.out.print("Enter the Match ID (M001, M002, etc.): ");
        String matchId = scanner.nextLine().trim();
        System.out.print("Enter the winner's username: ");
        String winner = scanner.nextLine().trim();
        
        if (validateRequiredInput(matchId) && validateRequiredInput(winner)) {
            tournamentManager.recordMatchResult(playerManager, matchId, winner);
        }
    }

    // Shared Helper validation method to eliminate repetitive empty string check blocks
    private static boolean validateRequiredInput(String data) {
        if (data == null || data.isEmpty()) {
            System.out.println("[Error] Inputs cannot be left empty!\n");
            return false;
        }
        return true;
    }
}