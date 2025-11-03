public class Main {
    public static void main(String[] args) {

        GameLogic game = new GameLogic();
        GameConsole console = new GameConsole();

        System.out.println("Bienvenue dans le jeu de devinette de nombres !");
        System.out.println("J'ai choisi un nombre entre 1 et 100. À vous de deviner.\n");

        boolean found = false;

        while (!found) {
            int guess = console.askForGuess();
            String result = game.checkGuess(guess);

            if (result.equals("correct")) {
                System.out.printf("%nFélicitations 🎉! Vous avez trouvé le nombre secret (%d) en %d tentatives.%n",
                        game.getSecretNumber(), game.getAttempts());
                found = true;
            } else {
                System.out.println(result);
            }
        }

        console.close();
    }
}
