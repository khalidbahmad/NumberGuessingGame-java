import java.util.Scanner;

public class GameConsole {

    private Scanner scanner;

    public GameConsole() {
        scanner = new Scanner(System.in);
    }

    public int askForGuess() {
        System.out.print("Entrez votre proposition : ");
        while (!scanner.hasNextInt()) {
            System.out.println("Saisie invalide. Veuillez entrer un nombre entier.");
            scanner.nextLine(); // Nettoyer la mauvaise entrée
            System.out.print("Entrez votre proposition : ");
        }
        int guess = scanner.nextInt();
        scanner.nextLine(); // Consommer le retour à la ligne
        return guess;
    }

    public void close() {
        scanner.close();
    }
}
