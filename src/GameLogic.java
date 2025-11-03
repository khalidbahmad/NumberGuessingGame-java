import java.util.Random;

public class GameLogic {
    private int secretNumber;
    private int attempts;

    public GameLogic() {
        Random random = new Random();
        secretNumber = random.nextInt(100) + 1; // Nombre entre 1 et 100
        attempts = 0;
    }

    // Vérifie la proposition et retourne un message
    public String checkGuess(int userGuess) {
        attempts++;
        if (userGuess < secretNumber) {
            return "Trop bas ! Essayez encore.";
        } else if (userGuess > secretNumber) {
            return "Trop haut ! Essayez encore.";
        } else {
            return "correct";
        }
    }

    public int getAttempts() {
        return attempts;
    }

    public int getSecretNumber() {
        return secretNumber;
    }
}
