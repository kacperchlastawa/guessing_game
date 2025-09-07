import java.util.Random;
import java.util.Scanner;

public class GuessingGame {
    public static void main(String[] args) {
        Random random = new Random();
        Scanner scanner = new Scanner(System.in);

        System.out.println("Wybierz poziom trudności:");
        System.out.println("1. Łatwy (1-50, brak limitu prób)");
        System.out.println("2. Średni (1-100, limit 10 prób)");
        System.out.println("3. Trudny (1-200, limit 5 prób)");

        int difficulty = scanner.nextInt();
        int lowerBound;
        int upperBound;
        int maxAttempts = Integer.MAX_VALUE;

        switch (difficulty) {
            case 1:
                lowerBound = 1;
                upperBound = 50;
                break;
            case 2:
                lowerBound = 1;
                upperBound = 100;
                maxAttempts = 10;
                break;
            case 3:
                lowerBound = 1;
                upperBound = 200;
                maxAttempts = 5;
                break;
            default:
                System.out.println("Nieprawidłowy wybór, ustawiono poziom Średni.");
                lowerBound = 1;
                upperBound = 100;
                maxAttempts = 10;
        }

        int numberToGuess = random.nextInt(upperBound - lowerBound + 1) + lowerBound;
        int userGuess = 0;
        int attempts = 0;

        System.out.println("Rozpoczynamy grę! Zgadnij liczbę z zakresu " + lowerBound + " - " + upperBound + ":");

        while (userGuess != numberToGuess && attempts < maxAttempts) {
            System.out.printf("Podaj swoją liczbę (zakres: %d - %d): ", lowerBound, upperBound);
            userGuess = scanner.nextInt();
            attempts++;

            if (userGuess < numberToGuess) {
                System.out.println("Za mało!");
                lowerBound = Math.max(lowerBound, userGuess + 1);
            } else if (userGuess > numberToGuess) {
                System.out.println("Za dużo!");
                upperBound = Math.min(upperBound, userGuess - 1);
            } else {
                System.out.printf("Gratulacje! Zgadłeś liczbę w %d próbach.\n", attempts);
            }

            if (attempts == maxAttempts && userGuess != numberToGuess) {
                System.out.println("Przekroczyłeś limit prób. Przegrałeś!");
            }
        }

        scanner.close();
    }
}
