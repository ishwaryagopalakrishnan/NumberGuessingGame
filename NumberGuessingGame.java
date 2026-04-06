import java.util.*;

class NumberGuessingGame {

    private static final Scanner scanner = new Scanner(System.in);
    private static int highScore = Integer.MAX_VALUE;

    public static void main(String[] args) {
        System.out.println("🎯 Welcome to Advanced Number Guessing Game!");

        boolean playAgain = true;

        while (playAgain) {
            playGame();
            playAgain = askReplay();
        }

        System.out.println("👋 Thank you for playing!");
    }

    private static void playGame() {
        int maxRange = 0;
        int maxAttempts = 0;

        // Difficulty Selection
        System.out.println("\nChoose Difficulty:");
        System.out.println("1. Easy (1-50, 10 attempts)");
        System.out.println("2. Medium (1-100, 7 attempts)");
        System.out.println("3. Hard (1-200, 5 attempts)");

        int choice = getValidInteger();

        switch (choice) {
            case 1:
                maxRange = 50;
                maxAttempts = 10;
                break;
            case 2:
                maxRange = 100;
                maxAttempts = 7;
                break;
            case 3:
                maxRange = 200;
                maxAttempts = 5;
                break;
            default:
                System.out.println("Invalid choice! Defaulting to Medium.");
                maxRange = 100;
                maxAttempts = 7;
        }

        Random random = new Random();
        int target = random.nextInt(maxRange) + 1;

        int attempts = 0;
        boolean guessed = false;

        int lowBound = 1;
        int highBound = maxRange;

        long startTime = System.currentTimeMillis();

        System.out.println("\n🔢 Guess the number between 1 and " + maxRange);

        while (attempts < maxAttempts) {
            System.out.print("Enter your guess: ");

            int guess = getValidInteger();
            attempts++;

            if (guess == target) {
                guessed = true;
                break;
            } else if (guess > target) {
                System.out.println("📉 Too high!");
                highBound = Math.min(highBound, guess - 1);
            } else {
                System.out.println("📈 Too low!");
                lowBound = Math.max(lowBound, guess + 1);
            }

            // Hint system
            System.out.println("💡 Hint: Number is between " + lowBound + " and " + highBound);
            System.out.println("Attempts left: " + (maxAttempts - attempts));
        }

        long endTime = System.currentTimeMillis();
        long timeTaken = (endTime - startTime) / 1000;

        // Result
        if (guessed) {
            int score = calculateScore(attempts, maxAttempts);

            System.out.println("\n🎉 Correct! You guessed it in " + attempts + " attempts.");
            System.out.println("⏱ Time taken: " + timeTaken + " seconds");
            System.out.println("🏆 Score: " + score);

            if (attempts < highScore) {
                highScore = attempts;
                System.out.println("🔥 New High Score!");
            }

        } else {
            System.out.println("\n❌ Out of attempts! The number was: " + target);
        }

        System.out.println("🥇 Best Score (least attempts): " +
                (highScore == Integer.MAX_VALUE ? "N/A" : highScore));
    }

    private static int calculateScore(int attempts, int maxAttempts) {
        return (maxAttempts - attempts + 1) * 10;
    }

    private static boolean askReplay() {
        System.out.print("\n🔁 Do you want to play again? (yes/no): ");
        String response = scanner.next().toLowerCase();
        return response.equals("yes") || response.equals("y");
    }

    private static int getValidInteger() {
        while (!scanner.hasNextInt()) {
            System.out.print("⚠ Invalid input! Enter a number: ");
            scanner.next();
        }
        return scanner.nextInt();
    }
}
