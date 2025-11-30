package Hangman;

import java.util.*;

public class Hangman {

    
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        
        System.out.println("HANGMAN");

        while (true) {

            
            System.out.print("Type \"play\" to play the game, \"exit\" to quit: ");
            String menu = sc.nextLine();

            if (menu.equals("exit")) {
                return;
            } else if (!menu.equals("play")) {
                continue;
            }

            
            
            String[] words = {"python", "java", "javascript", "kotlin"};
            String word = words[random.nextInt(words.length)];

            
            char[] hint = new char[word.length()];
            Arrays.fill(hint, '-');
            hint[0] = word.charAt(0);
            hint[1] = word.charAt(1);

            
            Set<Character> guessed = new HashSet<>();
            int attempts = 8;

            char[] progress = new char[word.length()];
            Arrays.fill(progress, '-');

            System.out.println("----------");

            while (attempts > 0) {

                System.out.println(new String(progress));
                System.out.print("Input a letter: ");
                String input = sc.nextLine();

                // ---------------------- ЕТАП 7 ------------------------
                // Проверки корректности ввода
                if (input.length() != 1) {
                    System.out.println("You should input a single letter");
                    continue;
                }

                char letter = input.charAt(0);

                if (!Character.isLowerCase(letter)) {
                    System.out.println("Please enter a lowercase English letter");
                    continue;
                }

                if (guessed.contains(letter)) {
                    System.out.println("You've already guessed this letter");
                    continue;
                }

                guessed.add(letter);

                // ---------------------- ЕТАП 5–6 ------------------------
                // Проверка буквы
                if (word.indexOf(letter) == -1) {
                    System.out.println("That letter doesn't appear in the word");
                    attempts--;
                } else {
                    boolean improved = false;
                    for (int i = 0; i < word.length(); i++) {
                        if (word.charAt(i) == letter) {
                            progress[i] = letter;
                            improved = true;
                        }
                    }
                    if (!improved) {
                        System.out.println("No improvements");
                        attempts--;
                    }
                }

                // Проверка победы
                if (new String(progress).equals(word)) {
                    System.out.println("You guessed the word!");
                    System.out.println("You survived!");
                    break;
                }
            }

            // Если попытки закончились
            if (attempts == 0) {
                System.out.println("You lost!");
            }
        }
    }
}
