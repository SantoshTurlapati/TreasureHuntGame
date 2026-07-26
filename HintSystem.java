public class HintSystem {

    public static void showHint(Player player, GameMap map) {

        int playerRow = player.getRow();
        int playerCol = player.getCol();

        int treasureRow = map.getTreasureRow();
        int treasureCol = map.getTreasureCol();

        System.out.println("\n========== HINT ==========");

        if (treasureRow < playerRow) {
            System.out.println("⬆ Treasure is NORTH.");
        } else if (treasureRow > playerRow) {
            System.out.println("⬇ Treasure is SOUTH.");
        }

        if (treasureCol < playerCol) {
            System.out.println("⬅ Treasure is WEST.");
        } else if (treasureCol > playerCol) {
            System.out.println("➡ Treasure is EAST.");
        }

        int distance = Math.abs(playerRow - treasureRow)
                + Math.abs(playerCol - treasureCol);

        if (distance <= 2) {
            System.out.println("🔥 You are VERY CLOSE!");
        } else if (distance <= 5) {
            System.out.println("🙂 You're getting closer.");
        } else {
            System.out.println("🥶 Treasure is still far away.");
        }

        System.out.println("Distance : " + distance + " cells");
        System.out.println("==========================");
    }
}