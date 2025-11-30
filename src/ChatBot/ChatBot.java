import java.util.Scanner;

public class ChatBot {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        
        String botName = "MyBot";
        int birthYear = 2025;
        System.out.println("Hello! My name is " + botName + ".");
        System.out.println("I was created in " + birthYear + ".");

        
        System.out.println("Please, remind me your name.");
        String name = scanner.nextLine();
        System.out.println("What a great name you have, " + name + "!");

        
        System.out.println("Let me guess your age.");
        System.out.println("Enter remainders of dividing your age by 3, 5 and 7.");
        int rem3 = scanner.nextInt();
        int rem5 = scanner.nextInt();
        int rem7 = scanner.nextInt();
        int age = (rem3 * 70 + rem5 * 21 + rem7 * 15) % 105;
        System.out.println("Your age is " + age + "; that's a good time to start programming!");

        
        System.out.println("Now I will prove to you that I can count to any number you want!");
        int num = scanner.nextInt();
        for (int i = 0; i <= num; i++) {
            System.out.println(i + "!");
        }

        
        int answer;
        do {
            answer = scanner.nextInt();
            if (answer != 2) {
                System.out.println("Wrong answer, please try again.");
            }
        } while (answer != 2);

        System.out.println("Correct");
        System.out.println("Goodbye, have a nice day!");
    }
}
