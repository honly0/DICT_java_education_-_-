

package Hangman;

import java.util.Random;
import java.util.Scanner;

public class Hangman {
    public static void main(String[] args) {

        
        String[] words = {"python", "java", "javascript", "kotlin"};

        
        Random random = new Random();
        String secretWord = words[random.nextInt(words.length)];

        
        String hint = secretWord.substring(0, 2);                
        hint += "-".repeat(secretWord.length() - 2);             

        Scanner scanner = new Scanner(System.in);

        System.out.println("HANGMAN");

        
        System.out.print("Guess the word " + hint + ": > ");
        String guess = scanner.nextLine();

        
        if (guess.equals(secretWord)) {
            System.out.println("You survived!");
        } else {
            System.out.println("You lost!");
        }
    }
}
