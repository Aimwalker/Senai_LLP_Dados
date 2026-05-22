import java.util.Random;
import java.util.Scanner;

public class DiceRoller {

    /**
     * Simulates rolling a single 6-sided die.
     * @return A random integer between 1 and 6.
     */
    public static int rollDie() {
        Random random = new Random();
        return random.nextInt(6) + 1; // Generates a number from 0-5, so add 1 for 1-6
    }

    /**
     * Returns the ASCII art for a given die face value.
     * @param value The face value of the die (1-6).
     * @return A string containing the ASCII art for the die face.
     */
    public static String getDieFaceAscii(int value) {
        switch (value) {
            case 1:
                return (
                    "┌───────┐\n" +
                    "│       │\n" +
                    "│   ●   │\n" +
                    "│       │\n" +
                    "└───────┘"
                );
            case 2:
                return (
                    "┌───────┐\n" +
                    "│ ●     │\n" +
                    "│       │\n" +
                    "│     ● │\n" +
                    "└───────┘"
                );
            case 3:
                return (
                    "┌───────┐\n" +
                    "│ ●     │\n" +
                    "│   ●   │\n" +
                    "│     ● │\n" +
                    "└───────┘"
                );
            case 4:
                return (
                    "┌───────┐\n" +
                    "│ ●   ● │\n" +
                    "│       │\n" +
                    "│ ●   ● │\n" +
                    "└───────┘"
                );
            case 5:
                return (
                    "┌───────┐\n" +
                    "│ ●   ● │\n" +
                    "│   ●   │\n" +
                    "│ ●   ● │\n" +
                    "└───────┘"
                );
            case 6:
                return (
                    "┌───────┐\n" +
                    "│ ●   ● │\n" +
                    "│ ●   ● │\n" +
                    "│ ●   ● │\n" +
                    "└───────┘"
                );
            default:
                return "Valor de dado inválido";
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int numDice = 1; // Default to 1 die

        System.out.print("Quantos dados você quer rolar? (Pressione Enter para 1): ");
        String input = scanner.nextLine();

        if (!input.isEmpty()) {
            try {
                numDice = Integer.parseInt(input);
                if (numDice <= 0) {
                    System.out.println("Por favor, insira um número positivo de dados.");
                    scanner.close();
                    return;
                }
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Por favor, insira um número.");
                scanner.close();
                return;
            }
        }

        System.out.println("\nRolando " + numDice + " dado(s)...");

        for (int i = 0; i < numDice; i++) {
            int result = rollDie();
            System.out.println("\nDado " + (i + 1) + " sorteado: " + result);
            System.out.println(getDieFaceAscii(result));
        }

        scanner.close();
    }
}
