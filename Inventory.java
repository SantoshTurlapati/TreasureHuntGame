public class Inventory {

    private int coins;
    private int energyPacks;

    public Inventory() {
        coins = 0;
        energyPacks = 0;
    }

    public void addCoin() {
        coins++;
    }

    public void addEnergyPack() {
        energyPacks++;
    }

    public int getCoins() {
        return coins;
    }

    public int getEnergyPacks() {
        return energyPacks;
    }

    public void displayInventory() {
        System.out.println("\n========== INVENTORY ==========");
        System.out.println("🪙 Coins        : " + coins);
        System.out.println("🔋 Energy Packs : " + energyPacks);
        System.out.println("===============================\n");
    }
}