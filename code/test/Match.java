package code.test;
public class Match
{
    private String matchId;//matchId stores the unique match ID like M001.
    private String player1Username;//player1Username and player2Username store the two players in the match.
    private String player2Username;
    private String status;//status stores whether the match is Pending or Completed.
    private String winnerUsername;//winnerUsername stores the winner after the result is recorded.

    public Match(String inMatchId, String inPlayer1Username, String inPlayer2Username)
    {//This constructor creates a new match object.
        matchId = inMatchId;//When a match is first created, it receives a match ID and two player usernames.
        player1Username = inPlayer1Username;
        player2Username = inPlayer2Username;
        status = "Pending";//The status is automatically set to "Pending" because the match has not been played yet.
        winnerUsername = "";//The winner is empty at the start because there is no winner yet.
    }

    public String getMatchId()//getters- to get the match ID, player names, status, and winner.
    {//The getter methods return the private data from the class.
    //Because the fields are private, other classes cannot directly access them.
        return matchId;
    }

    public String getPlayer1Username()
    {
        return player1Username;
    }

    public String getPlayer2Username()
    {
        return player2Username;
    }

    public String getStatus()
    {
        return status;
    }

    public String getWinnerUsername()
    {
        return winnerUsername;
    }

    public boolean isPending()//checks whether the match is still pending.
    {
        return status.equals("Pending");//It returns true if the status is "Pending".
    }//It returns false if the match is already completed.

    public boolean hasSamePlayers(String username1, String username2)//Ali vs Ben or Ben vs Ali
    {//checks whether two players are already in the same match. It checks both orders.
        boolean sameOrder;
        boolean reverseOrder;

        sameOrder = player1Username.equalsIgnoreCase(username1) &&
                    player2Username.equalsIgnoreCase(username2);
                                //equalsIgnoreCase() so the system does not care about capital letters.
        reverseOrder = player1Username.equalsIgnoreCase(username2) &&
                       player2Username.equalsIgnoreCase(username1);

        return sameOrder || reverseOrder;
    }

    public void completeMatch(String inWinnerUsername)//used when the match result is recorded.
    {
        winnerUsername = inWinnerUsername;
        status = "Completed";
    }//It saves the winner username and changes the match status from "Pending" to "Completed".

    public String getLoserUsername()//finds the loser of the match.
{
    String loserUsername;

    if(winnerUsername.equalsIgnoreCase(player1Username))
    {
        loserUsername = player2Username;
    }
    else
    {
        loserUsername = player1Username;
    }//If player 1 is the winner, then player 2 is the loser.

    return loserUsername;
}
    public void displayMatch()//prints the match details to the screen.
    {
        System.out.println(matchId + "\t" + player1Username + "\t" + player2Username + "\t" + status);
    }//shows the match ID, player 1, player 2, and the status.
}