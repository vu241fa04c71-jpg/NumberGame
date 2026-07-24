public class ScoreBoard {
    private int wins;
    private int losses;
    private int roundsPlayed;

    public void recordWin() {
        wins++;
        roundsPlayed++;
    }

    public void recordLoss() {
        losses++;
        roundsPlayed++;
    }

    public int getWins() {
        return wins;
    }

    public int getLosses() {
        return losses;
    }

    public int getRoundsPlayed() {
        return roundsPlayed;
    }

    public String getFinalScore() {
        return String.format("Rounds: %d, Wins: %d, Losses: %d", roundsPlayed, wins, losses);
    }
}
