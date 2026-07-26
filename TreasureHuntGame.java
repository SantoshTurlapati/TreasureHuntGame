import java.util.Scanner;

public class TreasureHuntGame {

    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        Statistics statistics = new Statistics();

        System.out.println("=========================================");
        System.out.println("      🏴 TREASURE HUNT ADVENTURE");
        System.out.println("=========================================");

        boolean playAgain = true;

        while (playAgain) {

            int size = 5;
            int energy = 20;

            System.out.println("\n========== SELECT DIFFICULTY ==========");
            System.out.println("1. 🟢 Easy   (5 x 5 | Energy : 20)");
            System.out.println("2. 🟡 Medium (7 x 7 | Energy : 25)");
            System.out.println("3. 🔴 Hard   (10 x 10 | Energy : 30)");

            int choice;

            while (true) {

                System.out.print("Enter Choice : ");

                if (scanner.hasNextInt()) {

                    choice = scanner.nextInt();

                    if (choice >= 1 && choice <= 3)
                        break;

                } else {

                    scanner.next();
                }

                System.out.println("❌ Invalid Choice!");
            }

            switch (choice) {

                case 1:
                    size = 5;
                    energy = 20;
                    break;

                case 2:
                    size = 7;
                    energy = 25;
                    break;

                case 3:
                    size = 10;
                    energy = 30;
                    break;
            }

            GameMap map = new GameMap(size);
            Player player = new Player(size, energy);

            long startTime = System.currentTimeMillis();

            boolean gameOver = false;
            boolean playerWon = false;

            while (!gameOver) {

                System.out.println("\n=================================");
                System.out.println("❤️ Energy : " + player.getEnergy());
                System.out.println("🏆 Score  : " + player.getScore());
                System.out.println("🪙 Coins  : " + player.getCoins());
                System.out.println("📍 Position : (" + player.getRow() + "," + player.getCol() + ")");
                System.out.println("=================================");

                map.displayMap(player);

                System.out.println("\nControls");
                System.out.println("W = Up");
                System.out.println("A = Left");
                System.out.println("S = Down");
                System.out.println("D = Right");
                System.out.println("H = Hint");

                System.out.print("\nEnter Move : ");

                char move = scanner.next().toUpperCase().charAt(0);

                // Hint
                if (move == 'H') {
                    HintSystem.showHint(player, map);
                    continue;
                }

                boolean moved = player.move(move, size);

                if (!moved) {
                    System.out.println("❌ Invalid Move!");
                    continue;
                }

                player.useEnergy();

                char cell = map.visitCell(player.getRow(), player.getCol());

                switch (cell) {

                    case 'T':

                        System.out.println("\n💎 TREASURE FOUND!");
                        System.out.println("🏆 Congratulations!");

                        player.addScore(100);

                        playerWon = true;
                        gameOver = true;
                        break;

                    case 'C':

                        System.out.println("\n🪙 Coin Collected!");

                        player.addCoins(1);
                        player.addScore(20);
                        player.getInventory().addCoin();

                        break;

                    case 'E':

                        System.out.println("\n🔋 Energy Pack Found!");

                        player.addEnergy(5);
                        player.addScore(10);
                        player.getInventory().addEnergyPack();

                        break;

                    case 'X':

                        System.out.println("\n⚠ Trap!");
                        System.out.println("-5 Energy");

                        player.addEnergy(-5);

                        break;

                    default:

                        System.out.println("\n⬜ Nothing Found.");
                }

                if (player.getEnergy() <= 0) {

                    System.out.println("\n💀 GAME OVER");
                    System.out.println("You ran out of energy.");

                    gameOver = true;
                }
            }

            long endTime = System.currentTimeMillis();
            double seconds = (endTime - startTime) / 1000.0;

            if (playerWon) {
                statistics.gameWon(player.getScore());
            } else {
                statistics.gameLost(player.getScore());
            }

            System.out.println("\n=================================");
            System.out.println("          GAME SUMMARY");
            System.out.println("=================================");

            System.out.println("🏆 Final Score : " + player.getScore());
            System.out.println("🪙 Coins       : " + player.getCoins());
            System.out.println("❤️ Energy Left : " + player.getEnergy());

            System.out.printf("⏱ Time Taken  : %.2f seconds%n", seconds);

            player.getInventory().displayInventory();

            player.showMoveHistory();

            statistics.displayStatistics();

            // Optional: Reveal the complete map after the game ends
            map.revealMap();

            System.out.println("=================================");

            System.out.print("\nPlay Again? (Y/N): ");

            char again = scanner.next().toUpperCase().charAt(0);

            playAgain = (again == 'Y');
        }

        System.out.println("\n👋 Thank you for playing Treasure Hunt Adventure!");
        scanner.close();
    }
}