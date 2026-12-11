import java.util.Random;
import java.util.Scanner;

public class number {
    public static void main(String[] args) {

        Random random = new Random();
        Scanner sc = new Scanner(System.in);

        String playAgain = "yes";
        int round = 0;

        while (playAgain.equalsIgnoreCase("yes")) {

            round++;

            int number = random.nextInt(100) + 1;
            int attempts = 0;
            boolean guessed = false;

            System.out.println("\nWelcome to Number Guessing Game!");
            System.out.println("Guess a number between 1 and 100");
            System.out.println("You have 7 attempts.");

            while (attempts < 7) {

                System.out.print("Enter your guess: ");
                int guess = sc.nextInt();

                attempts++;

                System.out.println("Attempt: " + attempts + " / 7");

                if (guess > number) {
                    System.out.println("Too High!");
                } else if (guess < number) {
                    System.out.println("Too Low!");
                } else {
                    System.out.println("Correct!");
                    guessed = true;
                    break;
                }
            }

            if (guessed) {
                System.out.println("You Won!");
            } else {
                System.out.println("You Lost!");
                System.out.println("Correct number was: " + number);
            }

            System.out.println("Round " + round +
                    " - Attempts: " + attempts);

            System.out.print("Play Again? (yes/no): ");
            playAgain = sc.next();
        }

        System.out.println("Thank you for playing!");

        sc.close();
    }
}
