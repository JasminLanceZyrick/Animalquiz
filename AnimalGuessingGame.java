import java.util.Scanner;
import java.util.Random;

public class AnimalGuessingGame {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

               String[] animals = {"dog", "cat", "lion", "tiger", "elephant"};
        String[] hints = {
            "Man's best friend",           // dog
            "Says meow",                   // cat
            "King of the jungle",          // lion
            "Big striped cat",             // tiger
            "Has a long trunk"             // elephant
        };

        System.out.println("Welcome to the Animal Guessing Game with Hints!");
        System.out.println("Try to guess the animal I'm thinking of.");

        
        guessAnimal(sc, rand, animals, hints);

       
    }

  
    public static void guessAnimal(Scanner sc, Random rand, String[] animals, String[] hints) {
      
        int index = rand.nextInt(animals.length);
        String chosen = animals[index];

        System.out.println("\nHint: " + hints[index]);
        System.out.print("Guess the animal: ");
        String guess = sc.next();

        if (guess.equalsIgnoreCase(chosen)) {
            System.out.println("Correct! It was " + chosen + "!");
        } else {
            System.out.println("Wrong! Try again.");
            guessAnimal(sc, rand, animals, hints); 
        }
    }
}