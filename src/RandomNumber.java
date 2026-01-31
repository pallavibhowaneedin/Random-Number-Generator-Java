import java.util.Random;
import java.util.Scanner;

public class RandomNumber {
    private int randomNumber;

    public RandomNumber(int min, int max) {
        Random random = new Random();
        this.randomNumber = random.nextInt(max - min + 1) + min;
    }

    public int getRandomNum() {
        return randomNumber;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Les 3 gammes différentes sont : ");
        System.out.println("1 avec un maximum de 50.");
        System.out.println("1 avec un maximum de 100.");
        System.out.println("1 avec un maximum de 1000.");

        int minRange = 1;
        System.out.print("La valeur minimale est : 1.");
        System.out.print("Choisissez la valeur maximale : ");
        int maxRange = scanner.nextInt();

        RandomNumber randomNumberObj = new RandomNumber(minRange, maxRange);
        int randomNumber = randomNumberObj.getRandomNum();


        System.out.println("1. Mode Facile : 15 essaies");
        System.out.println("2. Mode Moyen : 10 essaies");
        System.out.println("3. Mode Difficile : 5 essaies");
        System.out.println("Choisissez 1, 2 ou 3 pour votre mode.");
        int essaie = 0;
        int difficultyChoice = 0;

        do {
            difficultyChoice = scanner.nextInt();
            
        	switch (difficultyChoice) {
        		case 1:
        			essaie = 15;
        			break;
        		case 2:
        			essaie = 10;
        			break;
        		case 3:
        			essaie = 5;
        			break;
        		default:
        			System.out.println("Ce choix invalide. Réssayez");
        			break;
        	}
        } while (difficultyChoice != 1 && difficultyChoice != 2 && difficultyChoice != 3);;
        
        System.out.println("Devinez un nombre entre " + minRange + " et " + maxRange);
        int attempts = 0;
        int guessedNumber;

        do {
            guessedNumber = scanner.nextInt();
            attempts++;

            if (guessedNumber < randomNumber) {
                System.out.println("Trop petit.");
            } else if (guessedNumber > randomNumber) {
                System.out.println("Trop grand.");
            } else {
                System.out.println("Correct.");
                System.out.println("Nombre d'essaies : " + attempts);
            }
        } while (guessedNumber != randomNumber && attempts < essaie);

        if (attempts >= essaie && guessedNumber != randomNumber) {
            System.out.println("Vous avez perdu. Le numéro est : " + randomNumber);
        }

        scanner.close();
    }
}
