public class TournamentManager
{
    private Match[] matches;//it is an array that stores many Match objects.
    private int matchCount;//counts how many matches have been added.
    private int nextMatchNumber;//used to generate the next match ID, like M001, M002, and M003.

    public TournamentManager()//constructor sets up the tournament manager. 
    {
        matches = new Match[100];//it creates an array that can store up to 100 matches.
        matchCount = 0;//At the start, there are no matches, so matchCount is 0.
        nextMatchNumber = 1;//The first match number starts from 1.
    }

    public String generateMatchId()//creates a unique match ID automatically.
    {
        String matchId;

        if(nextMatchNumber < 10)//If the match number is 1, it becomes M001.
        {
            matchId = "M00" + nextMatchNumber;
        }
        else if(nextMatchNumber < 100)//If the match number is 10, it becomes M010.
        {
            matchId = "M0" + nextMatchNumber;
        }
        else
        {
            matchId = "M" + nextMatchNumber;
        }

        nextMatchNumber = nextMatchNumber + 1;
        //After creating the ID, nextMatchNumber increases by 1, so the next match will get a new ID.
        return matchId;
    }

    public boolean isMatchAlreadyScheduled(String username1, String username2)
    {//checks whether the two players already have a pending match.
        boolean found;
        int i;

        found = false;
        i = 0;
        //It loops through all existing matches.
        while(i < matchCount && found == false)
        {
            if(matches[i].hasSamePlayers(username1, username2) && matches[i].isPending())
            {
                found = true;//If both are true, it returns true.
            }

            i = i + 1;
        }

        return found;
    }//That means the system should not schedule the same match again.

    public boolean addMatch(String username1, String username2)
    {//adds a new match to the system.
        boolean added;
        String matchId;

        added = false;

        if(username1.equalsIgnoreCase(username2))
        {//First, it checks whether both usernames are the same. 
            System.out.println("Error: Players must be different.");
        }//If same, the match cannot be created.
        else if(isMatchAlreadyScheduled(username1, username2))
        {//checks whether the same match is already scheduled.
            System.out.println("Error: Match already scheduled.");
        }//If yes, it will not create a duplicate match.
        else if(matchCount >= matches.length)
        {//checks whether the match array is full.
            System.out.println("Error: Match list is full.");
        }//If the array is full, it cannot add more matches.
        else
        {//If all checks pass, the system generates a match ID, creates a new Match object, stores it inside the array, and increases matchCount by 1.
            matchId = generateMatchId();
            matches[matchCount] = new Match(matchId, username1, username2);
            matchCount = matchCount + 1;

            System.out.println("Match scheduled successfully.");
            System.out.println("Match ID: " + matchId);
            added = true;
        }//It returns true if the match is added successfully. vice versa

        return added;
    }

    public void viewAllMatches()//displays all matches in the system.
    {
        int i;

        System.out.println("--- All Matches ---");
        System.out.println("Match\tPlayer 1\tPlayer 2\tStatus");

        if(matchCount == 0)
        {
            System.out.println("No matches found.");
        }//If there are no matches, it prints No matches found.
        else
        {
            for(i = 0; i < matchCount; i = i + 1)
            {
                matches[i].displayMatch();
            }
        }//If there are matches, it loops through the match array and calls displayMatch() for each match.
    }
}