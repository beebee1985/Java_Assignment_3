import characters.*;
import environment.*;
import utils.ConsoleColors;

import java.util.Scanner;

public class Game {
    private final Scanner scanner = new Scanner(System.in);

    public void start() {
        System.out.println(ConsoleColors.GREEN + "=== Welcome to WARSIM ===" + ConsoleColors.RESET);

        boolean playAgain;
        do {
            System.out.println("Choose your warriors:");
            Warrior player1 = chooseWarrior("Player 1");
            Warrior player2 = chooseWarrior("Player 2");

            Arena arena = Arena.randomArena();
            System.out.println("Arena: " + ConsoleColors.BLUE + arena.getName() + ConsoleColors.RESET);

            int turn = 1;
            while (player1.isAlive() && player2.isAlive() && turn <= 10) {
                System.out.printf(ConsoleColors.YELLOW + "\n--- Turn %d ---\n" + ConsoleColors.RESET, turn);
                arena.applyEffect(player1);
                arena.applyEffect(player2);

                doTurn(player1, player2);
                if (player2.isAlive()) {
                    doTurn(player2, player1);
                }

                turn++;
            }

            declareWinner(player1, player2);

            System.out.print("Play again? (y/n): ");
            playAgain = scanner.next().equalsIgnoreCase("y");
        } while (playAgain);

        System.out.println("Thanks for playing!");
    }

    private Warrior chooseWarrior(String playerName) {
        System.out.printf("%s - Choose class: 1. Human  2. Elf  3. Orc  4. Paladin\n", playerName);
        int choice = scanner.nextInt();
        return switch (choice) {
            case 1 -> new Human(playerName);
            case 2 -> new Elf(playerName);
            case 3 -> new Orc(playerName);
            case 4 -> new Paladin(playerName);
            default -> new Human(playerName);
        };
    }

    private void doTurn(Warrior attacker, Warrior defender) {
        System.out.printf("%s's turn. 1. Attack  2. Special\n", attacker.getName());
        int choice = scanner.nextInt();
        if (choice == 2 && attacker.canUseSpecial()) {
            attacker.useSpecial(defender);
        } else {
            attacker.attack(defender);
        }
    }

    private void declareWinner(Warrior p1, Warrior p2) {
        System.out.println("\n=== Game Over ===");
        if (p1.isAlive() && !p2.isAlive()) {
            System.out.println(p1.getName() + " wins!");
        } else if (!p1.isAlive() && p2.isAlive()) {
            System.out.println(p2.getName() + " wins!");
        } else {
            System.out.println("It's a draw!");
        }
    }
}
