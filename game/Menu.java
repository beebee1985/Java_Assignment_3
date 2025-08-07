import java.util.Scanner;

public class Menu {
    private Scanner scanner;

    public Menu() {
        this.scanner = new Scanner(System.in);
    }

    public int showMainMenu() {
        System.out.println("\n=== WARRIOR ARENA ===");
        System.out.println("1. Start Battle");
        System.out.println("2. Exit");
        System.out.print("Choose an option: ");

        try {
            return scanner.nextInt();
        } catch (Exception e) {
            scanner.nextLine(); // Clear invalid input
            return -1;
        }
    }

    public int showCharacterMenu() {
        System.out.println("\nChoose your warrior:");
        System.out.println("1. Human (Special: Heal)");
        System.out.println("2. Elf (Special: Double Shot)");
        System.out.println("3. Orc (Special: Berserk)");
        System.out.println("4. Paladin (Special: Divine Strike)");
        System.out.print("Enter choice: ");

        try {
            return scanner.nextInt();
        } catch (Exception e) {
            scanner.nextLine(); // Clear invalid input
            return -1;
        }
    }

    public String getPlayerName() {
        System.out.print("Enter warrior name: ");
        scanner.nextLine(); // Clear buffer
        return scanner.nextLine();
    }

    public int showBattleMenu(String playerName, String enemyName) {
        System.out.println("\n--- " + playerName + " vs " + enemyName + " ---");
        System.out.println("1. Attack");
        System.out.println("2. Use Special Ability");
        System.out.print("Choose action: ");

        try {
            return scanner.nextInt();
        } catch (Exception e) {
            scanner.nextLine(); // Clear invalid input
            return -1;
        }
    }

    public void displayWinner(String winner) {
        System.out.println("\n🏆 " + winner + " WINS! 🏆");
    }

    public void displayInvalidChoice() {
        System.out.println("Invalid choice! Please try again.");
    }
}
