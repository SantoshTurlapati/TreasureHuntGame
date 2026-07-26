import java.util.Random;

public class GameMap {

    private char[][] map;
    private boolean[][] explored;

    private int size;

    private Random random;

    // Treasure Position
    private int treasureRow;
    private int treasureCol;

    public GameMap(int size) {

        this.size = size;

        map = new char[size][size];
        explored = new boolean[size][size];

        random = new Random();

        generateMap();

        explored[0][0] = true;
    }

    // ===========================
    // Generate Map
    // ===========================
    private void generateMap() {

        for (int i = 0; i < size; i++) {

            for (int j = 0; j < size; j++) {

                map[i][j] = '.';
                explored[i][j] = false;

            }
        }

        map[0][0] = '.';

        placeTreasure();

        placeItem('X', size);                    // Trap
        placeItem('C', size + 2);                // Coins
        placeItem('E', Math.max(2, size / 2));   // Energy
        placeItem('H', Math.max(2, size / 3));   // Health
        placeItem('M', Math.max(2, size / 2));   // Mystery Box
    }

    // ===========================
    // Treasure
    // ===========================
    private void placeTreasure() {

        while (true) {

            int r = random.nextInt(size);
            int c = random.nextInt(size);

            if (r == 0 && c == 0)
                continue;

            if (map[r][c] == '.') {

                map[r][c] = 'T';

                treasureRow = r;
                treasureCol = c;

                break;
            }
        }
    }

    // ===========================
    // Random Items
    // ===========================
    private void placeItem(char item, int count) {

        while (count > 0) {

            int r = random.nextInt(size);
            int c = random.nextInt(size);

            if (r == 0 && c == 0)
                continue;

            if (map[r][c] == '.') {

                map[r][c] = item;
                count--;

            }
        }
    }

    // ===========================
    // Visit Cell
    // ===========================
    public char visitCell(int row, int col) {

        explored[row][col] = true;

        char value = map[row][col];

        // Remove collected item
        map[row][col] = '.';

        return value;
    }

    // ===========================
    // Display Hidden Map
    // ===========================
    public void displayMap(Player player) {

        System.out.println("\n========== TREASURE MAP ==========");

        for (int i = 0; i < size; i++) {

            for (int j = 0; j < size; j++) {

                if (player.getRow() == i &&
                    player.getCol() == j) {

                    System.out.print(" P ");

                }
                else if (explored[i][j]) {

                    System.out.print(" . ");

                }
                else {

                    System.out.print(" ? ");

                }

            }

            System.out.println();
        }

        System.out.println("==================================");
    }

    // ===========================
    // Reveal Map
    // ===========================
    public void revealMap() {

        System.out.println("\n========= COMPLETE MAP =========");

        for (int i = 0; i < size; i++) {

            for (int j = 0; j < size; j++) {

                System.out.print(" " + map[i][j] + " ");

            }

            System.out.println();
        }

        System.out.println("===============================");
    }

    // ===========================
    // Hint Support
    // ===========================
    public int getTreasureRow() {

        return treasureRow;
    }

    public int getTreasureCol() {

        return treasureCol;
    }

    // ===========================
    // Mystery Box
    // ===========================
    public int mysteryReward() {

        return random.nextInt(4);

    }

    // ===========================
    // Get Size
    // ===========================
    public int getSize() {

        return size;
    }

}