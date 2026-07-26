public class Statistics {

    private int gamesPlayed;
    private int gamesWon;
    private int gamesLost;
    private int highScore;

    public Statistics() {
        gamesPlayed = 0;
        gamesWon = 0;
        gamesLost = 0;
        highScore = 0;
    }

    public void gameWon(int score) {
        gamesPlayed++;
        gamesWon++;

        if (score > highScore) {
            highScore = score;
        }
    }

    public void gameLost(int score) {
        gamesPlayed++;
        gamesLost++;

        if (score > highScore) {
            highScore = score;
        }
    }

    public void displayStatistics() {

        System.out.println("\n========== GAME STATISTICS ==========");

        System.out.println("Games Played : " + gamesPlayed);
        System.out.println("Games Won    : " + gamesWon);
        System.out.println("Games Lost   : " + gamesLost);

        double winRate = 0;

        if (gamesPlayed != 0) {
            winRate = (gamesWon * 100.0) / gamesPlayed;
        }

        System.out.printf("Win Rate     : %.2f%%\n", winRate);
        System.out.println("High Score   : " + highScore);

        System.out.println("=====================================");
    }
}