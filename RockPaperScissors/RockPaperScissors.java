package RockPaperScissors;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;

/
public class RockPaperScissors {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter your name: ");
        String name = scanner.nextLine().trim();
        System.out.println("Hello, " + name);

        int rating = loadRating(name);

        // ===== ЭТАП 5: чтение списка опций =====
        // Пользователь вводит строку с опциями через запятую или пустую строку
        String optionsLine = scanner.nextLine().trim();
        List<String> options;
        if (optionsLine.isEmpty()) {
            // по умолчанию: камень, ножницы, бумага
            options = Arrays.asList("rock", "paper", "scissors");
        } else {
            String[] parts = optionsLine.split(",");
            List<String> tmp = new ArrayList<>();
            for (String p : parts) {
                String opt = p.trim();
                if (!opt.isEmpty()) {
                    tmp.add(opt);
                }
            }
            // На всякий случай, если пользователь введёт всякий мусор
            if (tmp.isEmpty()) {
                options = Arrays.asList("rock", "paper", "scissors");
            } else {
                options = tmp;
            }
        }

        System.out.println("Okay, let's start");

        Random random = new Random();

        // ===== ЭТАП 3/4/5: основной игровой цикл =====
        while (true) {
            String userInput = scanner.nextLine().trim();

            // Команда выхода
            if (userInput.equals("!exit")) {
                System.out.println("Bye!");
                break;
            }

            // Команда показа рейтинга (ЭТАП 4)
            if (userInput.equals("!rating")) {
                System.out.println("Your rating: " + rating);
                continue;
            }

            // Проверяем, что введённая строка — одна из опций
            if (!options.contains(userInput)) {
                System.out.println("Invalid input");
                continue;
            }

            // ===== ЭТАП 2: случайный выбор компьютера =====
            String computerChoice = options.get(random.nextInt(options.size()));

            // ===== ЭТАП 1/2/5: определение результата (win/lose/draw) =====
            String result = getResult(userInput, computerChoice, options);

            // ===== ЭТАП 4: начисление очков =====
            switch (result) {
                case "win":
                    rating += 100;
                    System.out.println("Well done. The computer chose " + computerChoice + " and failed");
                    break;
                case "draw":
                    rating += 50;
                    System.out.println("There is a draw (" + computerChoice + ")");
                    break;
                case "lose":
                    System.out.println("Sorry, but the computer chose " + computerChoice);
                    break;
            }
        }

        scanner.close();
    }

    /**
     * ЭТАП 4: загрузка рейтинга из файла rating.txt
     * Формат файла: "Name score" на каждой строке.
     */
    private static int loadRating(String userName) {
        int rating = 0;
        File file = new File("rating.txt");
        if (!file.exists()) {
            return rating; // файла нет — рейтинг 0
        }

        try (Scanner fileScanner = new Scanner(file)) {
            while (fileScanner.hasNext()) {
                String name = fileScanner.next();
                int score = 0;
                if (fileScanner.hasNextInt()) {
                    score = fileScanner.nextInt();
                } else {
                    // если формат кривой — пропускаем
                    fileScanner.nextLine();
                    continue;
                }
                if (name.equals(userName)) {
                    rating = score;
                    break;
                }
            }
        } catch (FileNotFoundException e) {
            // если что-то пошло не так — считаем, что рейтинг 0
            rating = 0;
        }
        return rating;
    }

    /**
     * ЭТАП 5: вычисление результата игры для произвольного списка опций.
     *
     * @param userChoice      выбор пользователя
     * @param computerChoice  выбор компьютера
     * @param options         список всех возможных опций в заданном порядке
     * @return "win", "lose" или "draw"
     */
    private static String getResult(String userChoice, String computerChoice, List<String> options) {
        if (userChoice.equals(computerChoice)) {
            return "draw";
        }

        int n = options.size();
        int userIndex = options.indexOf(userChoice);

        // Список всех остальных опций, начиная со следующей после userChoice,
        // затем добавляем оставшиеся с начала списка до userChoice.
        List<String> others = new ArrayList<>();
        for (int i = userIndex + 1; i < n; i++) {
            others.add(options.get(i));
        }
        for (int i = 0; i < userIndex; i++) {
            others.add(options.get(i));
        }

        // Первая половина списка others — те, кто сильнее userChoice (user проигрывает этим опциям)
        // Вторая половина — те, кого побеждает userChoice (user выигрывает)
        int half = others.size() / 2;

        List<String> losingTo = others.subList(0, half);      // опции, которые бьют userChoice
        // List<String> winningOver = others.subList(half, others.size()); // эти бьёт userChoice

        if (losingTo.contains(computerChoice)) {
            return "lose";
        } else {
            return "win";
        }
    }
}
