package Hangman;

import java.util.Scanner;
import java.util.Random;

public class Hangman {
    public static void main(String[] args) {

        // === ЭТАП 3 ===
        // 1. Вывод приветствия
        System.out.println("HANGMAN");

        // 2. Список слов для игры
        String[] words = {"python", "java", "javascript", "kotlin"};

        // 3. Выбор случайного слова из списка
        Random random = new Random();
        String answer = words[random.nextInt(words.length)];

        // 4. Просим пользователя угадать слово
        System.out.print("Guess the word: > ");

        Scanner scanner = new Scanner(System.in);
        String guess = scanner.nextLine();

        // 5. Проверяем — угадал или нет
        if (guess.equals(answer)) {
            System.out.println("You survived!");
        } else {
            System.out.println("You lost!");
        }
    }
}
