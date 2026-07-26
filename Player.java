import java.util.ArrayList;

public class Player {

    // ==========================
    // Player Position
    // ==========================
    private int row;
    private int col;

    // ==========================
    // Player Stats
    // ==========================
    private int health;
    private int energy;
    private int score;
    private int coins;

    // ==========================
    // Achievements
    // ==========================
    private boolean treasureFound;
    private boolean speedRunner;
    private boolean coinCollector;

    // ==========================
    // Move History
    // ==========================
    private ArrayList<String> moveHistory;

    // ==========================
    // Inventory
    // ==========================
    private Inventory inventory;

    // ==========================
    // Constructor
    // ==========================
    public Player(int mapSize, int energy) {

        row = 0;
        col = 0;

        health = 100;
        this.energy = energy;

        score = 0;
        coins = 0;

        moveHistory = new ArrayList<>();
        inventory = new Inventory();

        treasureFound = false;
        speedRunner = false;
        coinCollector = false;
    }

    // ==========================
    // Movement
    // ==========================
    public boolean move(char direction, int size) {

        switch (Character.toUpperCase(direction)) {

            case 'W':
                if (row > 0) {
                    row--;
                    recordMove("⬆ UP");
                    return true;
                }
                break;

            case 'S':
                if (row < size - 1) {
                    row++;
                    recordMove("⬇ DOWN");
                    return true;
                }
                break;

            case 'A':
                if (col > 0) {
                    col--;
                    recordMove("⬅ LEFT");
                    return true;
                }
                break;

            case 'D':
                if (col < size - 1) {
                    col++;
                    recordMove("➡ RIGHT");
                    return true;
                }
                break;
        }

        return false;
    }

    // ==========================
    // Energy
    // ==========================
    public void useEnergy() {

        energy--;

        if (energy < 0)
            energy = 0;
    }

    public void addEnergy(int value) {

        energy += value;

        if (energy > 100)
            energy = 100;

        if (energy < 0)
            energy = 0;
    }

    // ==========================
    // Health
    // ==========================
    public void damage(int value) {

        health -= value;

        if (health < 0)
            health = 0;
    }

    public void heal(int value) {

        health += value;

        if (health > 100)
            health = 100;
    }

    // ==========================
    // Score
    // ==========================
    public void addScore(int value) {

        score += value;
    }

    // ==========================
    // Coins
    // ==========================
    public void addCoins(int value) {

        coins += value;

        if (coins >= 10) {
            coinCollector = true;
        }
    }

    // ==========================
    // Treasure
    // ==========================
    public void foundTreasure() {

        treasureFound = true;
    }

    // ==========================
    // Speed Runner
    // ==========================
    public void setSpeedRunner(boolean value) {

        speedRunner = value;
    }

    // ==========================
    // Move History
    // ==========================
    public void recordMove(String move) {

        moveHistory.add(move);
    }

    public void showMoveHistory() {

        System.out.println("\n========== MOVE HISTORY ==========");

        if (moveHistory.isEmpty()) {

            System.out.println("No moves made.");

        } else {

            for (int i = 0; i < moveHistory.size(); i++) {

                System.out.println((i + 1) + ". " + moveHistory.get(i));
            }
        }

        System.out.println("==================================");
    }

    // ==========================
    // Achievements
    // ==========================
    public void showAchievements() {

        System.out.println("\n🏅 ACHIEVEMENTS");

        if (treasureFound)
            System.out.println("💎 Treasure Hunter");

        if (coinCollector)
            System.out.println("🪙 Coin Collector");

        if (speedRunner)
            System.out.println("⚡ Speed Runner");

        if (!treasureFound && !coinCollector && !speedRunner)
            System.out.println("No achievements unlocked.");
    }

    // ==========================
    // Inventory
    // ==========================
    public Inventory getInventory() {

        return inventory;
    }

    // ==========================
    // Getters
    // ==========================
    public int getRow() {

        return row;
    }

    public int getCol() {

        return col;
    }

    public int getHealth() {

        return health;
    }

    public int getEnergy() {

        return energy;
    }

    public int getScore() {

        return score;
    }

    public int getCoins() {

        return coins;
    }

    public boolean isTreasureFound() {

        return treasureFound;
    }

    public boolean isCoinCollector() {

        return coinCollector;
    }

    public boolean isSpeedRunner() {

        return speedRunner;
    }
}