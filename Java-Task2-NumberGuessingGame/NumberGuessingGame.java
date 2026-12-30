import java.util.Random;
import java.util.Scanner;

public class NumberGuessingGame {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();
        final int MAX_ATTEMPTS = 7;
        int round = 0;
        int roundsWon = 0;
        String playAgain;

        System.out.println("=== Number Guessing Game ===");

        do {
            round++;
            int target = random.nextInt(100) + 1;
            int attempts = 0;
            boolean guessed = false;

            System.out.println("\nRound " + round + ": Guess the number between 1 and 100.");
            System.out.println("You have " + MAX_ATTEMPTS + " attempts.");

            while (attempts < MAX_ATTEMPTS) {
                System.out.print("Attempt " + (attempts + 1) + " of "
                        + MAX_ATTEMPTS + " - Enter your guess: ");

                if (!sc.hasNextInt()) {
                    System.out.println("Please enter a valid number.");
                    sc.next();
                    continue;
                }

                int guess = sc.nextInt();
                attempts++;

                if (guess < target) {
                    System.out.println("Too Low!");
                } else if (guess > target) {
                    System.out.println("Too High!");
                } else {
                    System.out.println("Correct!");
                    guessed = true;
                    break;
                }
            }

            if (guessed) {
                roundsWon++;
                System.out.println("Round " + round + " - guessed in " + attempts + " attempts");
            } else {
                System.out.println("You Lost! The number was " + target);
            }

            System.out.print("Play again? (yes/no): ");
            playAgain = sc.next();

        } while (playAgain.equalsIgnoreCase("yes"));

        System.out.println("\nGame over. Rounds played: " + round + ", Rounds won: " + roundsWon);
        sc.close();
    }
}
